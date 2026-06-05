plugins {
    kotlin("jvm") version "2.1.20"
}

group = "com.ffucks"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}