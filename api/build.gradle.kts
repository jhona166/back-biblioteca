plugins {
    id("java")
    id("org.springframework.boot") version "3.5.3"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "org.example"
version = "1.0-SNAPSHOT"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    // REST
    implementation("org.springframework.boot:spring-boot-starter-web")

    // JPA/Hibernate
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")

    // WebClient (OpenAlex)
    implementation("org.springframework.boot:spring-boot-starter-webflux")

    // ✅ PostgreSQL Driver
    runtimeOnly("org.postgresql:postgresql:42.7.4")

    // ✅ Flyway + soporte PostgreSQL (NECESARIO para PostgreSQL 16.x)
    implementation("org.flywaydb:flyway-core")
    runtimeOnly("org.flywaydb:flyway-database-postgresql")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
}

tasks.test {
    useJUnitPlatform()
}