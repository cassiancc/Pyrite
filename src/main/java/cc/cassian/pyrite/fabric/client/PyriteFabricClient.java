package cc.cassian.pyrite.fabric.client;

//? if fabric {

import cc.cassian.asphodel.util.ItemLikeEntry;
import cc.cassian.pyrite.Pyrite;
import cc.cassian.pyrite.client.PyriteClient;
import cc.cassian.pyrite.client.renderer.PyriteBoatRenderer;
import cc.cassian.pyrite.client.screen.ArmadilloBoxScreen;
import cc.cassian.pyrite.registry.BlockCreator;
import cc.cassian.pyrite.registry.PyriteMenus;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.model.BoatModel;
import net.minecraft.client.model.ChestBoatModel;
import net.minecraft.client.model.geom.ModelLayerLocation;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.FlowerPotBlock;

import static cc.cassian.pyrite.entity.ModEntities.BOATS;
import static cc.cassian.pyrite.entity.ModEntities.CHEST_BOATS;
import static cc.cassian.pyrite.util.ModHelpers.*;
import static net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry.registerModelLayer;


public class PyriteFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        for (Block grassBlock : GRASS_BLOCKS) {
            ColorProviderRegistry.BLOCK.register(PyriteClient::registerColor, grassBlock);
            ColorProviderRegistry.ITEM.register(PyriteClient::registerColor, grassBlock);
        }

        BOATS.forEach((id, entityType) -> {
            var layer = new ModelLayerLocation(Pyrite.of("boat/" + id), "main");
            registerModelLayer(layer, BoatModel::createBodyModel);
            EntityRendererRegistry.register(entityType, (context) -> new PyriteBoatRenderer(context, false, layer));
        });
        CHEST_BOATS.forEach((id, entityType) -> {
            var layer = new ModelLayerLocation(Pyrite.of("chest_boat/" + id), "main");
            registerModelLayer(layer, ChestBoatModel::createBodyModel);
            EntityRendererRegistry.register(entityType, (context) -> new PyriteBoatRenderer(context, true, layer));
        });

        for (ItemLikeEntry<Block> block : BlockCreator.BLOCKS) {
            if (block.getPath().contains("stained_glass") || block.getPath().contains("stained_framed_glass") || block.get() instanceof FlowerBlock || block.get() instanceof FlowerPotBlock) {
                BlockRenderLayerMap.INSTANCE.putBlock(block.get(), RenderType.translucent());
            }
            else if (block.getPath().contains("ladder") || block.getPath().contains("bars")  || block.getPath().contains("door") || block.getPath().contains("torch") || block.getPath().contains("glass")) {
                BlockRenderLayerMap.INSTANCE.putBlock(block.get(), RenderType.cutout());
            }
        }

        MenuScreens.register(
                //? if >=26.4
                //(WritableRegistry<MenuScreens.ScreenConstructor<?,?>>) BuiltInClientRegistries.MENU_SCREEN,
                PyriteMenus.ARMADILLO_BOX, ArmadilloBoxScreen::new);

    }
}
//?}