package net.HearthianDev.alloyoftime.utils.Initializers;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import static net.HearthianDev.alloyoftime.AlloyOfTime.MODID;


public class OreGeneration {
    public static final ResourceKey<PlacedFeature> ALUMINIUM_ORE_PLACED_KEY = ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(MODID,"ore_aluminium"));

    public static void initOreGeneration() {
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_ORES, ALUMINIUM_ORE_PLACED_KEY);
    }
}
