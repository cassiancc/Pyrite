//? fabric {
package cc.cassian.pyrite.fabric.datagen.providers;

import cc.cassian.mru.fabric.datagen.MultiversionedBlockTagsProvider;
import cc.cassian.mru.util.CommonUtils;
import cc.cassian.mru.util.Identifiable;
import cc.cassian.pyrite.Pyrite;
import cc.cassian.pyrite.blocks.*;
import cc.cassian.pyrite.core.PyriteBlockItemTags;
import cc.cassian.pyrite.core.PyriteBlockTags;
import cc.cassian.mru.util.ItemLikeEntry;

import cc.cassian.pyrite.registry.BlockCreator;
import cc.cassian.pyrite.registry.PyriteBlocks;
import cc.cassian.pyrite.registry.PyriteItemGroups;
import cc.cassian.pyrite.util.sets.ColoredSet;
import cc.cassian.pyrite.util.sets.ResourceBlockSet;
import cc.cassian.pyrite.util.sets.WoodSet;
import net.fabricmc.fabric.api.block.v1.BlockFunctionalityTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
//~ if >26.1 'cc.cassian.mru.util' -> 'net.minecraft.tags' {
import cc.cassian.mru.util.BlockItemTagId;
//~}
//? if >26.1 {
/*import net.minecraft.tags.BlockItemTags;
*///?}
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

import static net.minecraft.resources.Identifier.*;

