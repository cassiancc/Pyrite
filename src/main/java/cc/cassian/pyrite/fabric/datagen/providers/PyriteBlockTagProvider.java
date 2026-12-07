//? fabric {
package cc.cassian.pyrite.fabric.datagen.providers;

import cc.cassian.asphodel.fabric.datagen.MultiversionedBlockTagsProvider;
import cc.cassian.asphodel.util.CommonUtils;
import cc.cassian.pyrite.Pyrite;
import cc.cassian.pyrite.blocks.*;
import cc.cassian.pyrite.core.PyriteBlockItemTags;
import cc.cassian.pyrite.core.PyriteBlockTags;
import cc.cassian.asphodel.util.ItemLikeEntry;

import cc.cassian.pyrite.registry.BlockCreator;
import cc.cassian.pyrite.registry.PyriteBlocks;
import cc.cassian.pyrite.registry.PyriteItemGroups;
import cc.cassian.pyrite.util.sets.ColoredSet;
import cc.cassian.pyrite.util.sets.ResourceBlockSet;
import cc.cassian.pyrite.util.sets.WoodSet;
import com.blackgear.vanillabackport.core.data.tags.ModBlockTags;
import net.fabricmc.fabric.api.block.v1.BlockFunctionalityTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
//~ if >26.1 'cc.cassian.asphodel.tags' -> 'net.minecraft.tags' {
import cc.cassian.asphodel.tags.BlockItemTagId;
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

import static net.minecraft.resources.ResourceLocation.*;

