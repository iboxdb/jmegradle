plugins {
    application
    id("io.github.javapackager") version "2.0.0"
}
java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}
tasks.withType<JavaCompile>().configureEach { options.release.set(25) }
application {
    mainClass.set("com.mygame.desktop.DesktopLauncher")
    applicationDefaultJvmArgs = buildList {
        if (25 >= 25) add("-XX:+UseCompactObjectHeaders")
        if (System.getProperty("os.name").lowercase().contains("mac")) add("-XstartOnFirstThread")
    }
}
dependencies {
    implementation(project(":app"))
    implementation("org.jmonkeyengine:jme3-desktop:3.10.0-stable")
    implementation("org.jmonkeyengine:jme3-lwjgl3:3.10.0-stable")

}
apply(from = rootProject.file("gradle/libs/desktop-assets.gradle"))
apply(from = rootProject.file("gradle/libs/verified-download.gradle"))
tasks.register<io.github.javapackager.gradle.PackageTask>("releaseDesktop")
apply(from = rootProject.file("gradle/libs/desktop-release.gradle"))
apply(from = rootProject.file("gradle/libs/windows-proton.gradle"))
