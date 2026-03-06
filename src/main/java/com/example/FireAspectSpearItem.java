package com.example;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class FireAspectSpearItem extends Item {
    public FireAspectSpearItem(Properties properties) {
        super(properties);
    }

    @Override
    public void hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        // Apply Fire Aspect effect: set the target on fire for 4 seconds (80 ticks)
        target.igniteForSeconds(4);
        super.hurtEnemy(stack, target, attacker);
    }
}