@SuppressWarnings("all")
public class PyriteBlockTagProvider extends MultiversionedBlockTagsProvider {
	public PyriteBlockTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, registryLookupFuture);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		// pyrite tags
		optionalBuilder(PyriteBlockItemTags.AMETHYST, "amethyst");
		tagBuilder(PyriteBlockItemTags.CARPET, ModCarpet.class);
		optionalBuilder(PyriteBlockItemTags.CHESTS, "_chest");
		optionalBuilder(PyriteBlockItemTags.COPPER, get("copper").stream().filter(t->{
			String string = t.asphodel$identifier().toString();
			if (string.contains("oxidized") || string.contains("weathered") || string.contains("exposed") || string.contains("lever")) {
				return false;
			}
			return true;
		}).toList());
		tagBuilder(PyriteBlockItemTags.CONCRETE_SLABS, "concrete_slab");
		tagBuilder(PyriteBlockItemTags.CONCRETE_STAIRS, "concrete_stairs");
		tagBuilder(PyriteBlockItemTags.CRAFTING_TABLES, ModCraftingTable.class);
		tagBuilder(PyriteBlockItemTags.FENCES, FenceBlock.class);
		optionalBuilder(PyriteBlockItemTags.DIAMOND, "diamond");
		optionalBuilder(PyriteBlockItemTags.EMERALD, "emerald");
		optionalBuilder(PyriteBlockItemTags.EXPOSED_COPPER, "exposed_copper");
		optionalBuilder(PyriteBlockItemTags.GOLD, "gold");
		optionalBuilder(PyriteBlockItemTags.IRON, "iron");
		tagBuilder(PyriteBlockItemTags.LADDERS, "ladder");
		optionalBuilder(PyriteBlockItemTags.LAMPS, "_lamp");
		optionalBuilder(PyriteBlockItemTags.LAPIS, "lapis");
		tagBuilder(PyriteBlockItemTags.MUSHROOM_STEM, "mushroom_stem");
		optionalBuilder(PyriteBlockItemTags.OBSIDIAN, "obsidian");
		optionalBuilder(PyriteBlockItemTags.PLANKS, "planks");
		optionalBuilder(PyriteBlockItemTags.QUARTZ, "quartz");
		optionalBuilder(PyriteBlockItemTags.NETHERITE, "netherite");
		optionalBuilder(PyriteBlockItemTags.OXIDIZED_COPPER, "oxidized_copper");
		optionalBuilder(PyriteBlockItemTags.REDSTONE, "redstone");
		tagBuilder(PyriteBlockItemTags.STAINED_GLASS, "stained_glass");
		tagBuilder(PyriteBlockItemTags.STAINED_FRAMED_GLASS.block()).addAll(get("_framed_glass").stream().filter(p->!p.asphodel$identifier().getPath().contains("pane")));
		tagBuilder(PyriteBlockItemTags.TERRACOTTA.block()).addAll(get("terracotta").stream().filter(p->!p.asphodel$identifier().getPath().contains("bricks")));
		tagBuilder(PyriteBlockItemTags.TERRACOTTA_BRICKS, "terracotta_bricks");
		tagBuilder(PyriteBlockItemTags.WALL_GATES, "wall_gate")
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
		tagBuilder(BlockFunctionalityTags.CAN_CLIMB_TRAPDOOR_ABOVE).addOptionalTag(PyriteBlockItemTags.LADDERS.block());

		// conventional tag
		tagBuilder(ConventionalBlockTags.WOODEN_CHESTS).addOptionalTag(PyriteBlockItemTags.CHESTS.block());
		optionalBuilder(ConventionalBlockTags.CONCRETES, "concrete");
		optionalBuilder(ConventionalBlockTags.OBSIDIANS, "obsidian");
		tagBuilder(ConventionalBlockTags.PLAYER_WORKSTATIONS_CRAFTING_TABLES).addOptionalTag(PyriteBlockItemTags.CRAFTING_TABLES.block());
		tagBuilder(ConventionalBlockTags.GLASS_BLOCKS_COLORLESS).add(PyriteBlocks.FRAMED_GLASS);
		tagBuilder(ConventionalBlockTags.GLASS_PANES_COLORLESS).add(PyriteBlocks.FRAMED_GLASS_PANE);
		tagBuilder(ConventionalBlockTags.GLASS_BLOCKS).addOptionalTag(PyriteBlockItemTags.STAINED_GLASS.block());
		tagBuilder(ConventionalBlockTags.GLASS_BLOCKS_TINTED).addOptionalTag(PyriteBlockItemTags.STAINED_GLASS.block()).addOptionalTag(PyriteBlockItemTags.STAINED_FRAMED_GLASS.block());
		optionalBuilder(ConventionalBlockTags.BLACK_DYED, "black_");
		optionalBuilder(ConventionalBlockTags.BLUE_DYED, get("blue_").stream().filter(c-> {
			String path = c.asphodel$identifier().getPath();
			if (path.contains("nether")) return false;
			return true;
		}).toList());
		optionalBuilder(ConventionalBlockTags.BROWN_DYED, get("brown_").stream().filter(c-> {
			String path = c.asphodel$identifier().getPath();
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
			String path = c.asphodel$identifier().getPath();
			if (path.contains("sandstone")) return false;
			else if (path.contains("mushroom")) return false;
			else if (path.contains("copper")) return false;
			return true;
		}).toList());
		optionalBuilder(ConventionalBlockTags.WHITE_DYED, "white_");
		optionalBuilder(ConventionalBlockTags.YELLOW_DYED, "yellow_");

		// minecraft tags
		tagBuilder(BlockTags.BEACON_BASE_BLOCKS).addAll(BlockCreator.BLOCKS.stream().filter(ItemLikeEntry -> {
			var b = ItemLikeEntry.get().getClass().equals(ModBlock.class) || ItemLikeEntry.get().getClass().equals(ModPillar.class);
			if (!b) return false;
			var key = ItemLikeEntry.getPath();
			if (key.contains("diamond") || key.contains("emerald") || key.contains("iron") || key.contains("gold") || key.contains("netherite")) {
				return true;
			}
			return false;
		}).map(ItemLikeEntry::blockKey).sorted(Comparator.comparing(ResourceKey::asphodel$identifier)));
		tagBuilder(BlockTags.CEILING_HANGING_SIGNS).addAll(get(PyriteItemGroups.SIGNS).stream().filter(key->contains(key, "hanging_sign")));
		tagBuilder(BlockTags.CLIMBABLE).addOptionalTag(PyriteBlockItemTags.LADDERS.block());
		tagBuilder(BlockTags.COMBINATION_STEP_SOUND_BLOCKS).addOptionalTag(PyriteBlockItemTags.CARPET.block());
		tagBuilder(BlockTags.DIRT).addAll(get("turf"));
		tagBuilder(BlockTags.DRAGON_IMMUNE).addOptionalTag(PyriteBlockItemTags.OBSIDIAN.block());
		tagBuilder(BlockTags.GUARDED_BY_PIGLINS).addOptionalTag(PyriteBlockItemTags.CHESTS).addOptionalTag(PyriteBlockItemTags.ARMADILLO_BOXES);
		tagBuilder(BlockTags.FLOWER_POTS).addAll(PyriteItemGroups.POTTED_FLOWERS.values().stream().map(s->ResourceKey.create(Registries.BLOCK, s.get().asphodel$identifier())).toList());
		tagBuilder(BlockTags.INFINIBURN_END).addAll(get("netherrack"));
		tagBuilder(BlockTags.INFINIBURN_OVERWORLD).addAll(get("netherrack"));
		tagBuilder(BlockTags.INFINIBURN_NETHER).addAll(get("netherrack"));
		//~ if >26.1 'BlockTags.CONCRETE_POWDER' -> 'BlockItemTags.CONCRETE_POWDERS' {
		optionalBuilder(BlockTags.CONCRETE_POWDER, "concrete_powder");
		//~}
		//~ if >26.1 'BlockTags' -> 'BlockItemTags' {
		optionalBuilder(BlockTags.LOGS_THAT_BURN, "log");
		optionalBuilder(BlockTags.LOGS_THAT_BURN, "stem");
		tagBuilder(BlockTags.LOGS_THAT_BURN).addOptionalTag(PyriteBlockTags.AZALEA_LOGS);
		//~}
		tagBuilder(BlockTags.NEEDS_DIAMOND_TOOL).addOptionalTag(PyriteBlockItemTags.OBSIDIAN.block()).addOptionalTag(PyriteBlockItemTags.NETHERITE.block());
		tagBuilder(BlockTags.NEEDS_IRON_TOOL).addOptionalTag(PyriteBlockItemTags.GOLD.block()).addOptionalTag(PyriteBlockItemTags.DIAMOND.block()).addOptionalTag(PyriteBlockItemTags.EMERALD.block());
		tagBuilder(BlockTags.NEEDS_STONE_TOOL).addOptionalTag(PyriteBlockItemTags.IRON.block()).addOptionalTag(PyriteBlockItemTags.LAPIS.block()).addOptionalTag(PyriteBlockItemTags.COPPER.block()).addOptionalTag(PyriteBlockItemTags.EXPOSED_COPPER.block()).addOptionalTag(PyriteBlockItemTags.OXIDIZED_COPPER.block()).addOptionalTag(PyriteBlockItemTags.WEATHERED_COPPER.block());
		tagBuilder(BlockTags.PLANKS).addOptionalTag(PyriteBlockItemTags.PLANKS.block());
