package com.oilstick.item;

/**
 * Combat hooks reserved for future tuning. Launch is applied in {@link BaseballBatItem#hurtEnemy}.
 */
public final class OilStickCombat {
	private OilStickCombat() {
	}

	public static void register() {
		// Server-authoritative launch happens in BaseballBatItem.hurtEnemy.
	}
}
