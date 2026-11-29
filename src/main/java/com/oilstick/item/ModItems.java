package com.oilstick.item;

import com.oilstick.OilStickMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public final class ModItems {
	public static final BaseballBatItem WOODEN_BAT = register("wooden_bat",
		new BaseballBatItem(Tiers.WOOD, 2, -2.4F, 31.0, new Item.Properties()));
	public static final BaseballBatItem STONE_BAT = register("stone_bat",
		new BaseballBatItem(Tiers.STONE, 3, -2.4F, 62.0, new Item.Properties()));
	public static final BaseballBatItem GOLDEN_BAT = register("golden_bat",
		new BaseballBatItem(Tiers.GOLD, 2, -2.4F, 125.0, new Item.Properties()));
	public static final BaseballBatItem IRON_BAT = register("iron_bat",
		new BaseballBatItem(Tiers.IRON, 4, -2.4F, 250.0, new Item.Properties()));
	public static final BaseballBatItem DIAMOND_BAT = register("diamond_bat",
		new BaseballBatItem(Tiers.DIAMOND, 5, -2.4F, 500.0, new Item.Properties()));
	public static final BaseballBatItem NETHERITE_BAT = register("netherite_bat",
		new BaseballBatItem(Tiers.NETHERITE, 6, -2.4F, 1000.0,
			new Item.Properties().fireResistant()));

	private ModItems() {
	}

	private static BaseballBatItem register(String path, BaseballBatItem item) {
		return Registry.register(
			BuiltInRegistries.ITEM,
			ResourceLocation.fromNamespaceAndPath(OilStickMod.MOD_ID, path),
			item
		);
	}

	public static void register() {
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> {
			entries.accept(WOODEN_BAT);
			entries.accept(STONE_BAT);
			entries.accept(GOLDEN_BAT);
			entries.accept(IRON_BAT);
			entries.accept(DIAMOND_BAT);
			entries.accept(NETHERITE_BAT);
		});
	}
}
