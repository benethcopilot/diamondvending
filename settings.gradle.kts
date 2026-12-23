pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
        maven("https://maven.fabricmc.net/") { name = "FabricMC" }
        maven("https://maven.neoforged.net/releases/") { name = "NeoForged" }
        maven("https://maven.kikugie.dev/releases") { name = "KikuGie Releases" }
        maven("https://maven.kikugie.dev/snapshots") { name = "KikuGie Snapshots" }
    }
    plugins {
        // Uploads releases to Modrinth and CurseForge (see "Releasing" in docs/dev-setup.md)
        id("me.modmuss50.mod-publish-plugin") version "2.2.1"
    }
}

plugins {
    id("dev.kikugie.stonecutter") version "0.10.1"
    // Applies the right Loom variant for obfuscated (1.21.1) and unobfuscated (26.1+) Minecraft
    id("dev.kikugie.loom-back-compat") version "0.4.2"
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

stonecutter {
    create(rootProject) {
        /** Creates `versions/{project}-{loader}` nodes, each built by `build.{loader}.gradle.kts`. */
        fun match(project: String, vararg loaders: String, version: String = project) {
            for (loader in loaders) version("$project-$loader", version).buildscript("build.$loader.gradle.kts")
        }

        match("1.21.1", "fabric", "neoforge")
        match("26.1", "fabric", "neoforge", version = "26.1.2")
        match("1.20.1", "forge")
        vcsVersion = "26.1-neoforge"
    }
}

rootProject.name = "diamondvending"
