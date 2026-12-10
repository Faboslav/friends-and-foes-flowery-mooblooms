val IS_CI = System.getenv("CI") == "true"

plugins {
	id("dev.kikugie.stonecutter")
	id("net.neoforged.moddev") version "2.0.150" apply false
	id("net.fabricmc.fabric-loom") version "1.19-SNAPSHOT" apply false
	id("net.fabricmc.fabric-loom-remap") version "1.19-SNAPSHOT" apply false
}

stonecutter {
	parameters {
		filters.exclude("**/*.accesswidener")

		replacements.string(current.parsed >= "26.4") {
			replace("Mth.clamp(", "Math.clamp(")
			replace(".sound(SoundType.", ".sound(BlockSoundSets.")
			replace("net.minecraft.world.level.levelgen.WorldGenerationContext", "net.minecraft.world.level.levelgen.VerticalAnchor")
			replace("new WorldGenerationContext(", "VerticalAnchor.Context.from(")
			replace("net.minecraft.world.level.NoiseColumn", "net.minecraft.world.level.levelgen.NoiseColumn")
			replace(".getBaseHeight(", ".getFirstFreeHeight(")
		}

		replacements.string(current.parsed >= "1.21.11") {
			replace("ResourceLocation", "Identifier")
			replace("net.minecraft.Util", "net.minecraft.util.Util")
		}
	}
}

if (IS_CI) stonecutter active null
else stonecutter active "26.4" /* [SC] DO NOT EDIT */