package net.mcreator.cafecuties.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;

public class OnigiriItem extends Item {
	public OnigiriItem() {
		super(new Item.Properties().food((new FoodProperties.Builder()).nutrition(5).saturationModifier(0.3f).build()));
	}
}