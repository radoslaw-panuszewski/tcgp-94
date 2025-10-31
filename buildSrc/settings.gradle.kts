pluginManagement {
    repositories {
        // internal mavens
    }
}

plugins {
    id("dev.panuszewski.typesafe-conventions") version "0.9.1"
}

typesafeConventions {
    autoPluginDependencies = true
    allowTopLevelBuild = false
}