package com.example;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class LightningSwordItem extends Item {
    public LightningSwordItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player user, InteractionHand hand) {
        if (level.isClientSide()) {
            return InteractionResult.PASS;
        }

        BlockPos frontOfPlayer = user.blockPosition().relative(user.getDirection(), 10);

        LightningBolt lightningBolt = new LightningBolt(EntityType.LIGHTNING_BOLT, level);
        lightningBolt.setPos(frontOfPlayer.getCenter());
        level.addFreshEntity(lightningBolt);

        // Prevent accidental spam while still feeling responsive.
        user.getCooldowns().addCooldown(user.getItemInHand(hand), 10);
        return InteractionResult.SUCCESS;
    }
}
