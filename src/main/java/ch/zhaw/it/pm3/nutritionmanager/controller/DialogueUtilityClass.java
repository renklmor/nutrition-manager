package ch.zhaw.it.pm3.nutritionmanager.controller;

/**
 * Utility class containing all user-facing notification texts for warnings and info messages.
 * This centralizes all dialog and notification messages to ensure consistency across the application.
 */
public abstract class DialogueUtilityClass {

    // ========== Error Messages ==========
    

    /**
     * Error message for profile saving failures.
     */
    public static final String ERROR_PROFILE_SAVE = "Fehler beim Speichern des Profils: ";

    /**
     * Error message for ingredient replacement failures.
     */
    public static final String ERROR_INGREDIENT_REPLACEMENT = "Fehler beim Ersetzen: ";

    /**
     * Error message when activity level is not selected.
     */
    public static final String ERROR_ACTIVITY_NOT_SELECTED = "Bitte wählen Sie ein Aktivitätsniveau aus";

    /**
     * Error message when gender is not selected.
     */
    public static final String ERROR_GENDER_NOT_SELECTED = "Bitte wählen Sie ein Geschlecht aus";

    /**
     * Error message when API key is invalid.
     */
    public static final String ERROR_API_KEY_INVALID =
        "Ungültiger OpenRouter API-Schlüssel. Bitte geben Sie einen gültigen Schlüssel ein.";

    /**
     * Error message when API key cannot be null.
     */
    public static final String ERROR_API_KEY_NULL = "OpenRouter-Schlüssel darf nicht null sein";

    /**
     * Error message when name field is empty.
     */
    public static final String ERROR_NAME_EMPTY = "Name darf nicht leer sein";

    /**
     * Error message when age is below minimum.
     */
    public static final String ERROR_AGE_TOO_LOW = "Alter muss mindestens %d Jahre sein";

    /**
     * Error message when weight is below minimum.
     */
    public static final String ERROR_WEIGHT_TOO_LOW = "Gewicht muss mindestens %d kg sein";

    /**
     * Error message when weight exceeds maximum.
     */
    public static final String ERROR_WEIGHT_TOO_HIGH = "Gewicht darf maximal %d kg sein";

    /**
     * Error message when height is below minimum.
     */
    public static final String ERROR_HEIGHT_TOO_LOW = "Grösse muss mindestens %d cm sein";

    /**
     * Error message when height exceeds maximum.
     */
    public static final String ERROR_HEIGHT_TOO_HIGH = "Grösse darf maximal %d cm sein";

    /**
     * Error message when a field contains invalid input.
     */
    public static final String ERROR_FIELD_INVALID = "Ungültige Eingabe für %s";

    /**
     * Error message when age exceeds maximum.
     */
    public static final String ERROR_AGE_TOO_HIGH = "Alter darf maximal %d Jahre sein";

    /**
     * Error message when gender must be set for BMR calculation.
     */
    public static final String ERROR_GENDER_REQUIRED_FOR_BMR = "Geschlecht muss gesetzt sein";

    /**
     * Error message when weight must be set to appropriate values for BMR.
     */
    public static final String ERROR_WEIGHT_INVALID_FOR_BMR = "Gewicht muss auf angemessene Werte gesetzt sein";

    /**
     * Error message when height must be set to appropriate values for BMR.
     */
    public static final String ERROR_HEIGHT_INVALID_FOR_BMR = "Grösse muss zwischen %d und %d cm liegen";

    /**
     * Error message when age must be set to appropriate value for BMR.
     */
    public static final String ERROR_AGE_INVALID_FOR_BMR = "Alter muss mindestens %d Jahre sein.";

    /**
     * Error message when ingredient is not found.
     */
    public static final String ERROR_INGREDIENT_NOT_FOUND = "Zutat nicht erkannt: %s\n"
        + "Bitte ersetzen Sie diese durch ein bekanntes Lebensmittel.";

    /**
     * Error message when FoodBible (ingredients database) fails to load.
     */
    public static final String ERROR_FOODBIBLE_LOAD_FAILED = 
        "Warnung: Die Zutaten-Datenbank konnte nicht geladen werden. Gespeicherte Zutaten sind nicht verfügbar.";

    // ========== Info Messages ==========

    /**
     * Info message prompting user to enter a recipe.
     */
    public static final String INFO_ENTER_RECIPE = "Bitte geben Sie ein Rezept ein.";

