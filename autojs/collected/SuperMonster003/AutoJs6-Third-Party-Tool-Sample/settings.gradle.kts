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
        // The contract libraries from a local repository instead of Maven Central (see gradle.properties).
        providers.gradleProperty("autojs6.pluginApiRepo").orNull?.takeIf { it.isNotBlank() }?.let { path ->
            maven {
                name = "autojs6PluginApi"
                url = uri(path)
                content { includeGroup("io.github.supermonster003") }
            }
        }
        google()
        mavenCentral()
    }
}

rootProject.name = "autojs6-third-party-tool-sample"

include(":ktsample", ":javasample")
