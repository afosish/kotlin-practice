plugins {
    kotlin("jvm") version "2.2.0"
    application
}

group = "com.practice.marketplace"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.0")
}

tasks.test {
    useJUnitPlatform()
}

application {
    mainClass.set("com.practice.marketplace.MainKt")
}

kotlin {
    jvmToolchain(21)
}

