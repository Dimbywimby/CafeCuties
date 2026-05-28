package net.mcreator.cafecuties.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;

public class NigiriItem extends Item {
	public NigiriItem() {
		super(new Item.Properties().food((new FoodProperties.Builder()).nutrition(4).saturationModifier(0.3f).build()));
	}
}