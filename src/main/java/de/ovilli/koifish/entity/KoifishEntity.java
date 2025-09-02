package de.ovilli.koifish.entity;

import de.ovilli.koifish.entity.variant.KoifishVariant;
import de.ovilli.koifish.registry.ModItems;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.SwimAroundGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.SchoolingFishEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class KoifishEntity extends SchoolingFishEntity {
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState swimAnimationState = new AnimationState();
    public final AnimationState flopAnimationState = new AnimationState();

    private int idleAnimationTimeout = 0;

    private static final TrackedData<Integer> VARIANT =
            DataTracker.registerData(KoifishEntity.class, TrackedDataHandlerRegistry.INTEGER);

    public KoifishEntity(EntityType<? extends KoifishEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return SchoolingFishEntity.createMobAttributes()
                .add(EntityAttributes.MAX_HEALTH, 5.0D)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.25D);
    }

    private void setupIdleAnimation() {
        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 40;
            this.idleAnimationState.start(this.age);
        } else {
            --this.idleAnimationTimeout;
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient()) {
            this.setupIdleAnimation();
        }
    }

    @Override
    public int getMaxGroupSize() {
        return 5;
    }

    @Override
    public ItemStack getBucketItem() {
        return new ItemStack(ModItems.KOIFISH_BUCKET);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENTITY_SALMON_AMBIENT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_SALMON_DEATH;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_SALMON_HURT;
    }

    @Override
    protected SoundEvent getFlopSound() {
        return SoundEvents.ENTITY_SALMON_FLOP;
    }



    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(VARIANT, KoifishVariant.DEFAULT.getId());
    }

    public KoifishVariant getVariant() {
        return KoifishVariant.byId(this.dataTracker.get(VARIANT));
    }

    public void setVariant(KoifishVariant variant) {
        this.dataTracker.set(VARIANT, variant.getId());
    }

    @Override
    public void writeData(net.minecraft.storage.WriteView view) {
        super.writeData(view);
        view.putInt("Variant", this.getVariant().getId());
    }

    @Override
    public void readData(net.minecraft.storage.ReadView view) {
        super.readData(view);
        int variantId = view.getInt("Variant", KoifishVariant.DEFAULT.getId());
        this.setVariant(KoifishVariant.byId(variantId));
    }

    @Nullable
    @Override
    public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason,
                                 @Nullable EntityData entityData) {
        KoifishVariant[] variants = KoifishVariant.values();
        this.setVariant(variants[this.random.nextInt(variants.length)]);
        return super.initialize(world, difficulty, spawnReason, entityData);
    }


    @Override
    protected void initGoals() {
        super.initGoals();
        this.goalSelector.add(1, new SwimAroundGoal(this, 1.0, 40));
        this.goalSelector.add(3, new net.minecraft.entity.ai.goal.LookAroundGoal(this));
    }

    public void dropKoifishItems() {
        if (!this.getWorld().isClient()) {
            int amount = 1;
            ServerWorld serverWorld = (ServerWorld) this.getWorld();
            for (int i = 0; i < amount; i++) {
                this.dropItem(serverWorld, ModItems.RAW_KOI);
            }
        }
    }

    @Override
    public void onDeath(DamageSource source) {
        super.onDeath(source);
        dropKoifishItems();
    }
}
