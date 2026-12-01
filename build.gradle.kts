@file:Suppress("UnstableApiUsage")

val mockitoAgent = configurations.create("mockitoAgent")

plugins {
    // Apply the application plugin to add support for building a CLI application in Java.
    application
    checkstyle
    id("org.openjfx.javafxplugin") version "0.1.0"
    jacoco // for code coverage
    id("org.sonarqube") version "6.3.1.5724" // for SonarQube integration
}

repositories {
    mavenCentral()
}

dependencies {
    // Main dependencies
    implementation("org.json:json:20250517") // useful library for JSON processing
    implementation("org.kordamp.ikonli:ikonli-javafx:12.3.1") // FontAwesome icons
    implementation("org.kordamp.ikonli:ikonli-fontawesome5-pack:12.3.1") // FontAwesome 5 icons
    // Jackson to serialize and deserialize JSON data.
    implementation("com.fasterxml.jackson.core:jackson-databind:2.17.2")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:2.17.2")
    // Runtime dependencies
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // Test dependencies
    testImplementation("org.junit.jupiter:junit-jupiter:5+")
    testImplementation("org.testfx:testfx-core:4.0.16-alpha")
    testImplementation("org.testfx:testfx-junit5:4.0.16-alpha")
    testImplementation("org.testfx:openjfx-monocle:21.0.2")
    testImplementation("org.mockito:mockito-core:5.15.+")
    testImplementation("org.mockito:mockito-junit-jupiter:5.15.+")
    testImplementation("org.mockito:mockito-inline:5.2.0")
    mockitoAgent("org.mockito:mockito-core:5.+") { isTransitive = false }

    // Lombok for generating getters, setters, usw. at runtime
    compileOnly("org.projectlombok:lombok:1.18.42")
	annotationProcessor("org.projectlombok:lombok:1.18.42")
    testCompileOnly("org.projectlombok:lombok:1.18.42")
	testAnnotationProcessor("org.projectlombok:lombok:1.18.42")
}

// Apply a specific Java toolchain to ease working on different environments.
java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

javafx {
    version = "21"
    modules = listOf("javafx.controls", "javafx.fxml")
}

application {
    mainClass = "ch.zhaw.it.pm3.nutritionmanager.App"
}

tasks.named<Test>("test") {
    // Use JUnit Platform for unit tests.
    useJUnitPlatform()
}

checkstyle {
    toolVersion = "11.0.0"
    configFile = file("${rootDir}/checkstyle.xml")
}

tasks.withType<Checkstyle>().configureEach {
    isIgnoreFailures = false  // fail the build on violations
    maxWarnings = 0           // fail if there are any warnings
    maxErrors = 0             // fail if there are any errors
}

sonar {
    properties {
        property("sonar.projectKey", "PM3-SnackOverflow_NutritionManager_a2b7c405-4a4d-47ee-8ade-c5139c421e0d")
        property("sonar.projectName", "NutritionManager")
    }
}

tasks.named<JacocoReport>("jacocoTestReport") {
    reports {
        xml.required.set(true)
    }
}

tasks.test {
    systemProperty("nutritionmanager.ingredients",
        layout.buildDirectory.file("test-data/ingredients.json").get().asFile.path)
    jvmArgs("-javaagent:${mockitoAgent.asPath}")
    jvmArgs("-Xshare:off")
    useJUnitPlatform()
    jvmArgs(
        "-Djava.awt.headless=true",
        "-Dtestfx.robot=glass",
        "-Dtestfx.headless=true",
        "-Dprism.order=sw",
        "-Dprism.text=t2k"
    )
    systemProperty("java.awt.headless", "true")
}
