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
// TODO: Re-enable once a NeoForge 26.4 build fixes the title-screen crash in 26.4.0.0-beta
// (NPE "sibling is null" during screen narration, happens even without Halfbright's mixins)
// and bump neoforge_version in gradle.properties.
// include("neoforge")
