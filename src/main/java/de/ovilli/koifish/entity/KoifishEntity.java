package de.ovilli.koifish.entity;

import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.SwimAroundGoal;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.SchoolingFishEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.function.IntFunction;

public class KoifishEntity extends SchoolingFishEntity {

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState swimAnimationState = new AnimationState();
    public final AnimationState flopAnimationState = new AnimationState();

    private int idleAnimationTimeout = 0;

    private static final TrackedData<Integer> VARIANT =
            DataTracker.registerData(KoifishEntity.class, TrackedDataHandlerRegistry.INTEGER);

    public KoifishEntity(EntityType<? extends KoifishEntity> type, World world) {
        super(type, world);
        this.dataTracker.set(VARIANT, Variant.DEFAULT.index);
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
        return new ItemStack(Items.SALMON_BUCKET);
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
        builder.add(VARIANT, Variant.DEFAULT.index);
    }

    public void setVariant(Variant variant) {
        this.dataTracker.set(VARIANT, variant.index);
    }

    public Variant getVariant() {
        return Variant.FROM_INDEX.apply(this.dataTracker.get(VARIANT));
    }

    @Nullable
    @Override
    public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty,
                                 SpawnReason spawnReason, @Nullable EntityData entityData) {
        int rand = this.random.nextInt(100);
        if (rand < 30) setVariant(Variant.SMALL);
        else if (rand < 80) setVariant(Variant.MEDIUM);
        else setVariant(Variant.LARGE);

        return super.initialize(world, difficulty, spawnReason, entityData);
    }

    public float getVariantScale() {
        return this.getVariant().scale;
    }

    @Override
    protected void initGoals() {
        super.initGoals();
        this.goalSelector.add(1, new SwimAroundGoal(this, 1.0, 40)); // speed + chance
        this.goalSelector.add(3, new net.minecraft.entity.ai.goal.LookAroundGoal(this));
    }


    public void dropKoifishItems() {
        if (!this.getWorld().isClient()) {
            int amount;
            switch (this.getVariant()) {
                case SMALL -> amount = 1;
                case MEDIUM -> amount = 2;
                case LARGE -> amount = 3;
                default -> amount = 1;
            }

            ServerWorld serverWorld = (ServerWorld) this.getWorld();
            for (int i = 0; i < amount; i++) {
                this.dropItem(serverWorld, Items.COD);
            }
        }
    }



    @Override
    public void onDeath(DamageSource source) {
        super.onDeath(source);
        dropKoifishItems();
    }

    public enum Variant {
        SMALL("small", 0, 0.5f),
        MEDIUM("medium", 1, 1.0f),
        LARGE("large", 2, 1.5f);

        public static final Variant DEFAULT = MEDIUM;
        static final IntFunction<Variant> FROM_INDEX = index -> {
            if (index < 0) return SMALL;
            if (index > 2) return LARGE;
            return values()[index];
        };

        final String id;
        final int index;
        final float scale;

        Variant(String id, int index, float scale) {
            this.id = id;
            this.index = index;
            this.scale = scale;
        }

        public String getId() {
            return this.id;
        }
    }
}
