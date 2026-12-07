//? fabric {
package cc.cassian.pyrite.fabric.datagen.providers;

import cc.cassian.asphodel.fabric.datagen.MultiversionedItemTagsProvider;
import cc.cassian.asphodel.references.Identifiable;
import cc.cassian.pyrite.Pyrite;
import cc.cassian.pyrite.core.PyriteBlockItemTags;
import cc.cassian.pyrite.core.PyriteBlockTags;
import cc.cassian.pyrite.core.PyriteItemTags;
import cc.cassian.pyrite.registry.BlockCreator;
import cc.cassian.pyrite.util.sets.BrickSet;
import cc.cassian.pyrite.util.sets.ResourceBlockSet;

import com.blackgear.vanillabackport.core.data.tags.ModItemTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.*;
import cc.cassian.asphodel.tags.*;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import org.jspecify.annotations.Nullable;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@SuppressWarnings("all")
public class PyriteItemTagProvider extends MultiversionedItemTagsProvider {


	public PyriteItemTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture, @Nullable BlockTagProvider blockTagsProvider) {
		super(output, registryLookupFuture, blockTagsProvider);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		copy(
				PyriteBlockItemTags.AMETHYST,
				PyriteBlockItemTags.ARMADILLO_BOXES,
				PyriteBlockItemTags.AZALEA_LOGS,
				PyriteBlockItemTags.CHESTS,
				PyriteBlockItemTags.CONCRETE,
				PyriteBlockItemTags.CONCRETE_SLABS,
				PyriteBlockItemTags.CONCRETE_STAIRS,
				PyriteBlockItemTags.CRAFTING_TABLES,
				PyriteBlockItemTags.DIAMOND,
				PyriteBlockItemTags.EMERALD,
				PyriteBlockItemTags.EXPOSED_COPPER,
				PyriteBlockItemTags.FENCES,
				PyriteBlockItemTags.GOLD,
				PyriteBlockItemTags.IRON,
				PyriteBlockItemTags.LADDERS,
				PyriteBlockItemTags.LAPIS,
				PyriteBlockItemTags.MUSHROOM_STEM,
				PyriteBlockItemTags.NETHERITE,
				PyriteBlockItemTags.OXIDIZED_COPPER,
				PyriteBlockItemTags.PLANKS,
				PyriteBlockItemTags.STAINED_GLASS
		);
		copy(PyriteBlockItemTags.STAINED_FRAMED_GLASS);
		copy(PyriteBlockItemTags.TERRACOTTA);
		copy(PyriteBlockItemTags.WALL_GATES);
		//? if >26.1
		//copy(BlockItemTags.LOGS_THAT_BURN);
		//? if <26.1 {
		copy(BlockTags.LOGS_THAT_BURN, ItemTags.LOGS_THAT_BURN);
		//?}
		tagBuilder(ItemTags.LOGS).addOptionalTag(PyriteBlockItemTags.AZALEA_LOGS);

		tagBuilder(PyriteItemTags.BOATS).addAll(get("_boat").stream().filter(p->!p.asphodel$identifier().getPath().contains("chest")));
		tagBuilder(PyriteItemTags.CHEST_BOATS).addAll(get("chest_boat"));

		// conventional tags
		copy(ConventionalBlockTags.PLAYER_WORKSTATIONS_CRAFTING_TABLES);
		copy(ConventionalBlockTags.OBSIDIANS);
		copy(ConventionalBlockTags.BLACK_DYED);
		copy(ConventionalBlockTags.BLUE_DYED);
		copy(ConventionalBlockTags.BROWN_DYED);
		copy(ConventionalBlockTags.CYAN_DYED);
		copy(ConventionalBlockTags.GRAY_DYED);
		copy(ConventionalBlockTags.GREEN_DYED);
		copy(ConventionalBlockTags.LIGHT_BLUE_DYED);
		copy(ConventionalBlockTags.LIGHT_GRAY_DYED);
		copy(ConventionalBlockTags.LIME_DYED);
		copy(ConventionalBlockTags.MAGENTA_DYED);
		copy(ConventionalBlockTags.ORANGE_DYED);
		copy(ConventionalBlockTags.PURPLE_DYED);
		copy(ConventionalBlockTags.PINK_DYED);
		copy(ConventionalBlockTags.RED_DYED);
		copy(ConventionalBlockTags.WHITE_DYED);
		copy(ConventionalBlockTags.YELLOW_DYED);

		// minecraft
//		copy(BlockTags.BARS);
		copy(BlockTags.DIRT);
		copy(BlockTags.DOORS);
		copy(BlockTags.FENCE_GATES);
		copy(BlockTags.CEILING_HANGING_SIGNS, ItemTags.HANGING_SIGNS);
		tagBuilder(ItemTags.PIGLIN_LOVED).addAll(get("gold"));
		copy(BlockTags.PLANKS);
		copy(BlockTags.SIGNS);
		copy(BlockTags.STAIRS);
		copy(BlockTags.SLABS);
		copy(BlockTags.WALLS);
		copy(BlockTags.WOODEN_BUTTONS);
		copy(BlockTags.WOODEN_DOORS);
		copy(BlockTags.WOODEN_FENCES);
		copy(BlockTags.WOODEN_PRESSURE_PLATES);
		copy(BlockTags.WOODEN_SLABS);
		copy(BlockTags.WOODEN_STAIRS);
		copy(BlockTags.WOODEN_TRAPDOORS);
		copy(ModItemTags.WOODEN_SHELVES);
		copy(BlockTags.WOOL);
		copy(BlockTags.DAMPENS_VIBRATIONS);

		// fd
		copy(ResourceLocation.fromNamespaceAndPath("farmersdelight", "cabinets/wooden"));
		copy(ResourceLocation.fromNamespaceAndPath("farmersdelight", "cabinets"));

		// dyes
		tagBuilder(PyriteItemTags.DRAGON_DYES).addAll(get("dragon_dye"));
		tagBuilder(PyriteItemTags.POISONOUS_DYES).addAll(get("poisonous_dye"));
		tagBuilder(PyriteItemTags.ROSE_DYES).addAll(get("rose_dye"));
		tagBuilder(PyriteItemTags.HONEY_DYES).addAll(get("honey_dye"));
		tagBuilder(PyriteItemTags.GLOW_DYES).addAll(get("glow_dye"));
		tagBuilder(PyriteItemTags.STAR_DYES).addAll(get("star_dye"));
		tagBuilder(PyriteItemTags.NOSTALGIA_DYES).addAll(get("nostalgia_dye"));
		tagBuilder(ConventionalItemTags.DYES).addOptionalTag(PyriteItemTags.DRAGON_DYES).addOptionalTag(PyriteItemTags.POISONOUS_DYES).addOptionalTag(PyriteItemTags.ROSE_DYES).addOptionalTag(PyriteItemTags.HONEY_DYES).addOptionalTag(PyriteItemTags.GLOW_DYES).addOptionalTag(PyriteItemTags.STAR_DYES).addOptionalTag(PyriteItemTags.NOSTALGIA_DYES);

		//? if >26.1 {
		/*for (ResourceBlockSet resourceBlockSet : BlockCreator.RESOURCE_BLOCK_SETS) {
			var slowFlat = Arrays.stream(new Identifiable[]{resourceBlockSet.smoothBlocks().block().itemKey(), resourceBlockSet.pillar().itemKey(), resourceBlockSet.cutBlocks().block().itemKey(), resourceBlockSet.bricks().itemKey(), resourceBlockSet.chiseled().itemKey()}).filter(c->c.asphodel$identifier().getNamespace().equals(Pyrite.MOD_ID));
			tagBuilder(ItemTags.SULFUR_CUBE_ARCHETYPE_SLOW_FLAT).add(slowFlat);
		}
		for (BrickSet brickSet : BlockCreator.BRICK_SETS) {
			tagBuilder(ItemTags.SULFUR_CUBE_ARCHETYPE_SLOW_BOUNCY).add(brickSet.base().itemKey());
		}
		tagBuilder(ItemTags.SULFUR_CUBE_ARCHETYPE_SLOW_BOUNCY).addAll(get("nether_bricks")).addAll(get("terracotta_bricks"));
		*///?}
	}

    private void copy(TagKey<?> blockTag) {
        copy(TagKey.create(Registries.BLOCK, blockTag.location()), TagKey.create(Registries.ITEM, blockTag.location()));
    }

	private void copy(ResourceLocation id) {
		copy(TagKey.create(Registries.BLOCK, id), TagKey.create(Registries.ITEM, id));
	}

	private List<ResourceKey<Item>> get(String id) {
		return BlockCreator.ITEMS.entrySet().stream().filter(stringItemLikeEntry -> stringItemLikeEntry.getKey().contains(id)).map(PyriteItemTagProvider::of).sorted(Comparator.comparing(ResourceKey::asphodel$identifier)).toList();
	}

	private List<ResourceKey<Item>> get(Class<? extends Item> block) {
		return BlockCreator.ITEMS.entrySet().stream().filter(ItemLikeEntry -> ItemLikeEntry.getValue().getClass().equals(block)).map(PyriteItemTagProvider::of).sorted(Comparator.comparing(ResourceKey::asphodel$identifier)).toList();
	}

	private static ResourceKey<Item> of(Map.Entry<String, Item> e) {
		return ResourceKey.create(Registries.ITEM, Pyrite.of(e.getKey()));
	}

	private static ResourceKey<Item> of(String e) {
		return ResourceKey.create(Registries.ITEM, Pyrite.of(e));
	}
}
//?}