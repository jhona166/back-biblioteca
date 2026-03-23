plugins {
    id("java")
    id("org.springframework.boot") version "3.5.3"
    id("io.spring.dependency-management") version "1.1.7"
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // Spring Boot Web
    implementation("org.springframework.boot:spring-boot-starter-web")

    // JPA / Hibernate
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")

    // WebClient
    implementation("org.springframework.boot:spring-boot-starter-webflux")

    // Mail
    implementation("org.springframework.boot:spring-boot-starter-mail")

    // Validaciones
    implementation("org.springframework.boot:spring-boot-starter-validation")

    // Seguridad
    implementation("org.springframework.boot:spring-boot-starter-security")

    // Driver PostgreSQL
    runtimeOnly("org.postgresql:postgresql:42.7.4")

    // Tests
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.test {
    useJUnitPlatform()
}