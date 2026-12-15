package cc.cassian.pyrite;

import cc.cassian.asphodel.Platform;
import cc.cassian.asphodel.events.EventDispatcher;
import cc.cassian.asphodel.references.Identifiable;
import cc.cassian.asphodel.util.CommonRegistry;
import cc.cassian.asphodel.util.CommonUtils;
import cc.cassian.asphodel.util.ItemLikeEntry;
import cc.cassian.asphodel.util.RegistryUtils;
import cc.cassian.pyrite.blocks.ArmadilloBoxBlock;
import cc.cassian.pyrite.config.ModConfig;
import cc.cassian.pyrite.registry.*;
import cc.cassian.pyrite.util.ModHelpers;
import cc.cassian.pyrite.util.ModLists;
import cc.cassian.pyrite.util.VanillaConstants;
import cc.cassian.pyrite.util.sets.ColoredSet;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Arrays;
import java.util.Optional;

import static cc.cassian.pyrite.registry.BlockCreator.*;
import static cc.cassian.pyrite.util.ModLists.*;
import static cc.cassian.pyrite.util.ModHelpers.*;
import static cc.cassian.pyrite.util.VanillaConstants.*;

public class Pyrite {
	public static final String MOD_ID = "pyrite";
	public static final Logger LOGGER = LogManager.getLogger("Pyrite");
	public static final ModConfig CONFIG = ModConfig.createToml(Platform.INSTANCE.configPath(), "", MOD_ID, ModConfig.class);
	public static final CommonRegistry REGISTRAR = RegistryUtils.registrar(MOD_ID);
	public static final EventDispatcher EVENTS = new EventDispatcher(MOD_ID);

