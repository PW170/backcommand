plugins {
    java
}

group = "com.example.backcommand"
version = file("gradle.properties").readLines().first { it.startsWith("version=") }.substringAfter("version=")

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}


dependencies {
    compileOnly("io.papermc.paper:paper-api:1.20.4-R0.1-SNAPSHOT")
}

