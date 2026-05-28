/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.cafecuties.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.cafecuties.CafecutiesMod;

public class CafecutiesModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CafecutiesMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CAFE_CUTIES_TAB = REGISTRY.register("cafe_cuties_tab",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.cafecuties.cafe_cuties_tab")).icon(() -> new ItemStack(CafecutiesModBlocks.MROEW_BLOCK.get())).displayItems((parameters, tabData) -> {
				tabData.accept(CafecutiesModBlocks.MROEW_BLOCK.get().asItem());
				tabData.accept(CafecutiesModItems.NIGIRI.get());
				tabData.accept(CafecutiesModItems.COOKED_RICE.get());
				tabData.accept(CafecutiesModBlocks.RICE.get().asItem());
				tabData.accept(CafecutiesModItems.NYAGIRI_SPAWN_EGG.get());
				tabData.accept(CafecutiesModItems.ONIGIRI.get());
			}).build());
}