	public static void init() {
		ModLists.populateLinkedHashMaps();
		// Framed Glass
		PyriteBlocks.FRAMED_GLASS = createPyriteBlock("framed_glass","glass", 2.0f, MapColor.NONE, 0, "framed_glass");
		// Framed Glass Pane
		PyriteBlocks.FRAMED_GLASS_PANE = createPyriteBlock( "framed_glass_pane","glass_pane", 2.0f, MapColor.NONE, 0, "framed_glass_pane");
		// Switchable Glass
		PyriteBlocks.SWITCHABLE_GLASS = createPyriteBlock("switchable_glass", "switchable_glass", Blocks.GLASS, "redstone-group");
		// Cobblestone Bricks
		PyriteBlocks.COBBLESTONE_BRICKS = generateBrickSet("cobblestone_brick", Blocks.COBBLESTONE, MapColor.STONE, true);
		PyriteBlocks.COBBLED_DEEPSLATE_BRICKS = generateBrickSet("cobbled_deepslate_brick", Blocks.COBBLED_DEEPSLATE, MapColor.STONE, true);
		// Smooth Stone Set
		PyriteBlocks.SMOOTH_STONE_STAIRS = createPyriteBlock("smooth_stone_stairs", "stairs", Blocks.SMOOTH_STONE, "building_blocks");
		generateBrickSet("smooth_stone_brick", Blocks.SMOOTH_STONE, MapColor.STONE, true);
		// Granite Bricks
		generateBrickSet("granite_brick", Blocks.GRANITE, MapColor.DIRT, true);
		// Andesite Bricks
		generateBrickSet("andesite_brick", Blocks.ANDESITE, MapColor.STONE, true);
		// Diorite Bricks
		generateBrickSet("diorite_brick", Blocks.DIORITE, MapColor.QUARTZ, true);
		// Calcite Bricks
		//? if <26.4
		generateBrickSet("calcite_brick", Blocks.CALCITE, MapColor.QUARTZ, true);
		//? if >=26.4 {
		/*addAlias("calcite_bricks", Blocks.POLISHED_CALCITE_BRICKS);
		addAlias("calcite_brick_stairs", Blocks.POLISHED_CALCITE_BRICK_STAIRS);
		addAlias("calcite_brick_slab", Blocks.POLISHED_CALCITE_BRICK_SLAB);
		addAlias("calcite_brick_wall", Blocks.POLISHED_CALCITE_BRICK_WALL);
		generateBrickSet("mossy_calcite_brick", Blocks.CALCITE);
		*///?}
		// Mossy Tuff Bricks
		generateBrickSet("mossy_tuff_brick", Blocks.TUFF_BRICKS);
		// Mossy Deepslate Bricks
		generateBrickSet("mossy_deepslate_brick", Blocks.DEEPSLATE_BRICKS);
		// Sandstone Bricks
		generateBrickSet("sandstone_brick", Blocks.SANDSTONE);
		// Red Sandstone Bricks
		generateBrickSet("red_sandstone_brick", Blocks.RED_SANDSTONE);
		// Terracotta Bricks
		PyriteBlocks.TERRACOTTA_BRICK = generateBrickSet("terracotta_brick", Blocks.TERRACOTTA);
		// Grass Set
		generateTurfSets();
		// Nether Brick Fence Gate
		PyriteBlocks.NETHER_BRICK_FENCE_GATE = createPyriteBlock("nether_brick_fence_gate","fence_gate", Blocks.NETHER_BRICK_FENCE, "building_blocks");
		// Resource Blocks
		for (var resourceBlock : VanillaConstants.RESOURCE_BLOCKS) {
			String block = resourceBlock.getPath();
			//If the block provided isn't a wall block, add the wall tag.
			if (block.contains("block")) {
				block = block.substring(0, block.indexOf("_block"));
			}
			createResourceBlockSet(block, (Block) resourceBlock.get());
		}
		// Armadillo Boxes
		PyriteBlocks.ARMADILLO_BOX = registerArmadilloBox("armadillo_box");
		for (String vanillaDye : VANILLA_DYES) {
			registerArmadilloBox(vanillaDye+"_armadillo_box");
		}
		// Torch Levers
		PyriteBlocks.TORCH_LEVER = createTorchLever("torch_lever", Blocks.TORCH, ParticleTypes.FLAME);
		PyriteBlocks.REDSTONE_TORCH_LEVER = createTorchLever("redstone_torch_lever", Blocks.SOUL_TORCH, DustParticleOptions.REDSTONE);
		PyriteBlocks.SOUL_TORCH_LEVER = createTorchLever("soul_torch_lever", Blocks.SOUL_TORCH, ParticleTypes.SOUL_FIRE_FLAME);
		PyriteBlocks.COPPER_TORCH_LEVER = createTorchLever("copper_torch_lever", Blocks.COPPER_TORCH, ParticleTypes.COPPER_FIRE_FLAME);
		// Lamps
		PyriteBlocks.LIT_REDSTONE_LAMP = createPyriteBlock("lit_redstone_lamp", "lamp", Blocks.REDSTONE_LAMP, 15, "functional");
		PyriteBlocks.GLOWSTONE_LAMP = createPyriteBlock("glowstone_lamp","lamp", Blocks.GLOWSTONE, 15, "functional");
		// Classic Features
		createPyriteBlock("glowing_obsidian","obsidian", 50f, MapColor.COLOR_RED, 15, "obsidian");
		createPyriteBlock("nostalgia_glowing_obsidian","obsidian", 50f, MapColor.COLOR_RED, 15, "obsidian");
		createPyriteBlock("locked_chest", "facing", Blocks.CHEST, 15, "functional");
		generateNostalgiaBlocks();
		// Classic Flowers
		generateFlowers();
		// Blue Nether Bricks
		PyriteBlocks.BLUE_NETHER_BRICKS = generateBrickSet("blue_nether_brick", Blocks.NETHER_BRICKS, MapColor.COLOR_BLUE, 0, "coloured_nether_bricks");
		// Charred Nether Bricks
		PyriteBlocks.CHARRED_NETHER_BRICKS = generateBrickSet("charred_nether_brick", Blocks.NETHER_BRICKS, MapColor.COLOR_BLACK, 0, "coloured_nether_bricks");
		// Vanilla Crafting Tables
		generateVanillaCraftingTables();
		// Modded Crafting Tables
		/*if (Platform.INSTANCE.isModLoaded("aether")) {
			createPyriteBlock("skyroot_crafting_table","crafting", Blocks.CRAFTING_TABLE, "crafting_table");
			createPyriteBlock( "holystone_wall_gate","wall_gate", Blocks.STONE, BlockSetType.STONE, "misc");
			createPyriteBlock( "mossy_holystone_wall_gate","wall_gate", Blocks.STONE, BlockSetType.STONE, "misc");
			createPyriteBlock( "holystone_brick_wall_gate","wall_gate", Blocks.STONE, BlockSetType.STONE, "misc");
			createPyriteBlock( "icestone_wall_gate","wall_gate", Blocks.STONE, BlockSetType.STONE, "misc");
			createPyriteBlock( "aerogel_wall_gate","wall_gate", Blocks.STONE, BlockSetType.STONE, "misc");
			createPyriteBlock( "carved_wall_gate","wall_gate", Blocks.STONE, BlockSetType.STONE, "misc");
			createPyriteBlock( "angelic_wall_gate","wall_gate", Blocks.STONE, BlockSetType.STONE, "misc");
			createPyriteBlock( "hellfire_wall_gate","wall_gate", Blocks.STONE, BlockSetType.STONE, "misc");
		}
		 */
		// Red Mushroom Wood Set
		PyriteBlocks.RED_MUSHROOM_STEM = createPyriteBlock("red_mushroom_stem", "log", Blocks.MUSHROOM_STEM, "red_mushroom");
		PyriteBlocks.RED_MUSHROOM_WOOD = createWoodSet("red_mushroom", MapColor.COLOR_RED, 0, "wood");
		// Brown Mushroom Wood Set
		PyriteBlocks.BROWN_MUSHROOM_STEM = createPyriteBlock("brown_mushroom_stem", "log", Blocks.MUSHROOM_STEM, "brown_mushroom");
		PyriteBlocks.BROWN_MUSHROOM_WOOD = createWoodSet("brown_mushroom", MapColor.COLOR_BROWN, 0, "wood");
		// Azalea Wood Set
		PyriteBlocks.AZALEA = createWoodSetWithLog("azalea", MapColor.CRIMSON_NYLIUM, 0);
		// Autogenerate dye blocks.
        for (int dyeIndex = 0; dyeIndex < DYES.length; dyeIndex++) {
			String dye = ModLists.DYES[dyeIndex];
			int blockLux = checkDyeLux(dye);
			MapColor color = checkDyeMapColour(dye);
			final boolean VANILLA_DYE = Arrays.asList(VANILLA_DYES).contains(dye);
			ItemLikeEntry<Block> wool = null;
			ItemLikeEntry<Block> carpet = null;
			if (!VANILLA_DYE) {
				// Dye items.
				registerPyriteItem(dye + "_dye");
				// Dyed Wool
				wool = createPyriteBlock(dye + "_wool", "block", WOOL_MATCH.get(dye).value(), color, blockLux, "colored_blocks");
				// Dyed Carpet
				carpet = createPyriteBlock(dye + "_carpet", "carpet", CARPET_MATCH.get(dye).value(), color, blockLux, "colored_blocks");
				// Dyed Concrete
				createPyriteBlock(dye+"_concrete", "block", CONCRETE_MATCH.get(dye).value(), color, blockLux, "concrete");
				// Dyed Concrete Powder
				createPyriteBlock(dye+"_concrete_powder", "concrete_powder", WHITE_CONCRETE_POWDER.value(), color, blockLux, "concrete_powder");
			}

			//? if >26.2 {
			/*if (!VANILLA_DYE) {
				// Dyed Concrete Stairs
				createPyriteBlock(dye+"_concrete_stairs", "stairs", WHITE_CONCRETE.value(), color, blockLux, "concrete_stairs");
				// Dyed Concrete Slab
				createPyriteBlock(dye+"_concrete_slab", "slab", WHITE_WOOL.value(), color, blockLux, "concrete_slab");
			} else {
				ModHelpers.addAlias(dye+"_concrete_slab");
				ModHelpers.addAlias(dye+"_concrete_stairs");
			}
			*///?} else {
			// Dyed Concrete Stairs
			createPyriteBlock(dye+"_concrete_stairs", "stairs", WHITE_CONCRETE.value(), color, blockLux, "concrete_stairs");
			// Dyed Concrete Slab
			createPyriteBlock(dye+"_concrete_slab", "slab", WHITE_WOOL.value(), color, blockLux, "concrete_slab");
			//?}

			//? if >26.2 {
			/*if (!VANILLA_DYE) {
				// Dyed Wool Stairs
				var woolStairs = createPyriteBlock(dye+"_wool_stairs", "stairs", WHITE_WOOL.value(), color, blockLux, "wool_stairs");
				// Dyed Wool Slab
				var woolSlab = createPyriteBlock(dye+"_wool_slab", "slab", WHITE_WOOL.value(), color, blockLux, "wool_slab");
				WOOL_SETS.add(new ColoredSet(dye, Optional.ofNullable(wool), Optional.ofNullable(carpet), woolStairs, woolSlab));
			} else {
				ModHelpers.addAlias(dye+"_wool_slab");
				ModHelpers.addAlias(dye+"_wool_stairs");
			}
			*///?} else {
			// Dyed Wool Stairs
			var woolStairs = createPyriteBlock(dye+"_wool_stairs", "stairs", WHITE_WOOL.value(), color, blockLux, "wool_stairs");
			// Dyed Wool Slab
			var woolSlab = createPyriteBlock(dye+"_wool_slab", "slab", WHITE_WOOL.value(), color, blockLux, "wool_slab");
			WOOL_SETS.add(new ColoredSet(dye, Optional.ofNullable(wool), Optional.ofNullable(carpet), woolStairs, woolSlab));
			//?}

			//Dyed Planks and plank products
			createWoodSet(dye + "_stained", color, blockLux, "dyed_wood");
			// Dyed Bricks and brick products
			generateBrickSet(dye + "_brick", Blocks.BRICKS, color, blockLux, "dyed_bricks");
			if (!VANILLA_DYE) {
				// Dyed Terracotta
				createPyriteBlock(dye+"_terracotta", "block", Blocks.TERRACOTTA,color, blockLux, "terracotta");
				// Dyed Glazed Terracotta
				//coming soon - createPyriteBlock(dye+"_glazed_terracotta", "block", Blocks.TERRACOTTA,color, blockLux);
			}
			// Dyed Terracotta Bricks
			generateBrickSet(dye+"_terracotta_brick", Blocks.TERRACOTTA, color, blockLux, "terracotta_bricks");
			// Dyed Torches
			createTorch(dye+"_torch", getTorchParticle(dye));
			if (!VANILLA_DYE) {
				// Dyed Stained Glass
				createPyriteBlock(dye+"_stained_glass","stained_framed_glass", 0.3f, color, blockLux, "stained_glass");
				// Dyed Stained Glass Pane
				createPyriteBlock(dye+"_stained_glass_pane","stained_framed_glass_pane", 0.3f, color, blockLux, "stained_glass_pane");
			}
			// Dyed Lamps
			createPyriteBlock(dye + "_lamp","lamp", 0.3f, color, 15, "lamp");
			// Dyed Framed Glass
			createPyriteBlock(dye+"_framed_glass","stained_framed_glass", 2.0f, color, blockLux, "framed_glass");
			// Dyed Framed Glass Pane
			createPyriteBlock( dye+"_framed_glass_pane","stained_framed_glass_pane", 2.0f, color, blockLux, "framed_glass_pane");
			// Dyed Torch Levers
			createTorchLever(dye+"_torch_lever", Blocks.TORCH, getTorchParticle(dye));
		}
		// Autogenerate Wall Gates
		for (Block wallsBlock : ModLists.VANILLA_WALLS) {
			//Find block ID
			String block = findVanillaBlockID(wallsBlock);
			//If the block provided isn't a wall block, add the wall tag.
			if (!block.contains("wall")) {
				block = block + "_wall";
			}
			//Create block.
			createPyriteBlock(block + "_gate","wall_gate", wallsBlock, BlockSetType.STONE, "building_blocks");
		}

        // Add aliases for content removed in 1.21.9.
        addAlias("copper_bars");
        addAlias("exposed_copper_bars");
        addAlias("weathered_copper_bars");
        addAlias("oxidized_copper_bars");
        addAlias("waxed_copper_bars");
        addAlias("waxed_exposed_copper_bars");
        addAlias("waxed_weathered_copper_bars");
        addAlias("waxed_oxidized_copper_bars");

		PyriteBlockEntities.init();
		PyriteStats.init();
		PyriteMenus.init();
		PyriteItemGroups.buildContents();
	}

	public static Identifier of(String path) {
        return REGISTRAR.id(path);
    }

	public static <T extends ItemLike> ItemLikeEntry<T> entryOf(String id, T itemlike) {
		return new ItemLikeEntry<>(Pyrite.of(id), itemlike);
	}

	public static ItemLikeEntry<Block> entryOf(Block vanillaBlock) {
		return new ItemLikeEntry<>(BuiltInRegistries.BLOCK.getKey(vanillaBlock), vanillaBlock);
	}
}