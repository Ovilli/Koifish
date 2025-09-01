package de.ovilli.koifish.entity.ai;

import de.ovilli.koifish.entity.KoifishEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.util.math.Vec3d;


import java.util.EnumSet;

public class KoifishSwimGoal extends Goal {
    private final KoifishEntity koifish;
    private final double speed;
    private final int interval;
    private int timer;

    public KoifishSwimGoal(KoifishEntity koifish, double speed, int interval) {
        this.koifish = koifish;
        this.speed = speed;
        this.interval = interval;
        this.setControls(EnumSet.of(Goal.Control.MOVE));
    }

    @Override
    public boolean canStart() {
        return this.koifish.isTouchingWater() && this.koifish.getRandom().nextInt(this.interval) == 0;
    }

    @Override
    public boolean shouldContinue() {
        return this.timer > 0 && this.koifish.isTouchingWater();
    }


    @Override
    public void start() {
        Vec3d randomPos = getRandomWaterPos();
        if (randomPos != null) {
            this.koifish.getNavigation().startMovingTo(randomPos.x, randomPos.y, randomPos.z, this.speed);
            this.timer = 40 + this.koifish.getRandom().nextInt(60); // swim for 2–5 seconds
        }
    }

    @Override
    public void stop() {
        this.koifish.getNavigation().stop();
    }

    @Override
    public void tick() {
        if (--this.timer <= 0 || !this.koifish.getNavigation().isFollowingPath()) {
            Vec3d randomPos = getRandomWaterPos();
            if (randomPos != null) {
                this.koifish.getNavigation().startMovingTo(randomPos.x, randomPos.y, randomPos.z, this.speed);
                this.timer = 40 + this.koifish.getRandom().nextInt(60);
            }
        }
    }

    private Vec3d getRandomWaterPos() {
        double x = this.koifish.getX() + (this.koifish.getRandom().nextDouble() - 0.5D) * 8.0D;
        double y = this.koifish.getY() + (this.koifish.getRandom().nextDouble() - 0.5D) * 2.0D;
        double z = this.koifish.getZ() + (this.koifish.getRandom().nextDouble() - 0.5D) * 8.0D;
        return new Vec3d(x, y, z);
    }
}