@SuppressWarnings("all")
public class PyriteBlockTagProvider extends MultiversionedBlockTagsProvider {
	public PyriteBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, registryLookupFuture);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		// pyrite tags
		optionalBuilder(PyriteBlockItemTags.AMETHYST, "amethyst");
		builder(PyriteBlockItemTags.CARPET, ModCarpet.class);
		optionalBuilder(PyriteBlockItemTags.CHESTS, "_chest");
		optionalBuilder(PyriteBlockItemTags.COPPER, get("copper").stream().filter(t->{
			String string = t.identifier().toString();
			if (string.contains("oxidized") || string.contains("weathered") || string.contains("exposed") || string.contains("lever")) {
				return false;
			}
			return true;
		}).toList());
		builder(PyriteBlockItemTags.CONCRETE_SLABS, "concrete_slab");
		builder(PyriteBlockItemTags.CONCRETE_STAIRS, "concrete_stairs");
		builder(PyriteBlockItemTags.CRAFTING_TABLES, ModCraftingTable.class);
		builder(PyriteBlockItemTags.FENCES, FenceBlock.class);
		optionalBuilder(PyriteBlockItemTags.DIAMOND, "diamond");
		optionalBuilder(PyriteBlockItemTags.EMERALD, "emerald");
		optionalBuilder(PyriteBlockItemTags.EXPOSED_COPPER, "exposed_copper");
		optionalBuilder(PyriteBlockItemTags.GOLD, "gold");
		optionalBuilder(PyriteBlockItemTags.IRON, "iron");
		builder(PyriteBlockItemTags.LADDERS, "ladder");
		optionalBuilder(PyriteBlockItemTags.LAMPS, "_lamp");
		optionalBuilder(PyriteBlockItemTags.LAPIS, "lapis");
		builder(PyriteBlockItemTags.MUSHROOM_STEM, "mushroom_stem");
		optionalBuilder(PyriteBlockItemTags.OBSIDIAN, "obsidian");
		optionalBuilder(PyriteBlockItemTags.PLANKS, "planks");
		optionalBuilder(PyriteBlockItemTags.QUARTZ, "quartz");
		optionalBuilder(PyriteBlockItemTags.NETHERITE, "netherite");
		optionalBuilder(PyriteBlockItemTags.OXIDIZED_COPPER, "oxidized_copper");
		optionalBuilder(PyriteBlockItemTags.REDSTONE, "redstone");
		builder(PyriteBlockItemTags.STAINED_GLASS, "stained_glass");
		builder(PyriteBlockItemTags.STAINED_FRAMED_GLASS.block()).addAll(get("_framed_glass").stream().filter(p->!p.identifier().getPath().contains("pane")));
		builder(PyriteBlockItemTags.TERRACOTTA.block()).addAll(get("terracotta").stream().filter(p->!p.identifier().getPath().contains("bricks")));
		builder(PyriteBlockItemTags.TERRACOTTA_BRICKS, "terracotta_bricks");
		builder(PyriteBlockItemTags.WALL_GATES, "wall_gate")
				.addOptional(of("holystone_wall_gate"))
				.addOptional(of("mossy_holystone_wall_gate"))
				.addOptional(of("holystone_brick_wall_gate"))
				.addOptional(of("icestone_wall_gate"))
				.addOptional(of("aerogel_wall_gate"))
				.addOptional(of("carved_wall_gate"))
				.addOptional(of("angelic_wall_gate"))
				.addOptional(of("hellfire_wall_gate"));
		optionalBuilder(PyriteBlockItemTags.WEATHERED_COPPER, "weathered_copper");

		// fabric tags
		builder(BlockFunctionalityTags.CAN_CLIMB_TRAPDOOR_ABOVE).addTag(PyriteBlockItemTags.LADDERS.block());

		// conventional tag
		builder(ConventionalBlockTags.WOODEN_CHESTS).addTag(PyriteBlockItemTags.CHESTS.block());
		optionalBuilder(ConventionalBlockTags.CONCRETES, "concrete");
		optionalBuilder(ConventionalBlockTags.OBSIDIANS, "obsidian");
		builder(ConventionalBlockTags.PLAYER_WORKSTATIONS_CRAFTING_TABLES).addTag(PyriteBlockItemTags.CRAFTING_TABLES.block());
		tagBuilder(ConventionalBlockTags.GLASS_BLOCKS_COLORLESS).add(PyriteBlocks.FRAMED_GLASS);
		tagBuilder(ConventionalBlockTags.GLASS_PANES_COLORLESS).add(PyriteBlocks.FRAMED_GLASS_PANE);
		builder(ConventionalBlockTags.GLASS_BLOCKS).addTag(PyriteBlockItemTags.STAINED_GLASS.block());
		builder(ConventionalBlockTags.GLASS_BLOCKS_TINTED).addTag(PyriteBlockItemTags.STAINED_GLASS.block()).addTag(PyriteBlockItemTags.STAINED_FRAMED_GLASS.block());
		optionalBuilder(ConventionalBlockTags.BLACK_DYED, "black_");
		optionalBuilder(ConventionalBlockTags.BLUE_DYED, get("blue_").stream().filter(c-> {
			String path = c.identifier().getPath();
			if (path.contains("nether")) return false;
			return true;
		}).toList());
		optionalBuilder(ConventionalBlockTags.BROWN_DYED, get("brown_").stream().filter(c-> {
			String path = c.identifier().getPath();
			if (path.contains("mushroom")) return false;
			return true;
		}).toList());
		optionalBuilder(ConventionalBlockTags.CYAN_DYED, "cyan_");
		optionalBuilder(ConventionalBlockTags.GRAY_DYED, "gray_");
		optionalBuilder(ConventionalBlockTags.GREEN_DYED, "green_");
		optionalBuilder(ConventionalBlockTags.LIGHT_BLUE_DYED, "light_blue_");
		optionalBuilder(ConventionalBlockTags.LIGHT_GRAY_DYED, "light_gray_");
		optionalBuilder(ConventionalBlockTags.LIME_DYED, "lime_");
		optionalBuilder(ConventionalBlockTags.MAGENTA_DYED, "magenta_");
		optionalBuilder(ConventionalBlockTags.ORANGE_DYED, "orange_");
		optionalBuilder(ConventionalBlockTags.PURPLE_DYED, "purple_");
		optionalBuilder(ConventionalBlockTags.PINK_DYED, "pink_");
		optionalBuilder(ConventionalBlockTags.RED_DYED, get("red_").stream().filter(c-> {
			String path = c.identifier().getPath();
			if (path.contains("sandstone")) return false;
			else if (path.contains("mushroom")) return false;
			else if (path.contains("copper")) return false;
			return true;
		}).toList());
		optionalBuilder(ConventionalBlockTags.WHITE_DYED, "white_");
		optionalBuilder(ConventionalBlockTags.YELLOW_DYED, "yellow_");

		// minecraft tags
		builder(BlockTags.BEACON_BASE_BLOCKS).addAll(BlockCreator.BLOCKS.stream().filter(ItemLikeEntry -> {
			var b = ItemLikeEntry.get().getClass().equals(ModBlock.class) || ItemLikeEntry.get().getClass().equals(ModPillar.class);
			if (!b) return false;
			var key = ItemLikeEntry.getPath();
			if (key.contains("diamond") || key.contains("emerald") || key.contains("iron") || key.contains("gold") || key.contains("netherite")) {
				return true;
			}
			return false;
		}).map(ItemLikeEntry::blockKey).sorted(Comparator.comparing(ResourceKey::identifier)));
		builder(BlockTags.CEILING_HANGING_SIGNS).addAll(get(PyriteItemGroups.SIGNS).stream().filter(key->contains(key, "hanging_sign")));
		builder(BlockTags.CLIMBABLE).addTag(PyriteBlockItemTags.LADDERS.block());
		builder(BlockTags.COMBINATION_STEP_SOUND_BLOCKS).addTag(PyriteBlockItemTags.CARPET.block());
		builder(BlockTags.DIRT).addAll(get("turf"));
		builder(BlockTags.DRAGON_IMMUNE).addTag(PyriteBlockItemTags.OBSIDIAN.block());
		tagBuilder(BlockTags.GUARDED_BY_PIGLINS).addTag(PyriteBlockItemTags.CHESTS).add(PyriteBlocks.ARMADILLO_BOX);
		tagBuilder(BlockTags.FLOWER_POTS).add(PyriteItemGroups.POTTED_FLOWERS.values().stream().map(s->s.get()));
		builder(BlockTags.INFINIBURN_END).addAll(get("netherrack"));
		builder(BlockTags.INFINIBURN_OVERWORLD).addAll(get("netherrack"));
		builder(BlockTags.INFINIBURN_NETHER).addAll(get("netherrack"));
		//~ if >26.1 'BlockTags.CONCRETE_POWDER' -> 'BlockItemTags.CONCRETE_POWDERS' {
		optionalBuilder(BlockTags.CONCRETE_POWDER, "concrete_powder");
		//~}
		//~ if >26.1 'BlockTags' -> 'BlockItemTags' {
		optionalBuilder(BlockTags.LOGS_THAT_BURN, "log");
		optionalBuilder(BlockTags.LOGS_THAT_BURN, "stem");
		tagBuilder(BlockTags.LOGS_THAT_BURN).addOptionalTag(PyriteBlockTags.AZALEA_LOGS);
		//~}
		builder(BlockTags.NEEDS_DIAMOND_TOOL).addTag(PyriteBlockItemTags.OBSIDIAN.block()).addTag(PyriteBlockItemTags.NETHERITE.block());
		builder(BlockTags.NEEDS_IRON_TOOL).addTag(PyriteBlockItemTags.GOLD.block()).addTag(PyriteBlockItemTags.DIAMOND.block()).addTag(PyriteBlockItemTags.EMERALD.block());
		builder(BlockTags.NEEDS_STONE_TOOL).addTag(PyriteBlockItemTags.IRON.block()).addTag(PyriteBlockItemTags.LAPIS.block()).addTag(PyriteBlockItemTags.COPPER.block()).addTag(PyriteBlockItemTags.EXPOSED_COPPER.block()).addTag(PyriteBlockItemTags.OXIDIZED_COPPER.block()).addTag(PyriteBlockItemTags.WEATHERED_COPPER.block());
		builder(BlockTags.PLANKS).addTag(PyriteBlockItemTags.PLANKS.block());
		optionalBuilder(BlockTags.SUPPORTS_BAMBOO, "gravel");
		builder(BlockTags.WALL_HANGING_SIGNS).addAll(get(PyriteItemGroups.SIGNS).stream().filter(key->contains(key, "hanging_sign")).map(blockResourceKey -> of(blockResourceKey.identifier().withPath(path->path.replace("hanging_sign","hanging_wall_sign")))));
		optionalBuilder(BlockTags.WOOL, "wool");
		builder(BlockTags.STANDING_SIGNS).addAll(get(PyriteItemGroups.SIGNS).stream().filter(key->!contains(key, "hanging_sign")));
		builder(BlockTags.WALLS).addAll(get(ModWall.class));
		optionalBuilder(BlockTags.BARS, "bars");
		builder(PyriteBlockItemTags.TORCH_LEVERS.block()).addAll(get(TorchLever.class));
		tagBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
				.add(stream("concrete"))
				.add(PyriteBlocks.ARMADILLO_BOX, PyriteBlocks.FRAMED_GLASS, PyriteBlocks.FRAMED_GLASS_PANE)
				.addOptionalTag(PyriteBlockItemTags.BRICKS)
				.addOptionalTag(PyriteBlockItemTags.BRICK_SLABS)
				.addOptionalTag(PyriteBlockItemTags.BRICK_STAIRS)
				.addOptionalTag(PyriteBlockItemTags.BRICK_WALLS)
				.addTag(PyriteBlockItemTags.WALL_GATES)
				.addTag(PyriteBlockItemTags.OBSIDIAN)
				.addTag(PyriteBlockItemTags.AMETHYST)
				.addTag(PyriteBlockItemTags.QUARTZ)
				.addTag(PyriteBlockItemTags.NETHERITE)
				.addTag(PyriteBlockItemTags.DIAMOND)
				.addTag(PyriteBlockItemTags.LAPIS)
				.addTag(PyriteBlockItemTags.EMERALD)
				.addTag(PyriteBlockItemTags.GOLD)
				.addTag(PyriteBlockItemTags.IRON)
				.addTag(PyriteBlockItemTags.COPPER)
				.addTag(PyriteBlockItemTags.WEATHERED_COPPER)
				.addTag(PyriteBlockItemTags.OXIDIZED_COPPER)
				.addTag(PyriteBlockItemTags.EXPOSED_COPPER)
				.addTag(PyriteBlockItemTags.REDSTONE)
				.addOptionalTag(PyriteBlockItemTags.METAL_TRAPDOORS)
				.addOptionalTag(PyriteBlockItemTags.METAL_BUTTONS)
				.add(PyriteBlocks.SMOOTH_STONE_STAIRS)
				.addOptionalTag(PyriteBlockItemTags.METAL_BARS)
				.addOptionalTag(PyriteBlockItemTags.TERRACOTTA)
				.addOptionalTag(PyriteBlockItemTags.TERRACOTTA_BRICKS)
				.addOptionalTag(PyriteBlockItemTags.CONCRETE_SLABS)
				.addOptionalTag(PyriteBlockItemTags.CONCRETE_STAIRS)
				.addOptionalTag(PyriteBlockItemTags.STAINED_FRAMED_GLASS)
				.add(parse("pyrite:blue_nether_bricks"))
				.add(parse("pyrite:charred_nether_bricks"))
				.add(parse("pyrite:nostalgia_netherrack"))
				.add(parse("pyrite:nostalgia_cobblestone"))
				.add(parse("pyrite:nostalgia_mossy_cobblestone"));

		tagBuilder(BlockTags.OVERWORLD_NATURAL_LOGS).add(PyriteBlocks.AZALEA.log());
		tagBuilder(ConventionalBlockTags.STRIPPED_LOGS).add(PyriteBlocks.AZALEA.strippedLog());
		tagBuilder(ConventionalBlockTags.NATURAL_WOODS).add(PyriteBlocks.AZALEA.wood());
		tagBuilder(ConventionalBlockTags.STRIPPED_WOODS).add(PyriteBlocks.AZALEA.strippedWood());
		tagBuilder(PyriteBlockTags.AZALEA_LOGS).add(PyriteBlocks.AZALEA.logs());

		for (WoodSet woodSet : BlockCreator.WOOD_SETS) {
			tagBuilder(BlockTags.FENCE_GATES).add(woodSet.fenceGate());
			tagBuilder(BlockTags.SIGNS).add(woodSet.sign());
			add(PyriteBlockItemTags.PLANKS, woodSet.planks());
			tagBuilder(BlockTags.WOODEN_BUTTONS).add(woodSet.button());
			tagBuilder(BlockTags.WOODEN_DOORS).add(woodSet.door());
			tagBuilder(BlockTags.WOODEN_FENCES).add(woodSet.fence());
			tagBuilder(BlockTags.WOODEN_PRESSURE_PLATES).add(woodSet.pressurePlate());
			tagBuilder(BlockTags.WOODEN_SLABS).add(woodSet.slab());
			tagBuilder(BlockTags.WOODEN_STAIRS).add(woodSet.stairs());
			tagBuilder(BlockTags.WOODEN_SHELVES).add(woodSet.shelf());
			tagBuilder(BlockTags.WOODEN_TRAPDOORS).add(woodSet.trapdoor());
		}

		for (ResourceBlockSet resourceBlockSet : BlockCreator.RESOURCE_BLOCK_SETS) {
			add(BlockTags.BUTTONS, resourceBlockSet.button());
			add(BlockTags.WOODEN_DOORS, resourceBlockSet.door());
			add(BlockTags.WALLS, resourceBlockSet.smoothBlocks().wall(), resourceBlockSet.cutBlocks().wall());
			add(BlockTags.PRESSURE_PLATES, resourceBlockSet.pressurePlate());
			add(BlockTags.SLABS, resourceBlockSet.cutBlocks().slab(), resourceBlockSet.smoothBlocks().slab());
			add(BlockTags.STAIRS, resourceBlockSet.cutBlocks().stairs(), resourceBlockSet.smoothBlocks().stairs());
			add(BlockTags.TRAPDOORS, resourceBlockSet.trapdoor());
			add(BlockTags.DOORS, resourceBlockSet.door());
			add(PyriteBlockItemTags.WALL_GATES, resourceBlockSet.cutBlocks().wallGate(), resourceBlockSet.smoothBlocks().wallGate());
		}

		builder(BlockTags.SLABS).addAll(get(ModSlab.class));
		builder(BlockTags.SLABS).addAll(get(WeatheringCopperSlabBlock.class));

		builder(BlockTags.STAIRS).addAll(get(ModStairs.class));
		builder(BlockTags.STAIRS).addAll(get(WeatheringCopperStairBlock.class));

		for (ColoredSet woolSet : BlockCreator.WOOL_SETS) {
			tagBuilder(BlockTags.DAMPENS_VIBRATIONS).add(woolSet.slab()).add(woolSet.stairs());
			tagBuilder(PyriteBlockTags.SHEARS_MAJOR_BREAKING_SPEED).add(woolSet.slab()).add(woolSet.stairs());
		}

		// fd tags
		optionalBuilder(TagKey.create(Registries.BLOCK, CommonUtils.id("farmersdelight", "cabinets/wooden")), "cabinet");
		optionalBuilder(TagKey.create(Registries.BLOCK, CommonUtils.id("farmersdelight", "cabinets")), "cabinet");

		// quad tags
		builder(TagKey.create(Registries.BLOCK, CommonUtils.id("quad", "cats_on_blocks/sit"))).addTag(PyriteBlockItemTags.CHESTS.block());
	}

	private void add(TagKey<Block> woodenDoors, ItemLikeEntry<Block>... blocks) {
		for (ItemLikeEntry<Block> block : blocks) {
			if (block != null && !block.isVanilla()) {
				tagBuilder(woodenDoors).add(block);
			}
		}
	}

	private void add(BlockItemTagId woodenDoors, ItemLikeEntry<Block>... blocks) {
		add(woodenDoors.block(), blocks);
	}

	private boolean contains(ResourceKey<Block> key, String hangingSign) {
        return key.identifier().toString().contains(hangingSign);
    }

	private List<ResourceKey<Block>> get(ArrayList<ItemLikeEntry<Item>> signs) {
        List<ResourceKey<Block>> blocks = new ArrayList<>();
		signs.forEach(sign -> {
			if (sign.get() instanceof BlockItem blockItem) {
				blocks.add(BuiltInRegistries.BLOCK.getResourceKey(blockItem.getBlock()).get());
			}
		});
		return blocks;
    }

	//~ if >26.1 'TagAppender<ResourceKey<Block>, Block>' -> 'TagAppender<Block>' {

	private TagAppender<ResourceKey<Block>, Block> optionalBuilder(TagKey<Block> tag, String id) {
		TagAppender<ResourceKey<Block>, Block> builder = builder(tag);
		get(id).forEach(builder::addOptional);
		return builder;
	}

	private TagAppender<ResourceKey<Block>, Block> builder(BlockItemTagId fences, Class<? extends Block> aClass) {
		return builder(fences.block()).addAll(get(aClass));
	}

	private TagAppender<ResourceKey<Block>, Block> builder(BlockItemTagId fences, String id) {
		return builder(fences.block()).addAll(get(id));
	}

	private TagAppender<ResourceKey<Block>, Block> optionalBuilder(BlockItemTagId tag, String id) {
		TagAppender<ResourceKey<Block>, Block> builder = builder(tag.block());
		get(id).forEach(builder::addOptional);
		return builder;
	}

	private TagAppender<ResourceKey<Block>, Block> optionalBuilder(BlockItemTagId tag, Collection<ResourceKey<Block>> id) {
		TagAppender<ResourceKey<Block>, Block> builder = builder(tag.block());
		id.forEach(builder::addOptional);
		return builder;
	}

	private TagAppender<ResourceKey<Block>, Block> optionalBuilder(TagKey<Block> tag, Collection<ResourceKey<Block>> id) {
		TagAppender<ResourceKey<Block>, Block> builder = builder(tag);
		id.forEach(builder::addOptional);
		return builder;
	}
	//~}

	private Stream<Identifiable> stream(String id) {
		return BlockCreator.BLOCKS.stream().filter(stringItemLikeEntry -> stringItemLikeEntry.getPath().contains(id)).map(ItemLikeEntry::blockKey).sorted(Comparator.comparing(ResourceKey::identifier)).map(i->(Identifiable)i);
	}

	private List<ResourceKey<Block>> get(String id) {
		return BlockCreator.BLOCKS.stream().filter(stringItemLikeEntry -> stringItemLikeEntry.getPath().contains(id)).map(ItemLikeEntry::blockKey).sorted(Comparator.comparing(ResourceKey::identifier)).toList();
	}

	private List<ResourceKey<Block>> get(Class<? extends Block> block) {
		return BlockCreator.BLOCKS.stream().filter(ItemLikeEntry -> ItemLikeEntry.get().getClass().equals(block)).map(ItemLikeEntry::blockKey).sorted(Comparator.comparing(ResourceKey::identifier)).toList();
	}

	private static ResourceKey<Block> of(Map.Entry<String, Block> e) {
		return ResourceKey.create(Registries.BLOCK, Pyrite.of(e.getKey()));
	}

	private static ResourceKey<Block> of(String e) {
		return ResourceKey.create(Registries.BLOCK, Pyrite.of(e));
	}

	private static ResourceKey<Block> of(Identifier e) {
		return ResourceKey.create(Registries.BLOCK, e);
	}
}
//?}