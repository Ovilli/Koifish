package de.ovilli.koifish.entity.variant;

import com.mojang.serialization.Codec;

import java.util.Arrays;
import java.util.Comparator;

public enum KoifishVariant {
    DEFAULT(0),
    GREY(1),
    BENIGOI(2),
    CHAGOI(3),
    OGON(4),
    PLATINUM(5);

    private static final KoifishVariant[] BY_ID = Arrays.stream(values()).sorted(Comparator.
            comparingInt(KoifishVariant::getId)).toArray(KoifishVariant[]::new);
    private final int id;

    KoifishVariant(int id) {
        this.id = id;
    }

    public int getId() {
        return this.id;
    }

    public static KoifishVariant byId(int id) {
        return BY_ID[id % BY_ID.length];
    }
}