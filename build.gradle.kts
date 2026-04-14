import org.gradle.api.tasks.testing.logging.TestExceptionFormat

plugins {
    id("java")
    id("io.qameta.allure") version "2.12.0"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

val allureVersion = "2.32.0"

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

dependencies {
    // ═══════════════════════════════════════
    //  JUnit 5
    // ═══════════════════════════════════════
    testImplementation(platform("org.junit:junit-bom:5.10.2"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("org.junit.jupiter:junit-jupiter-params")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // ═══════════════════════════════════════
    //  Selenide
    // ═══════════════════════════════════════
    testImplementation("com.codeborne:selenide:7.14.0")

    // ═══════════════════════════════════════
    //  Jackson
    // ═══════════════════════════════════════
    testImplementation("com.fasterxml.jackson.core:jackson-databind:2.17.0")

    // ═══════════════════════════════════════
    //  Allure
    // ═══════════════════════════════════════
    testImplementation("io.qameta.allure:allure-junit5:$allureVersion")
    testImplementation("io.qameta.allure:allure-selenide:$allureVersion")
    testImplementation("io.qameta.allure:allure-rest-assured:$allureVersion")
}

tasks.test {
    useJUnitPlatform()
    ignoreFailures = true
    jvmArgs("-Dfile.encoding=UTF-8")
    systemProperty("file.encoding", "UTF-8")

    testLogging {
        lifecycle {
            events("started", "skipped", "failed", "standard_error", "standard_out")
            exceptionFormat = TestExceptionFormat.SHORT
        }
    }
}

tasks.register<Test>("negativeTest") {
    useJUnitPlatform {
        includeTags("negative")
    }
    group = "verification"
    description = "Run negative tests"
    testClassesDirs = sourceSets["test"].output.classesDirs
    classpath = sourceSets["test"].runtimeClasspath
}

tasks.register<Test>("positiveTest") {
    useJUnitPlatform {
        includeTags("positive")
    }
    group = "verification"
    description = "Run positive tests"
    testClassesDirs = sourceSets["test"].output.classesDirs
    classpath = sourceSets["test"].runtimeClasspath
}

tasks.register<Test>("skippedTest") {
    useJUnitPlatform {
        includeTags("skipped")
    }
    group = "verification"
    description = "Run skipped tests"
    testClassesDirs = sourceSets["test"].output.classesDirs
    classpath = sourceSets["test"].runtimeClasspath
}

tasks.register<Test>("brokenTest") {
    useJUnitPlatform {
        includeTags("broken")
    }
    group = "verification"
    description = "Run broken tests"
    testClassesDirs = sourceSets["test"].output.classesDirs
    classpath = sourceSets["test"].runtimeClasspath
}

allure {
    version.set(allureVersion)

    adapter {
        allureJavaVersion.set(allureVersion)
        aspectjVersion.set("1.9.23")
        autoconfigure.set(true)
        autoconfigureListeners.set(true)
        aspectjWeaver.set(true)

        frameworks {
            junit5 {
                enabled.set(true)
            }
        }
    }

    report {
        dependsOnTests.set(true)
    }
}