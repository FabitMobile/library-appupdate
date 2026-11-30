pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
        maven("https://developer.huawei.com/repo/")
        maven("https://nexus-external.rustore.ru/repository/maven-rustore-exposed")
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven("https://developer.huawei.com/repo/")
        maven("https://nexus-external.rustore.ru/repository/maven-rustore-exposed")
    }
}

rootProject.name = "library-appupdate"
include(":core")
include(":googleplay")
include(":appgallery")
include(":rustore")
