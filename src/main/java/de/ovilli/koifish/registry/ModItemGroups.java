package de.ovilli.koifish.registry;


import de.ovilli.koifish.Koifish;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup KOI_ITEMS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(Koifish.MOD_ID, "koifish_items"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.KOIFISH_SPAWN_EGG))
                    .displayName(Text.translatable("itemgroup.koifish.cooked_koi"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.RAW_KOI);
                        entries.add(ModItems.COOKED_KOI);
                        entries.add(ModItems.KOIFISH_SPAWN_EGG);
                        entries.add(ModItems.KOIFISH_BUCKET);
                    }).build());


    public static void registerItemGroups() {
        Koifish.LOGGER.info("Registering Item Groups for " + Koifish.MOD_ID);
    }
}