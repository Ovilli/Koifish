package de.ovilli.koifish.registry;

import net.minecraft.component.type.FoodComponent;

public class ModFoodComponents {



    public static final FoodComponent RAW_KOI = new FoodComponent.Builder().nutrition(4).saturationModifier(0.15f).build();
    public static final FoodComponent COOKED_KOI = new FoodComponent.Builder().nutrition(8).saturationModifier(0.3f).build();

}