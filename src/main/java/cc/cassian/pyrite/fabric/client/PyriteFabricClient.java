package cc.cassian.pyrite.fabric.client;

//? if fabric {

import cc.cassian.pyrite.Pyrite;
import cc.cassian.pyrite.client.PyriteClient;
import cc.cassian.pyrite.client.screen.ArmadilloBoxScreen;
import cc.cassian.pyrite.inventory.ArmadilloBoxMenu;
import cc.cassian.pyrite.registry.PyriteMenus;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
//? if >=26.4 {
/*import net.minecraft.core.WritableRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
*///?}
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.Block;
import static cc.cassian.pyrite.entity.ModEntities.BOATS;
import static cc.cassian.pyrite.entity.ModEntities.CHEST_BOATS;
import static cc.cassian.pyrite.util.ModHelpers.*;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import static net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry.registerModelLayer;


public class PyriteFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        for (Block grassBlock : GRASS_BLOCKS) {
            BlockColorRegistry.register(PyriteClient.registerColor(), grassBlock);
        }

        BOATS.forEach((id, entityType) -> {
            var layer = new ModelLayerLocation(Pyrite.of("boat/" + id), "main");
            registerModelLayer(layer, BoatModel::createBoatModel);
            EntityRenderers.register(
                    //? if >=26.4
                    //BuiltInClientRegistries.ENTITY_RENDERER,
                    entityType, (context) -> new BoatRenderer(context, layer));
        });
        CHEST_BOATS.forEach((id, entityType) -> {
            var layer = new ModelLayerLocation(Pyrite.of("chest_boat/" + id), "main");
            registerModelLayer(layer, BoatModel::createChestBoatModel);
            EntityRenderers.register(
                    //? if >=26.4
                    //BuiltInClientRegistries.ENTITY_RENDERER,
                    entityType, (context) -> new BoatRenderer(context, layer));
        });

        MenuScreens.register(
                //? if >=26.4
                //(WritableRegistry<MenuScreens.ScreenConstructor<?,?>>) BuiltInClientRegistries.MENU_SCREEN,
                PyriteMenus.ARMADILLO_BOX, ArmadilloBoxScreen::new);

    }
}
//?}