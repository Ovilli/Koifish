package de.ovilli.koifish.client.entity;

import de.ovilli.koifish.entity.variant.KoifishVariant;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.AnimationState;

public class KoifishRenderState extends LivingEntityRenderState {
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState swimAnimationState = new AnimationState();
    public final AnimationState flopAnimationState = new AnimationState();

    public KoifishVariant variant = KoifishVariant.DEFAULT;
}
