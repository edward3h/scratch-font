plugins {
    // Apply the application plugin to add support for building a CLI application in Java.
    application
}

repositories {
    // Use Maven Central for resolving dependencies.
    mavenCentral()
    maven(url = "https://jitpack.io")
}

dependencies {
    implementation("com.github.dcsch:typecast:master-SNAPSHOT")
    implementation("info.picocli:picocli:4.7.4")
    implementation("io.avaje:avaje-jsonb:1.5")
    implementation("io.soabase.record-builder:record-builder-core:37")
    annotationProcessor("io.avaje:avaje-jsonb-generator:1.5")
    annotationProcessor("io.soabase.record-builder:record-builder-processor:37")

}

testing {
    suites {
        // Configure the built-in test suite
        val test by getting(JvmTestSuite::class) {
            // Use JUnit Jupiter test framework
            useJUnitJupiter("5.9.3")
        }
    }
}

// Apply a specific Java toolchain to ease working on different environments.
java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(20))
    }
}

application {
    mainClass.set("org.ethelred.scratch.font.App")
}
