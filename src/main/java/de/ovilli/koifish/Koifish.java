package de.ovilli.koifish;

import de.ovilli.koifish.entity.KoifishEntity;
import de.ovilli.koifish.registry.ModEntities;
import de.ovilli.koifish.registry.ModEntitySpawns;
import de.ovilli.koifish.registry.ModItemGroups;
import de.ovilli.koifish.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class Koifish implements ModInitializer {
    public static final String MOD_ID  = "koifish";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);


    @Override
    public void onInitialize() {
        ModEntities.registerModEntities();
        ModItems.registerModItems();
        ModItemGroups.registerItemGroups();
        FabricDefaultAttributeRegistry.register(ModEntities.KOIFISCH, KoifishEntity.createAttributes());
        ModEntitySpawns.registerEntitySpawns();
    }
}
