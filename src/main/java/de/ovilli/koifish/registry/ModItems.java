package de.ovilli.koifish.registry;

import de.ovilli.koifish.Koifish;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.BucketItem;
import net.minecraft.item.Item;
import net.minecraft.item.Item.Settings;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;


public class ModItems {



    public static final Item KOIFISH_SPAWN_EGG = registerItem("koi_spawn_egg",
            setting -> new SpawnEggItem(ModEntities.KOIFISCH, setting));

    public static final Item RAW_KOI = registerItem("raw_koi", setting -> new Item(setting
            .food(ModFoodComponents.RAW_KOI)));

    public static final Item COOKED_KOI = registerItem("cooked_koi", setting -> new Item(setting
            .food(ModFoodComponents.COOKED_KOI)));


    public static final Item KOIFISH_BUCKET = registerItem("koi_bucket.json",
            settings -> new KoifishBucketItem(Fluids.WATER, settings));







    private static Item registerItem(String name, Function<Settings, Item> function) {
        return Registry.register(Registries.ITEM, Identifier.of(Koifish.MOD_ID, name),
                function.apply(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Koifish.MOD_ID, name)))));
    }
    public static void registerModItems() {
        Koifish.LOGGER.info("Registering Mod Items for " + Koifish.MOD_ID);
    }
}