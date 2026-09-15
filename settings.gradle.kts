pluginManagement {
	repositories {
		maven {
			name = "Fabric"
			url = uri("https://maven.fabricmc.net/")
		}
		maven {
			name = "Architectury"
			url = uri("https://maven.architectury.dev/")
		}
		maven {
			name = "NeoForge"
			url = uri("https://maven.neoforged.net/releases/")
		}
		mavenCentral()
		gradlePluginPortal()
	}
}

rootProject.name = "halfbright"

include("common")
include("fabric")
// TODO: Re-enable once NeoForge publishes a 26.3 build (maven.neoforged.net has none yet)
// and bump neoforge_version in gradle.properties.
// include("neoforge")
