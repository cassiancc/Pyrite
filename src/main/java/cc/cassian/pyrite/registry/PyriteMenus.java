package cc.cassian.pyrite.registry;

import cc.cassian.pyrite.Pyrite;
import cc.cassian.pyrite.inventory.ArmadilloBoxMenu;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

public class PyriteMenus {
	public static final MenuType<ArmadilloBoxMenu> ARMADILLO_BOX = register("armadillo_box", ArmadilloBoxMenu::new);

	private static <T extends AbstractContainerMenu> MenuType<T> register(final String name, final MenuType.MenuSupplier<T> constructor) {
		return Registry.register(BuiltInRegistries.MENU, Pyrite.of(name), new MenuType<>(constructor, FeatureFlags.VANILLA_SET));
	}

	public static void init() {

	}
}
