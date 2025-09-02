package de.ovilli.koifish.client.entity;

import de.ovilli.koifish.client.entity.animations.ModAnimations;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class KoifishModel extends EntityModel<KoifishRenderState> {
    public static final EntityModelLayer KOIFISH = new EntityModelLayer(
            Identifier.of(de.ovilli.koifish.Koifish.MOD_ID, "koifish"), "main");

    private final Animation swimAnimation;
    private final Animation idleAnimation;
    private final Animation flopAnimation;

    private final ModelPart Koifish;
    private final ModelPart body;
    private final ModelPart right_fin;
    private final ModelPart left_fin;
    private final ModelPart fin_top;
    private final ModelPart tail;

    public KoifishModel(ModelPart root) {
        super(root);
        this.Koifish = root.getChild("Koifish");
        this.body = Koifish.getChild("body");
        this.right_fin = body.getChild("right_fin");
        this.left_fin = body.getChild("left_fin");
        this.fin_top = Koifish.getChild("fin_top");
        this.tail = Koifish.getChild("tail");


        this.swimAnimation = ModAnimations.SWIM.createAnimation(root);
        this.idleAnimation = ModAnimations.IDLE.createAnimation(root);
        this.flopAnimation = ModAnimations.FLOP.createAnimation(root);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();

        ModelPartData Koifish = modelPartData.addChild("Koifish",
                ModelPartBuilder.create(),
                ModelTransform.of(0.0F, 19.0F, 0.0F, 0.0F, 0.0F, 0.0F));

        ModelPartData body = Koifish.addChild("body",
                ModelPartBuilder.create()
                        .uv(0, 0)
                        .cuboid(-1.0F, -1.5F, -3.0F, 2.0F, 3.0F, 6.0F, new Dilation(0.0F)),
                ModelTransform.of(0.0F, -1.5F, 0.0F, 0.0F, 0.0F, 0.0F));

        ModelPartData right_fin = body.addChild("right_fin",
                ModelPartBuilder.create()
                        .uv(0, 15).cuboid(-3.0F, -2.0F, 1.0F, 2.0F, 2.0F, 0.1F, new Dilation(0.0F))
                        .uv(16, 2).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 0.1F, new Dilation(0.0F)),
                ModelTransform.of(-1.0F, 1.5F, 0.0F, 0.0F, 0.7854F, 0.0F));

        ModelPartData left_fin = body.addChild("left_fin",
                ModelPartBuilder.create()
                        .uv(4, 15).cuboid(1.0F, -2.0F, 1.0F, 2.0F, 2.0F, 0.1F, new Dilation(0.0F))
                        .uv(16, 0).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 0.1F, new Dilation(0.0F)),
                ModelTransform.of(1.0F, 1.5F, 0.0F, 0.0F, -0.7854F, 0.0F));

        ModelPartData fin_top = Koifish.addChild("fin_top",
                ModelPartBuilder.create()
                        .uv(0, 9).cuboid(0.0F, -1.0F, 1.0F, 0.1F, 1.0F, 5.0F, new Dilation(0.0F)),
                ModelTransform.of(0.0F, -3.0F, -3.0F, 0.0F, 0.0F, 0.0F));

        ModelPartData tail = Koifish.addChild("tail",
                ModelPartBuilder.create()
                        .uv(12, 11).cuboid(0.0F, -1.5F, 0.0F, 0.1F, 3.0F, 2.0F, new Dilation(0.0F)),
                ModelTransform.of(0.0F, -1.5F, 3.0F, 0.0F, 0.0F, 0.0F));

        return TexturedModelData.of(modelData, 32, 32);
    }

    @Override
    public void setAngles(KoifishRenderState state) {
        super.setAngles(state);
        this.setHeadAngles(state.relativeHeadYaw, state.pitch);

        // Idle always applies
        this.idleAnimation.apply(state.idleAnimationState, state.age, 1f);

        // Play swimming if in water
        this.swimAnimation.apply(state.swimAnimationState, state.age, 1f);

        // Play flopping if out of water
        this.flopAnimation.apply(state.flopAnimationState, state.age, 1f);
    }

    private void setHeadAngles(float headYaw, float headPitch) {
        headYaw = MathHelper.clamp(headYaw, -30.0F, 30.0F);
        headPitch = MathHelper.clamp(headPitch, -25.0F, 45.0F);

        this.Koifish.yaw = headYaw * 0.017453292F;
        this.Koifish.pitch = headPitch * 0.017453292F;
    }
}
