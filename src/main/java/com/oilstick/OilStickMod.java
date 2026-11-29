package com.oilstick;

import com.oilstick.item.ModItems;
import com.oilstick.item.OilStickCombat;
import net.fabricmc.api.ModInitializer;

public final class OilStickMod implements ModInitializer {
	public static final String MOD_ID = "oilstick";

	@Override
	public void onInitialize() {
		ModItems.register();
		OilStickCombat.register();
	}
}
