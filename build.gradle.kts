plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // Dependencias para JUnit 5 (Plataforma Jupiter)
    // 'testImplementation' indica que estas librerías solo se usarán para el código de prueba.
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.8.2")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.8.2")
}

// Configura la tarea de prueba para usar la plataforma de JUnit 5
tasks.test {
    useJUnitPlatform()
}