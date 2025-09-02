package de.ovilli.koifish.client.entity;

import com.google.common.collect.Maps;
import de.ovilli.koifish.Koifish;
import de.ovilli.koifish.entity.KoifishEntity;
import de.ovilli.koifish.entity.variant.KoifishVariant;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

import java.util.Map;

public class KoifishRenderer extends MobEntityRenderer<KoifishEntity, KoifishRenderState, KoifishModel> {

    private static final Map<KoifishVariant, Identifier> LOCATION_BY_VARIANT =
            Util.make(Maps.newEnumMap(KoifishVariant.class), map -> {
                map.put(KoifishVariant.DEFAULT, Identifier.of(Koifish.MOD_ID, "textures/entity/koi_fish.png"));
                map.put(KoifishVariant.GREY, Identifier.of(Koifish.MOD_ID, "textures/entity/koi_fish_grey.png"));
                map.put(KoifishVariant.BENIGOI, Identifier.of(Koifish.MOD_ID, "textures/entity/koi_fish_benigoi.png"));
                map.put(KoifishVariant.CHAGOI, Identifier.of(Koifish.MOD_ID, "textures/entity/koi_fish_chagoi.png"));
                map.put(KoifishVariant.OGON, Identifier.of(Koifish.MOD_ID, "textures/entity/koi_fish_ogon.png"));
                map.put(KoifishVariant.PLATINUM, Identifier.of(Koifish.MOD_ID, "textures/entity/koi_fish_platinum.png"));
            });

    public KoifishRenderer(EntityRendererFactory.Context context) {
        super(context, new KoifishModel(context.getPart(KoifishModel.KOIFISH)), 0.75f);
    }

    @Override
    public Identifier getTexture(KoifishRenderState state) {
        return LOCATION_BY_VARIANT.getOrDefault(state.variant,
                Identifier.of(Koifish.MOD_ID, "textures/entity/koi_fish.png"));
    }

    @Override
    public void render(KoifishRenderState state, MatrixStack matrices,
                       VertexConsumerProvider vertexConsumers, int light) {

        if (state.baby) {
            matrices.scale(0.5f, 0.5f, 0.5f);
        }

        if (state.flopAnimationState.isRunning()) {
            matrices.translate(0.0f, 0.25f, 0.0f);
            matrices.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_Z.rotationDegrees(90f));
        }

        super.render(state, matrices, vertexConsumers, light);
    }

    @Override
    public KoifishRenderState createRenderState() {
        return new KoifishRenderState();
    }

    @Override
    public void updateRenderState(KoifishEntity entity, KoifishRenderState state, float partialTick) {
        super.updateRenderState(entity, state, partialTick);

        state.idleAnimationState.copyFrom(entity.idleAnimationState);
        state.swimAnimationState.copyFrom(entity.swimAnimationState);
        state.flopAnimationState.copyFrom(entity.flopAnimationState);

        // entity.getVariant() should return KoifishVariant now
        state.variant = entity.getVariant();
    }
}
