package de.ovilli.koifish.registry;


import de.ovilli.koifish.Koifish;
import de.ovilli.koifish.entity.KoifishEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModEntities {

    private static final RegistryKey<EntityType<?>> KOIFISH_KEY =
            RegistryKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(Koifish.MOD_ID, "koifish"));

    public static final EntityType<KoifishEntity> KOIFISCH = Registry.register(Registries.ENTITY_TYPE,
            Identifier.of(Koifish.MOD_ID, "koifish"),
            EntityType.Builder.create(KoifishEntity::new, SpawnGroup.CREATURE)
                    .dimensions(0.4f, 0.6f).build(KOIFISH_KEY));

    public static void registerModEntities() {
        Koifish.LOGGER.info("Registering Mod Entities for " + Koifish.MOD_ID);
    }
}
