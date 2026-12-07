package cc.cassian.pyrite.fabric;

//? fabric {

import cc.cassian.asphodel.Platform;
import cc.cassian.pyrite.Pyrite;
import cc.cassian.pyrite.compat.*;
import cc.cassian.pyrite.condition.PyriteResourceConditions;
import cc.cassian.pyrite.registry.BlockCreator;
import cc.cassian.pyrite.util.ModHelpers;
import cc.cassian.pyrite.util.ModLists;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.CommonLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.Items;

import net.minecraft.world.level.block.Block;
//? if >26.2 {
/*import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.floats.ResolvableFloat;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;
*///?}

import java.util.HashMap;
import java.util.Map;

import static cc.cassian.pyrite.Pyrite.MOD_ID;
import static net.fabricmc.fabric.api.resource.ResourcePackActivationType.DEFAULT_ENABLED;

public class PyriteFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        PyriteResourceConditions.register();
        Pyrite.init();
        BlockCreator.register();
        registerFuelBlocks();

        ServerLifecycleEvents.SERVER_STARTING.register(minecraftServer -> ModHelpers.SUPPORTED_BLOCKS.forEach((be, block) -> {
            if (be != null && be.get() != null)
			    be.get().addSupportedBlock(block);
		}));

        UseBlockCallback.EVENT.register((ModHelpers::updateTorchColour));

        ModLists.DATAPACKS.forEach((key, value) -> {
            if (value) {
                ResourceManagerHelper.registerBuiltinResourcePack(
                        Pyrite.of(key),
                        FabricLoader.getInstance().getModContainer(MOD_ID).orElseThrow(),
                        DEFAULT_ENABLED);
            }
        });

        DefaultItemComponentEvents.MODIFY.register(m->{
            m.modify(Items.CRAFTING_TABLE, ((builder) -> {
                if (Pyrite.CONFIG.crafting_tables)
                    builder.set(DataComponents.ITEM_NAME, Component.translatable("block.pyrite.oak_crafting_table"));
            }));
        });
    }

    public static final HashMap<Block, Integer> FUEL_BLOCKS = new HashMap<>();

    public static void registerFuelBlocks() {
        for (Map.Entry<Block, Integer> fuelBlock : FUEL_BLOCKS.entrySet()) {
            //? if >26.2 {
            /*DefaultItemComponentEvents.MODIFY.register((builder) -> {
                builder.modify(fuelBlock.getKey().asItem(), (DefaultItemComponentEvents.ModifyConsumer) (builder1, provider, item) -> {
					builder1.set(DataComponents.COOKING_FUEL, new CookingFuel(new ResolvableInt.Constant(fuelBlock.getValue()), ResolvableFloat.fromKey(ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
				});
            });
            *///?} else {
            FuelRegistry.INSTANCE.add(fuelBlock.getKey(), fuelBlock.getValue());
            //?}
        }
    }
}

//?}