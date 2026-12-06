plugins {
    base
    id("com.diffplug.spotless") version "8.10.3"
}

apply(from = "gradle/java-format.gradle")

allprojects {
    group = "com.mygame"
    version = "1.0.0"
    tasks.withType<org.gradle.api.tasks.bundling.AbstractArchiveTask>().configureEach {
        isPreserveFileTimestamps = false
        isReproducibleFileOrder = true
    }
    configurations.configureEach {
        resolutionStrategy.eachDependency {
            // Auxiliary libraries such as drako have independent release versions.
            if (requested.group == "org.jmonkeyengine" && requested.name.startsWith("jme3-")
                    && requested.name != "jme3-android-native") {
                useVersion(when (requested.name) {
                    "jme3-testdata" -> "2026-10-31-3"
                    else -> "3.10.0-stable"
                })
                because("All engine modules must use the selected jMonkeyEngine release")
            }
        }
    }
}
