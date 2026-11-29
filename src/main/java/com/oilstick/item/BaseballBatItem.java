package com.oilstick.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;

/**
 * Baseball bat with a configured vertical launch height (blocks).
 * Horizontal knockback stays at vanilla sword levels.
 */
public class BaseballBatItem extends SwordItem {
	private final double launchHeight;

	public BaseballBatItem(Tier tier, int attackDamageBonus, float attackSpeed, double launchHeight, Properties properties) {
		super(tier, properties.attributes(SwordItem.createAttributes(tier, attackDamageBonus, attackSpeed)));
		this.launchHeight = launchHeight;
	}

	public double getLaunchHeight() {
		return launchHeight;
	}

	/**
	 * Approximate peak height under Minecraft gravity (0.08/tick) ignoring drag:
	 * {@code v = sqrt(2 * g * h)}.
	 */
	public static double velocityForHeight(double heightBlocks) {
		return Math.sqrt(2.0 * 0.08 * heightBlocks);
	}

	public void applyVerticalLaunch(LivingEntity target) {
		var motion = target.getDeltaMovement();
		double vy = velocityForHeight(launchHeight);
		target.setDeltaMovement(motion.x, Math.max(motion.y, 0.0) + vy, motion.z);
		target.hurtMarked = true;
		target.hasImpulse = true;
	}

	@Override
	public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
		boolean result = super.hurtEnemy(stack, target, attacker);
		if (!target.level().isClientSide) {
			applyVerticalLaunch(target);
		}
		return result;
	}
}
