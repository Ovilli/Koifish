package de.ovilli.koifish.registry;

import de.ovilli.koifish.Koifish;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.world.biome.BiomeKeys;

public class ModEntitySpawns {

    public static void registerEntitySpawns() {
        // Only spawn in warm ocean biomes (coral reefs)
        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(BiomeKeys.WARM_OCEAN),
                SpawnGroup.WATER_CREATURE,
                ModEntities.KOIFISCH,
                7,
                1,
                5
        );

        Koifish.LOGGER.info("Registered Koifish spawns in coral reefs!");
    }
}
