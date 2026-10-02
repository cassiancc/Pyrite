package cc.cassian.pyrite.registry;

import cc.cassian.pyrite.Pyrite;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.stats.StatFormatter;
import net.minecraft.stats.Stats;

public class PyriteStats {
	public static final Identifier OPEN_ARMADILLO_BOX = register("open_armadillo_box", StatFormatter.DEFAULT);

	private static Identifier register(String name, StatFormatter formatter) {
		Identifier id = Pyrite.of(name);
		Registry.register(BuiltInRegistries.CUSTOM_STAT, id, id);
		Stats.CUSTOM.get(id, formatter);
		return id;
	}

	public static void init() {

	}
}
