package net.mcreator.cafecuties.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.cafecuties.entity.NyagiriEntity;

public class NyagiriRandomiserProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (Math.random() < 0.33) {
			if (entity instanceof NyagiriEntity customEntity)
				customEntity.setTexture("sushicat_2");
		} else if (Math.random() < 0.33) {
			if (entity instanceof NyagiriEntity customEntity)
				customEntity.setTexture("sushicat_3");
		} else if (Math.random() < 0.33) {
			if (entity instanceof NyagiriEntity customEntity)
				customEntity.setTexture("sushicat_1");
		} else if (Math.random() < 0.1) {
			if (entity instanceof NyagiriEntity customEntity)
				customEntity.setTexture("sushicat_jam");
		}
	}
}