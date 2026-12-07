package cc.cassian.pyrite.registry;

import cc.cassian.pyrite.Pyrite;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.stats.StatFormatter;
import net.minecraft.stats.Stats;

public class PyriteStats {
	public static final ResourceLocation OPEN_ARMADILLO_BOX = register("open_armadillo_box", StatFormatter.DEFAULT);

	private static ResourceLocation register(String name, StatFormatter formatter) {
		ResourceLocation id = Pyrite.of(name);
		Registry.register(BuiltInRegistries.CUSTOM_STAT, id, id);
		Stats.CUSTOM.get(id, formatter);
		return id;
	}

	public static void init() {

	}
}
