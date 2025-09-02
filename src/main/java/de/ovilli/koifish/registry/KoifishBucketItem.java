package de.ovilli.koifish.registry;

import de.ovilli.koifish.entity.KoifishEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.item.BucketItem;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class KoifishBucketItem extends BucketItem {

    public KoifishBucketItem(FlowableFluid fluid, Settings settings) {
        super(fluid, settings);
    }

    @Override
    public void onEmptied(@Nullable LivingEntity user, World world, ItemStack stack, BlockPos pos) {
        super.onEmptied(user, world, stack, pos);

        if (!world.isClient()) {
            ServerWorld serverWorld = (ServerWorld) world;

            KoifishEntity koifish = ModEntities.KOIFISCH.create(
                    serverWorld,
                    entity -> {},
                    pos,
                    SpawnReason.BUCKET,
                    true,
                    false
            );

            if (koifish != null) {
                serverWorld.spawnEntity(koifish);
            }
        }
    }
}
