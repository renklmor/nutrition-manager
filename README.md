# NutritionManager

> **Hinweis:** Dies ist eine Kopie einer Projektarbeit, die im Team (5 Personen) an der ZHAW entstanden ist
> (Modul PM3, Bachelor Informatik, **16. September – 9. Dezember 2025**). Kopie erstellt am
> **1. Dezember 2026**, ohne Git-History. Die Team-Mitglieder haben der Veröffentlichung zugestimmt.
> API-Keys und persönliche Profildaten wurden entfernt, und der Code wurde auf Bugs und Best Practices
> überarbeitet (siehe [Überarbeitung](#überarbeitung-für-die-veröffentlichung)).

## Projektbeschreibung

NutritionManager ist eine JavaFX-Desktop-App: Man fügt ein Rezept als Freitext ein, ein LLM
(über OpenRouter) extrahiert Zutaten und Mengen, und die App berechnet Nährwerte, prüft Allergene
und Ernährungsformen gegen das eigene Profil und schlägt Alternativen für unpassende Zutaten vor.

**Stack:** Java 21 · JavaFX · Jackson · OpenRouter-API · JUnit 5/Mockito/TestFX (235 Tests) · Checkstyle

**Mein Beitrag:** Austausch unpassender Zutaten mit KI-Vorschlägen, Data-Access-Schicht (DAO) und
Profil-DTO, Prompts und Fehlerbehebungen in der KI-Anbindung, Checkstyle- und Javadoc-Aufräumarbeiten.

## Screenshots

| Hauptansicht: Rezept eingeben | Profil: Allergene, Ernährungsform, API-Key |
|---|---|
| ![Hauptansicht mit Rezepteingabe, Nährstoff-Übersicht und Zutatenersatz](docs/screenshots/main.png) | ![Profilansicht mit persönlichen Daten, Ernährungsform, Aktivität, Allergenen und API-Key](docs/screenshots/profile.png) |

*Vor der Analyse; Ergebnisse brauchen einen eigenen OpenRouter-Key.*

## API Key erforderlich

Die Anwendung benötigt einen eigenen OpenRouter API Key, um Rezepte zu analysieren und Zutaten zu erkennen. Der API Key wird im Profil gespeichert und bei jeder Analyse verwendet.

### API Key erhalten

1. Besuche die Webseite [OpenRouter.ai](https://openrouter.ai)
2. Erstelle ein kostenloses Konto
3. Generiere einen API Key in deinem Account-Bereich
4. Kopiere den API Key

### API Key eingeben
1.Starte die Anwendung und drücke auf "Start", um ins Profil zu gelangen.
2.Trage am Seitenende deinen OpenRouter API Key ein.
3.Klicke auf "Zum NutritionManager", um das Profil zu speichern.

**Wichtig:** Der API Key wird ausschliesslich lokal im Profil gespeichert (`~/.nutritionmanager/profile.json`, ausserhalb des Projektordners) und nur an OpenRouter gesendet. Für die korrekte Funktionsweise der Anwendung ist die Verwendung eines gültigen API Keys zwingend erforderlich.  


## Software starten und testen

Voraussetzung: JDK 21 (der Gradle-Wrapper lädt alles Weitere).

```bash
./gradlew run      # App starten (Windows: gradlew.bat run)
./gradlew test     # 235 Unit- und UI-Tests (JUnit 5, Mockito, TestFX headless)
./gradlew build    # Kompilieren, Tests und Checkstyle
```

- Die Tests brauchen **keinen API-Key**: Alle KI-Aufrufe (`AIUtility`) werden mit Mockito
  statisch gemockt. JavaFX-Tests laufen headless (Monocle).
- Tests schreiben nie in die echten Daten: Die Zutaten-Datenbank zeigt im Testlauf auf
  `build/test-data/` (System-Property `nutritionmanager.ingredients`).
- Coverage-Report: `./gradlew jacocoTestReport` → `build/reports/jacoco/test/html/index.html`.
- Die echte KI-Anbindung (`AIUtility`) wird manuell mit einem eigenen Key getestet.

## Nutzung der Anwendung

### Erste Schritte

1. **Profil anlegen**  
   Beim Start erfolgt die Weiterleitung zum Profil-Bereich. Folgende Daten müssen eingetragen werden:  
   - Name, Alter, Gewicht, Grösse  
   - Geschlecht und Aktivitätslevel  
   - Allergene und Ernährungsform (optional)  
   - OpenRouter API Key

2. **Zum Hauptbereich navigieren**  
   Nach dem Speichern des Profils erfolgt die Weiterleitung zur Hauptansicht.

---

### Rezept analysieren

1. **Rezept eingeben**  
   Im Feld **„Rezept eingeben“** werden die Zutaten des Rezepts eingetragen.  

   - Jede Zutat sollte mit **Menge und Einheit** angegeben werden (z. B. *250 g Spaghetti*).  

   **Beispiel:**  
   - 250 g Spaghetti  
   - 150 g Speck  
   - 2 Eier  

2. **Analyse starten**  
   Mit Klick auf **„Analysieren des Rezepts“** wird die Nährwertberechnung gestartet.  

3. **Ergebnisse ansehen**  
   Nach der Analyse werden folgende Informationen angezeigt:  
   - **Rezeptinformationen**: Strukturierte Übersicht der erkannten Zutaten  
   - **Allergien**: Potenzielle Allergene im Rezept (z. B. Gluten, Eier, Laktose)  
   - **Nährstoff-Übersicht**: Fett, Kohlenhydrate, Zucker, Eiweiss, Ballaststoffe und Gesamtkalorien mit visueller Darstellung  
   - **Alternative Zutaten**: Vorschläge für gesündere oder nährstoffoptimierte Alternativen  

### Profil bearbeiten

Über den Button **„Profil“** oben rechts können jederzeit folgende Einstellungen angepasst werden:  
- Persönliche Daten aktualisieren  
- Allergene hinzufügen oder entfernen  
- API Key ändern  


### Tipps für beste Ergebnisse

- Verwende präzise Mengenangaben mit Einheiten (g, ml, Stück)
- Liste alle Zutaten vollständig auf
- Nutze einheitliche Masseinheiten

---

## Überarbeitung für die Veröffentlichung

- **Kaputte Requests:** Der JSON-Body für die KI wurde per String-Formatierung gebaut. Ein `"`,
  ein Backslash oder ein Zeilenumbruch im Rezepttext (und die mehrzeiligen Prompts selbst) ergaben
  ungültiges JSON. Jetzt mit `org.json` gebaut und korrekt escaped.
- **Unnötige API-Aufrufe:** Vor jedem KI-Aufruf wurde der API-Key erneut online geprüft (eine Analyse
  macht viele Aufrufe). Der Key wird bereits beim Setzen im Profil validiert; die Doppelprüfung ist weg.
- **Robustere Fehlerbehandlung:** Weniger Nährwerte als erwartet führten zu einer
  `ArrayIndexOutOfBoundsException`, eine unerwartete API-Antwort zu einer `JSONException`. Beides lief
  am Fehlerhandling vorbei, die UI blieb bei „Analysiere …“ stehen. Jetzt als `AIMalfunctionException`
  gemeldet. Key-Prüfung über den HTTP-Status statt über einen festen Text-Prefix; Interrupts werden
  korrekt weitergegeben; ein gemeinsamer `HttpClient` statt einem pro Aufruf.
- **Sensible Daten:** Das Profil (API-Key, Alter, Gewicht, Grösse) wurde im Projektordner gespeichert und
  war eingecheckt. Es liegt jetzt im Home-Verzeichnis, `data/profiles/` ist in `.gitignore`.
- **Test-Isolation:** Der Profilpfad war ein statisches Feld, das Tests über Instanzen hinweg verändert
  haben; ein Test lief nur deshalb grün. Jetzt pro Instanz.
- **Tests überschrieben echte Daten:** Ein Testlauf leerte die mitgelieferte Zutaten-Datenbank
  (`data/ingredients/ingredients.json`, ~2'400 Zeilen KI-ermittelte Nährwerte). Tests schreiben jetzt
  in `build/test-data/`.
- Entfernt: generiertes `javadoc/` (Build-Artefakt), Jenkins-Pipeline und Team-Statistik-Skript.

---

## Klassendiagramm & Architektur

Das Klassendiagramm veranschaulicht die Struktur und Beziehungen der Klassen in unserem Projekt. Es dient als visuelle
Orientierungshilfe zum Verständnis der Architektur und des Designs der Software.

### Architektur

NutritionManager folgt dem **MVC-Muster**, ergänzt um einige klassische Entwurfsmuster:

```
App ──► ViewLoader (Welcome / Main / Profile, FXML)
          │
          ▼
 Controller ──Command──► NutritionManager (Singleton, Fassade)
 (JavaFX)                   ├── Recipe ── Ingredient ── NutritionalValue / Constituent
    ▲                       ├── FoodBible  (Zutaten-Cache, JSON) ──► AIUtility ──► OpenRouter
    └──── Observer ─────────┘── Profile    (DAO ↔ DTO ↔ JSON)
```

- **Model** (`model/`): Domäne und Logik. `NutritionManager` koordiniert die Analyse,
  `FoodBible` cached Nährwerte und Allergene pro Zutat in `data/ingredients/ingredients.json`,
  damit jede Zutat nur einmal bei der KI angefragt wird. `AIUtility` kapselt alle HTTP-Aufrufe.
- **View** (`resources/…/*.fxml`, `styles/`): FXML-Layouts und CSS.
- **Controller** (`controller/`): UI-Logik. Benutzeraktionen laufen über **Commands**
  (`command/`), die Analyse über eine **Template Method** (`RecipeAnalysisTemplate`) in einem
  Hintergrund-Thread, Updates zurück an die UI über einen **Observer** (`observer/`).
- **Persistenz** (`dao/`, `dto/`): Jackson-basierte DAOs; das Profil wird über ein DTO gemappt.

---

## Testkonzept

### Teststrategie

Wo möglich, werden alle öffentlichen Methoden mittels Unit-Tests auf korrekte Funktionalität geprüft. Dafür verwenden
wir `JUnit Jupiter` und `gradle`. Die Testklassen werden nach dem Schema {Klassenname}Test erstellt und im Verzeichnis
/test abgelegt. Alle Tests enthalten aussagekräftige Fehlermeldungen und sind im Code dokumentiert. Dies gilt auch für
Enums und bereits bereitgestellte Klassen, da wir sicherstellen möchten, dass sie wie erwartet funktionieren und für
zukünftige Änderungen oder Refaktorierungen bereit sind. Alle automatisierten Tests laufen bei jedem `./gradlew build`.

Klassen, die nicht mit Unit-Tests getestet werden können, weil sie für die UI verantwortlich sind, werden manuell
getestet. Dafür wird ein Testprotokoll mit allen relevanten Fällen erstellt. Das Endprodukt soll innerhalb einer
`gradle`-Umgebung funktionieren.

### Verantwortlichkeiten

Verschiedene Personen sind für die Testklassen verantwortlich, die gemäss den Testinformationen pro Klasse erstellt
werden.

### Zeitplan

Die Tests und das Testprotokoll werden parallel zur Programmierung geschrieben. Dadurch können Klassen und Methoden
direkt nach ihrer Implementierung getestet werden. Für bestimmte Klassen ist es notwendig, nach der Implementierung
zusätzliche geeignete Testfälle zu schreiben, um die Testabdeckung zu erhöhen. Die manuellen Tests werden bei Bedarf
während der Programmierung durchgeführt. Nach Abschluss des Programms werden alle Tests erneut ausgeführt. Anschliessend
wird das Testprotokoll erstellt. Bei gefundenen Problemen eröffnet der Tester GitHub Issues.

### Mögliche Probleme

Alle Methoden, die die UI verwenden, sind schwer automatisiert zu testen. Hier muss die Ausgabe vom Tester auf
Korrektheit geprüft werden.

### Übersicht Model-Klassen und weitere Unit-Tests

Durch Klicken auf den Klassennamen kann zur entsprechenden Testklassen-Dokumentation gesprungen werden.

| Klassenname                                                                            | Zuletzt aktualisiert | Status                                                                     |
|----------------------------------------------------------------------------------------|----------------------|----------------------------------------------------------------------------|
| [Activity](docs/testing-concepts/activity.md)                                          | 08.12.2025           | ![Status](https://img.shields.io/badge/Status-tested%20100%25-brightgreen) |
| [AIMalfunctionException](docs/testing-concepts/ai-malfunction-exception.md)            | 08.12.2025           | ![Status](https://img.shields.io/badge/Status-tested%20100%25-brightgreen) |
| AIUtility                                                                              | Manuelles Testing    |                                                                            |
| [ApiKeyNotValidException](docs/testing-concepts/api-key-not-valid-exception.md)        | 08.12.2025           | ![Status](https://img.shields.io/badge/Status-tested%20100%25-brightgreen) |
| [Constituent](docs/testing-concepts/constituent.md)                                    | 08.12.2025           | ![Status](https://img.shields.io/badge/Status-tested%20100%25-brightgreen) |
| [FoodBible](docs/testing-concepts/food-bible.md)                                       | 08.12.2025           | ![Status](https://img.shields.io/badge/Status-tested%2083%25-brightgreen)  |
| [Gender](docs/testing-concepts/gender.md)                                              | 08.12.2025           | ![Status](https://img.shields.io/badge/Status-tested%20100%25-brightgreen) |
| [Ingredient](docs/testing-concepts/ingredient.md)                                      | 08.12.2025           | ![Status](https://img.shields.io/badge/Status-tested%20100%25-brightgreen) |
| [IngredientNotFoundException](docs/testing-concepts/ingredient-not-found-exception.md) | 08.12.2025           | ![Status](https://img.shields.io/badge/Status-tested%20100%25-brightgreen) |
| [MainLoader](docs/testing-concepts/main-loader.md)                                     | 08.12.2025           | ![Status](https://img.shields.io/badge/Status-tested%20100%25-brightgreen) |
| [NutritionManager](docs/testing-concepts/nutrition-manager.md)                         | 08.12.2025           | ![Status](https://img.shields.io/badge/Status-tested%20100%25-brightgreen) |
| [NutritionalValue](docs/testing-concepts/nutritional-value.md)                         | 08.12.2025           | ![Status](https://img.shields.io/badge/Status-tested%20100%25-brightgreen) |
| [Profile](docs/testing-concepts/profile.md)                                            | 08.12.2025           | ![Status](https://img.shields.io/badge/Status-tested%20100%25-brightgreen) |
| [ProfileLoader](docs/testing-concepts/profile-loader.md)                               | 08.12.2025           | ![Status](https://img.shields.io/badge/Status-tested%20100%25-brightgreen) |
| [Recipe](docs/testing-concepts/recipe.md)                                              | 08.12.2025           | ![Status](https://img.shields.io/badge/Status-tested%2099%25-brightgreen)  |
| [ViewLoader](docs/testing-concepts/view-loader.md)                                     | 08.12.2025           | ![Status](https://img.shields.io/badge/Status-tested%20100%25-brightgreen) |
| [ViewLoaderManager](docs/testing-concepts/view-loader-manager.md)                      | 08.12.2025           | ![Status](https://img.shields.io/badge/Status-tested%2020%25-orange)       |

