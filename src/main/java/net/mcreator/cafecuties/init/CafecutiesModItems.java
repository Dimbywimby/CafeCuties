/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.cafecuties.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.BlockItem;

import net.mcreator.cafecuties.item.OnigiriItem;
import net.mcreator.cafecuties.item.NigiriItem;
import net.mcreator.cafecuties.item.CookedRiceItem;
import net.mcreator.cafecuties.CafecutiesMod;

public class CafecutiesModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(CafecutiesMod.MODID);
	public static final DeferredItem<Item> NYAGIRI_SPAWN_EGG;
	public static final DeferredItem<Item> MROEW_BLOCK;
	public static final DeferredItem<Item> RICE;
	public static final DeferredItem<Item> COOKED_RICE;
	public static final DeferredItem<Item> NIGIRI;
	public static final DeferredItem<Item> ONIGIRI;
	static {
		NYAGIRI_SPAWN_EGG = REGISTRY.register("nyagiri_spawn_egg", () -> new DeferredSpawnEggItem(CafecutiesModEntities.NYAGIRI, -39373, -13210, new Item.Properties()));
		MROEW_BLOCK = block(CafecutiesModBlocks.MROEW_BLOCK, new Item.Properties().stacksTo(1).fireResistant());
		RICE = doubleBlock(CafecutiesModBlocks.RICE);
		COOKED_RICE = REGISTRY.register("cooked_rice", CookedRiceItem::new);
		NIGIRI = REGISTRY.register("nigiri", NigiriItem::new);
		ONIGIRI = REGISTRY.register("onigiri", OnigiriItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}

	private static DeferredItem<Item> doubleBlock(DeferredHolder<Block, Block> block) {
		return doubleBlock(block, new Item.Properties());
	}

	private static DeferredItem<Item> doubleBlock(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new DoubleHighBlockItem(block.get(), properties));
	}
}