    /**
     * Info message indicating recipe analysis is in progress.
     */
    public static final String INFO_ANALYZING_RECIPE = "Analysiere Rezept... Bitte warten!";

    /**
     * Info message when no recipe information is available.
     */
    public static final String INFO_NO_RECIPE_INFO = "Keine Rezeptinformationen verfügbar";

    /**
     * Info message when searching for ingredient alternatives.
     */
    public static final String INFO_SEARCHING_ALTERNATIVES = "Suche Alternativen für: ";

    /**
     * Info message when no alternatives are found.
     */
    public static final String INFO_NO_ALTERNATIVES = "Keine Alternativen gefunden.";

    // ===== Short, user-facing messages for recipe information area =====

    /**
     * Info message when OpenRouter API key is invalid or missing.
     */
    public static final String INFO_API_KEY_INVALID =
        "Ihr OpenRouter API‑Schlüssel fehlt oder ist ungültig. Bitte in den Profileinstellungen prüfen/aktualisieren.";

    /**
     * Detailed error message for API connection failures.
     */
    public static final String ERROR_MESSAGE_API_CONNECTION =
        "Die Analyse konnte aufgrund eines Verbindungsproblems mit dem externen Dienst nicht abgeschlossen werden.\n"
        + "Bitte versuchen Sie es später erneut.";

    /**
     * Info message when AI response cannot be parsed.
     */
    public static final String INFO_PARSING_ERROR =
        "Die KI‑Antwort war nicht auswertbar. Bitte erneut versuchen.";

    /**
     * Success message when profile is saved successfully.
     */
    public static final String SUCCESS_PROFILE_SAVED = "Profil erfolgreich gespeichert! Geschätzter Tagesbedarf: ";

    // ========== Alert Titles ==========

    /**
     * Title for technical error alerts.
     */
    public static final String ERROR_ALERT_TITLE = "Technischer Fehler";

    // ========== Button Labels ==========

    /**
     * Label for retry button.
     */
    public static final String BUTTON_RETRY = "Erneut versuchen";

    /**
     * Label for close button.
     */
    public static final String BUTTON_CLOSE = "Schliessen";

    /**
     * Label for alternatives header.
     */
    public static final String LABEL_ALTERNATIVES = "Alternativen:";

    // ========== Confirmation Messages ==========

    /**
     * Title for exit confirmation dialog.
     */
    public static final String CONFIRM_EXIT_TITLE = "Anwendung beenden";

    /**
     * Header text for exit confirmation dialog.
     */
    public static final String CONFIRM_EXIT_HEADER = "Möchten Sie die Anwendung wirklich beenden?";

    /**
     * Content text for exit confirmation dialog.
     */
    public static final String CONFIRM_EXIT_CONTENT = "Alle nicht gespeicherten Änderungen gehen verloren.";

    /**
     * "Yes" button text for exit confirmation.
     */
    public static final String CONFIRM_EXIT_BUTTON_YES = "Ja";

    /**
     * "No" button text for exit confirmation.
     */
    public static final String CONFIRM_EXIT_BUTTON_NO = "Nein";

    /**
     * Creates an error message for an unknown ingredient.
     *
     * @param ingredientName The name of the ingredient that was not found
     * @return The formatted error message
     */
    public static String getIngredientNotFoundMessage(String ingredientName) {
        return String.format(ERROR_INGREDIENT_NOT_FOUND, ingredientName);
    }

    /**
     * Maps an AI exception to a user-friendly error message.
     * Analyzes the exception message to determine the appropriate error type.
     *
     * @param e the exception to map
     * @return a user-friendly error message
     */
    public static String mapAiErrorMessage(Exception e) {
        if (e == null || e.getMessage() == null) {
            return INFO_PARSING_ERROR;
        }
        String message = e.getMessage().toLowerCase();
        // Check for API key errors
        if (message.contains("api key") || message.contains("key not found") || message.contains("invalid")) {
            return INFO_API_KEY_INVALID;
        }
        // Check for network/connection errors
        if (message.contains("connection") || message.contains("network") 
            || message.contains("ioexception") || message.contains("interrupted")
            || message.contains("timeout") || message.contains("unreachable")) {
            return ERROR_MESSAGE_API_CONNECTION;
        }
        return INFO_PARSING_ERROR;
    }
}

