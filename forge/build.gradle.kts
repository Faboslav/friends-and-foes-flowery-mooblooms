plugins {
	`multiloader-loader`
	id("net.neoforged.moddev.legacyforge")
	id("dev.kikugie.fletching-table.lexforge") version "0.1.0-alpha.23"
}

fletchingTable {
	j52j.register("main") {
		extension("json", "**/*.json5")
	}
}

legacyForge {
	enable {
		forgeVersion = "${commonMod.mc}-${commonMod.dep("forge")}"
	}
}

dependencies {
	// Required dependencies
	val friendsAndFoesWithDeps: List<Dependency> = fletchingTable.modrinthBundle("friends-and-foes-forge", commonMod.mc, "forge") {
		recursive = true
		include("required")
	}
	for (mod in friendsAndFoesWithDeps) modImplementation(mod)
}

legacyForge {
	runs {
		register("client") {
			client()
			ideFolderName = "Forge"
			ideName = "Forge Client (${project.path})"
		}
		register("server") {
			server()
			ideFolderName = "Forge"
			ideName = "Forge Server (${project.path})"
		}
	}

	parchment {
		commonMod.depOrNull("parchment")?.let {
			mappingsVersion = it
			minecraftVersion = commonMod.mc
		}
	}

	mods {
		register(commonMod.id) {
			sourceSet(sourceSets.main.get())
		}
	}
}

sourceSets.main {
	resources.srcDir("src/generated/resources")
}

tasks {
	jar {
		finalizedBy("reobfJar")
	}
}
