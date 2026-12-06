plugins { `java-library` }
java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}
tasks.withType<JavaCompile>().configureEach {
    options.release.set(25)
    options.encoding = "UTF-8"
}
dependencies {
    api("org.jmonkeyengine:jme3-core:3.10.0-stable")
    implementation("org.jmonkeyengine:jme3-plugins-json:3.10.0-stable")
    implementation("org.jmonkeyengine:jme3-plugins-json-gson:3.10.0-stable")
    runtimeOnly("org.jmonkeyengine:jme3-jogg:3.10.0-stable")
    implementation("org.jmonkeyengine:jme3-networking:3.10.0-stable")
    implementation("org.jmonkeyengine:jme3-niftygui:3.10.0-stable")

    implementation("iboxdb:iboxdb:4.14")
}
