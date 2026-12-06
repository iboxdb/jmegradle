### iBoxDB Gradle example with jMonkeyEngine

Goto Project ![ReadMe](MyGame_25/README.md)

```sh
Use `./gradlew :platform-desktop:run` on macOS/Linux and
`.\gradlew.bat :platform-desktop:run` on Windows.
```

Goto Setting ![settings.gradle.kts](MyGame_25/settings.gradle.kts) to add Maven Uri

```java
dependencyResolutionManagement {
    repositories {
        mavenCentral()
        maven {
            url = uri("https://github.com/iboxdb/teadb/raw/repository")
        }
    }
}
```

Goto Build ![build.gradle](MyGame_25/app/build.gradle.kts) to add implementation

```java
dependencies {
    implementation("org.jmonkeyengine:jme3-niftygui:3.10.0-stable")
    implementation("iboxdb:iboxdb:4.14")
}
```


