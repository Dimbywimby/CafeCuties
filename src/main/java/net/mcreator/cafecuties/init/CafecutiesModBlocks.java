/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.cafecuties.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.Block;

import net.mcreator.cafecuties.block.RiceBlock;
import net.mcreator.cafecuties.block.MroewBlockBlock;
import net.mcreator.cafecuties.CafecutiesMod;

public class CafecutiesModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(CafecutiesMod.MODID);
	public static final DeferredBlock<Block> MROEW_BLOCK;
	public static final DeferredBlock<Block> RICE;
	static {
		MROEW_BLOCK = REGISTRY.register("mroew_block", MroewBlockBlock::new);
		RICE = REGISTRY.register("rice", RiceBlock::new);
	}
	// Start of user code block custom blocks
	// End of user code block custom blocks
}