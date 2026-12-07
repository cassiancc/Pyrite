//? fabric {
package cc.cassian.pyrite.fabric.datagen.providers;

import cc.cassian.pyrite.Pyrite;
import cc.cassian.pyrite.core.PyriteBlockItemTags;
import cc.cassian.pyrite.entity.ModEntities;
import cc.cassian.pyrite.registry.BlockCreator;
import cc.cassian.pyrite.registry.PyriteBlocks;
import cc.cassian.pyrite.registry.PyriteItemGroups;
import cc.cassian.pyrite.util.ModHelpers;
import cc.cassian.pyrite.util.ModLists;
import cc.cassian.pyrite.util.sets.ResourceBlockSet;
import cc.cassian.pyrite.util.sets.WoodSet;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import org.apache.commons.lang3.text.WordUtils;

import java.nio.file.Path;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import static cc.cassian.pyrite.registry.BlockCreator.RESOURCE_BLOCK_SETS;

public class PyriteLangProvider extends FabricLanguageProvider {
    public PyriteLangProvider(FabricDataOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registries, TranslationBuilder lang) {
        try {
            Optional<Path> path = dataOutput.getModContainer().findPath("assets/pyrite/lang/en_us.base.json");
            if (path.isPresent()) {
                lang.add(path.get());
            } else {
                throw new RuntimeException("The existing language file could not be found in assets!");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        for (String dye : ModLists.DYES) {
            add(lang, dye + "_wool_slab");
            add(lang, dye + "_wool_stairs");
        }
        for (WoodSet woodSet : BlockCreator.WOOD_SETS) {
            add(lang, woodSet.boat());
            add(lang, woodSet.chestBoat());
        }
        ModEntities.BOATS.forEach((name, entityType)->{
            lang.add(entityType, name(name + "_boat"));
        });
        ModEntities.CHEST_BOATS.forEach((name, entityType)->{
            lang.add(entityType, name(name + "_chest_boat"));
        });
        for (ResourceBlockSet set : RESOURCE_BLOCK_SETS) {
            var id = ModHelpers.findVanillaBlockID(set.block());
            if (id.contains("copper")) {
                ResourceLocation waxedButton = set.button().id().withPrefix("waxed_");
                lang.add(waxedButton.toLanguageKey("block"), name(waxedButton.getPath()));
                ResourceLocation waxedPressurePlate = set.pressurePlate().id().withPrefix("waxed_");
                lang.add(waxedPressurePlate.toLanguageKey("block"), name(waxedPressurePlate.getPath()));
            }
        }
        for (var entry : PyriteItemGroups.TORCH_LEVER) {
            if (entry.getPath().contains("copper")) {
                add(lang, entry);
            }
        }

        for (Block wall : ModLists.VANILLA_WALLS) {
            ResourceLocation wallId = wall.asphodel$identifier();
            ResourceLocation id = Pyrite.of(wallId.getPath() + "_gate");
            Item wallGate = getItem(id);
            add(lang, wallGate);
        }
        for (var armadilloBox : PyriteBlocks.ARMADILLO_BOXES) {
            add(lang, armadilloBox);
        }
        lang.add(PyriteBlockItemTags.ARMADILLO_BOXES.item(), "Armadillo Boxes");
    }

    private Item getItem(ResourceLocation id) {
        return BuiltInRegistries.ITEM.getOrThrow(ResourceKey.create(Registries.ITEM, id));
    }

    private void add(TranslationBuilder lang, ItemLike entry) {
        lang.add(entry.asItem(), name(entry.asItem().asphodel$identifier().getPath()));
	}

    private void add(TranslationBuilder lang, String name) {
        lang.add(getBlock(Pyrite.of(name)), name(name));
    }

    private static String name(String path) {
        return WordUtils.capitalizeFully(path.replace("_", " "));
    }

    private Block getBlock(ResourceLocation id) {
        return BuiltInRegistries.BLOCK.getOrThrow(ResourceKey.create(Registries.BLOCK, id));
    }
}
//?}