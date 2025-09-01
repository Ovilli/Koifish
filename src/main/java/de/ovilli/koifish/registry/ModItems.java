package de.ovilli.koifish.registry;

import de.ovilli.koifish.Koifish;
import net.minecraft.item.Item;
import net.minecraft.item.Item.Settings;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item RAW_KOI = registerItem("raw_koi", Item::new);
    public static final Item COOKED_KOI = registerItem("cooked_koi", Item::new);

    public static final Item KOI_SPAWN_EGG = registerItem("koi_spawn_egg",
            setting -> new SpawnEggItem(ModEntities.KOIFISCH, setting));



    private static Item registerItem(String name, java.util.function.Function<Settings, Item> function) {
        return Registry.register(Registries.ITEM, Identifier.of(Koifish.MOD_ID, name),
                function.apply(new Item.Settings()));
    }

    public static void registerModItems() {
        Koifish.LOGGER.info("Registering Mod Items for " + Koifish.MOD_ID);

    }
}
