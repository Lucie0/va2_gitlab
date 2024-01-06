pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }

    // step 2
    // repositories ze orig settings.gradle
    repositories {
        // Depending on AndroidX Snapshot Builds to get the latest CameraX libs.
        maven { setUrl("https://androidx.dev/snapshots/builds/6787662/artifacts/repository/")}
    }
}

rootProject.name = "ThoughtsReader"
include(":app")
