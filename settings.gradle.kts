dependencyResolutionManagement {
    versionCatalogs {
        create("customLibs") {
            from(files("gradle/customLibs.versions.toml"))
        }
    }
}

include("bom")