//		optionalBuilder(BlockTags.SUPPORTS_BAMBOO, "gravel");
		tagBuilder(BlockTags.WALL_HANGING_SIGNS).addAll(get(PyriteItemGroups.SIGNS).stream().filter(key->contains(key, "hanging_sign")).map(blockResourceKey -> of(blockResourceKey.asphodel$identifier().withPath(path->path.replace("hanging_sign","hanging_wall_sign")))));
		optionalBuilder(BlockTags.WOOL, "wool");
		tagBuilder(BlockTags.STANDING_SIGNS).addAll(get(PyriteItemGroups.SIGNS).stream().filter(key->!contains(key, "hanging_sign")));
		tagBuilder(BlockTags.WALLS).addAll(get(ModWall.class));
		optionalBuilder(ModBlockTags.BARS, "bars");
		tagBuilder(PyriteBlockItemTags.TORCH_LEVERS.block()).addAll(get(TorchLever.class));
		tagBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
				.addAll(get("concrete"));
		tagBuilder(PyriteBlockItemTags.ARMADILLO_BOXES.block())
				.add(PyriteBlocks.ARMADILLO_BOXES.stream().map(ItemLikeEntry::get).toArray(Block[]::new));
		tagBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
				.addOptionalTag(PyriteBlockItemTags.ARMADILLO_BOXES)
				.add(PyriteBlocks.FRAMED_GLASS)
				.add(PyriteBlocks.FRAMED_GLASS_PANE)
				.addOptionalTag(PyriteBlockItemTags.BRICKS)
				.addOptionalTag(PyriteBlockItemTags.BRICK_SLABS)
				.addOptionalTag(PyriteBlockItemTags.BRICK_STAIRS)
				.addOptionalTag(PyriteBlockItemTags.BRICK_WALLS)
				.addOptionalTag(PyriteBlockItemTags.WALL_GATES)
				.addOptionalTag(PyriteBlockItemTags.OBSIDIAN)
				.addOptionalTag(PyriteBlockItemTags.AMETHYST)
				.addOptionalTag(PyriteBlockItemTags.QUARTZ)
				.addOptionalTag(PyriteBlockItemTags.NETHERITE)
				.addOptionalTag(PyriteBlockItemTags.DIAMOND)
				.addOptionalTag(PyriteBlockItemTags.LAPIS)
				.addOptionalTag(PyriteBlockItemTags.EMERALD)
				.addOptionalTag(PyriteBlockItemTags.GOLD)
				.addOptionalTag(PyriteBlockItemTags.IRON)
				.addOptionalTag(PyriteBlockItemTags.COPPER)
				.addOptionalTag(PyriteBlockItemTags.WEATHERED_COPPER)
				.addOptionalTag(PyriteBlockItemTags.OXIDIZED_COPPER)
				.addOptionalTag(PyriteBlockItemTags.EXPOSED_COPPER)
				.addOptionalTag(PyriteBlockItemTags.REDSTONE)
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
//		tagBuilder(ConventionalBlockTags.NATURAL_WOODS).add(PyriteBlocks.AZALEA.wood());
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
			tagBuilder(ModBlockTags.WOODEN_SHELVES).add(woodSet.shelf());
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

		tagBuilder(BlockTags.SLABS).addAll(get(ModSlab.class));
		tagBuilder(BlockTags.SLABS).addAll(get(WeatheringCopperSlabBlock.class));

		tagBuilder(BlockTags.STAIRS).addAll(get(ModStairs.class));
		tagBuilder(BlockTags.STAIRS).addAll(get(WeatheringCopperStairBlock.class));

		for (ColoredSet woolSet : BlockCreator.WOOL_SETS) {
			tagBuilder(BlockTags.DAMPENS_VIBRATIONS).add(woolSet.slab()).add(woolSet.stairs());
			tagBuilder(PyriteBlockTags.SHEARS_MAJOR_BREAKING_SPEED).add(woolSet.slab()).add(woolSet.stairs());
		}

		// fd tags
		optionalBuilder(TagKey.create(Registries.BLOCK, CommonUtils.id("farmersdelight", "cabinets/wooden")), "cabinet");
		optionalBuilder(TagKey.create(Registries.BLOCK, CommonUtils.id("farmersdelight", "cabinets")), "cabinet");

		// quad tags
		tagBuilder(TagKey.create(Registries.BLOCK, CommonUtils.id("quad", "cats_on_blocks/sit"))).addOptionalTag(PyriteBlockItemTags.CHESTS.block());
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
        return key.asphodel$identifier().toString().contains(hangingSign);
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

	private FabricTagProvider<Block>.FabricTagBuilder optionalBuilder(TagKey<Block> tag, String id) {
		var builder = getOrCreateTagBuilder(tag);
		get(id).forEach(builder::addOptional);
		return builder;
	}

	private TagAppender<Block> tagBuilder(BlockItemTagId fences, Class<? extends Block> aClass) {
		return getOrCreateTagBuilder(fences.block()).addAll(get(aClass));
	}

	private TagAppender<Block> tagBuilder(BlockItemTagId fences, String id) {
		return getOrCreateTagBuilder(fences.block()).addAll(get(id));
	}

	private FabricTagProvider<Block>.FabricTagBuilder optionalBuilder(BlockItemTagId tag, String id) {
		var builder = getOrCreateTagBuilder(tag.block());
		get(id).forEach(builder::addOptional);
		return builder;
	}

	private FabricTagProvider<Block>.FabricTagBuilder optionalBuilder(BlockItemTagId tag, Collection<ResourceKey<Block>> id) {
		var builder = getOrCreateTagBuilder(tag.block());
		id.forEach(builder::addOptional);
		return builder;
	}

	private FabricTagProvider<Block>.FabricTagBuilder optionalBuilder(TagKey<Block> tag, Collection<ResourceKey<Block>> id) {
		var builder = getOrCreateTagBuilder(tag);
		id.forEach(builder::addOptional);
		return builder;
	}
	//~}

	private List<ResourceKey<Block>> get(String id) {
		return BlockCreator.BLOCKS.stream().filter(stringItemLikeEntry -> stringItemLikeEntry.getPath().contains(id)).map(ItemLikeEntry::blockKey).sorted(Comparator.comparing(ResourceKey::asphodel$identifier)).toList();
	}

	private List<ResourceKey<Block>> get(Class<? extends Block> block) {
		return BlockCreator.BLOCKS.stream().filter(ItemLikeEntry -> ItemLikeEntry.get().getClass().equals(block)).map(ItemLikeEntry::blockKey).sorted(Comparator.comparing(ResourceKey::asphodel$identifier)).toList();
	}

	private static ResourceKey<Block> of(Map.Entry<String, Block> e) {
		return ResourceKey.create(Registries.BLOCK, Pyrite.of(e.getKey()));
	}

	private static ResourceLocation of(String e) {
		return Pyrite.of(e);
	}

	private static ResourceKey<Block> of(ResourceLocation e) {
		return ResourceKey.create(Registries.BLOCK, e);
	}
}
//?}