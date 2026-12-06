plugins { `java-library` }

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}
tasks.withType<JavaCompile>().configureEach { options.release.set(25) }
sourceSets.main {
    resources.setSrcDirs(listOf(file("src/main/assets")))
}

// Desktop distributions use the replaceable bucket JARs produced by packGameAssets.
tasks.jar { enabled = false }
