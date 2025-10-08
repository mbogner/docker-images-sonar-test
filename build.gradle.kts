plugins {
    java
    id("org.sonarqube") version "6.3.1.5724"
    jacoco
}

dependencies {
    // https://mvnrepository.com/artifact/org.assertj/assertj-core
    testImplementation("org.assertj:assertj-core:3.27.6")
    // https://mvnrepository.com/artifact/org.junit.jupiter/junit-jupiter-api
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.14.0")
    // https://mvnrepository.com/artifact/org.junit.jupiter/junit-jupiter-engine
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.14.0")
    // https://mvnrepository.com/artifact/org.junit.platform/junit-platform-launcher
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.14.0")
}

tasks {
    withType<Test>().configureEach {
        useJUnitPlatform()
    }
    withType<JacocoReport>().configureEach {
        reports {
            xml.required.set(true)
            html.required.set(false)
        }
    }
    withType<Copy>().configureEach {
        duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    }
    named("sonar") {
        dependsOn("jacocoTestReport")
    }
}

sonar {
    properties {
        property("sonar.projectKey", "test")
        property("sonar.host.url", "http://localhost:9000")
    }
}

repositories {
    mavenLocal()
    mavenCentral()
}