//? fabric {
package cc.cassian.pyrite.fabric.datagen.providers;

import cc.cassian.asphodel.util.CommonUtils;
import cc.cassian.pyrite.Pyrite;
import cc.cassian.pyrite.blocks.ModCraftingTable;
import cc.cassian.pyrite.condition.PyriteResourceConditions;
import cc.cassian.pyrite.core.PyriteBlockItemTags;
import cc.cassian.asphodel.util.ItemLikeEntry;
import cc.cassian.pyrite.fabric.datagen.PyriteDataGeneratorUtil;
import cc.cassian.pyrite.registry.BlockCreator;
import cc.cassian.pyrite.registry.PyriteBlocks;
import cc.cassian.pyrite.util.sets.*;
import cc.cassian.pyrite.util.ModHelpers;
import cc.cassian.pyrite.util.ModLists;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.blackgear.vanillabackport.common.registries.items.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.fabricmc.fabric.impl.resource.conditions.conditions.AllModsLoadedResourceCondition;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.critereon.PlayerTrigger;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.worldgen.BootstrapContext;
import cc.cassian.asphodel.tags.BlockItemTagId;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
//? if >26.1 {
/*import net.minecraft.tags.BlockItemTags;
 *///?}
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LadderBlock;
import org.jspecify.annotations.Nullable;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

import static cc.cassian.pyrite.fabric.FabricPlatformImpl.WAXABLES;
import static cc.cassian.pyrite.util.ModHelpers.getRequiredOptions;
import static cc.cassian.pyrite.registry.BlockCreator.*;
import static net.minecraft.data.recipes.ShapedRecipeBuilder.shaped;
import static net.minecraft.data.recipes.ShapelessRecipeBuilder.shapeless;

@SuppressWarnings("all")
public class PyriteRecipeProvider extends FabricRecipeProvider {


	public PyriteRecipeProvider(FabricDataOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(packOutput, registriesFuture);
	}

	RecipeOutput output;
	
	@Override
	public void buildRecipes(RecipeOutput output) {
		this.output = output;
				// one-off recipes
				fenceGate(getItem("nether_brick_fence_gate"), Ingredient.of(Items.NETHER_BRICKS), Ingredient.of(Items.NETHER_BRICK), (List.of("nether_brick_fence_gate")));

				stairs(getItem("smooth_stone_stairs"), Items.SMOOTH_STONE, List.of("smooth_stone_stairs"));
				stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, getItem("smooth_stone_stairs"), Items.SMOOTH_STONE, 1, List.of("smooth_stone_stairs"));

				shapeless(RecipeCategory.REDSTONE, getItem("lit_redstone_lamp"))
						.requires(Items.REDSTONE_LAMP)
						.requires(Items.REDSTONE_TORCH)
						.unlockedBy(getHasName(Items.REDSTONE_LAMP), has(Items.REDSTONE_LAMP))
						.save(configuredOutput("lit_redstone_lamp"));

				shaped(RecipeCategory.DECORATIONS, getItem("glowing_obsidian"))
						.pattern("X#")
						.pattern("#X")
						.define('X', Items.OBSIDIAN)
						.define('#', Items.MAGMA_BLOCK)
						.unlockedBy(getHasName(Items.MAGMA_BLOCK), has(Items.MAGMA_BLOCK))
						.save(configuredOutput("glowing_obsidian"));
				shaped(RecipeCategory.DECORATIONS, getItem("charred_nether_bricks"))
						.pattern("X#")
						.pattern("#X")
						.define('X', Items.FIRE_CHARGE)
						.define('#', Items.NETHER_BRICK)
						.unlockedBy(getHasName(Items.NETHER_BRICK), has(Items.NETHER_BRICK))
						.save(configuredOutput("charred_nether_bricks"));


				shaped(RecipeCategory.DECORATIONS, getItem("blue_nether_bricks"))
						.pattern("X#")
						.pattern("#X")
						.define('X', Items.WARPED_FUNGUS)
						.define('#', Items.NETHER_BRICK)
						.unlockedBy(getHasName(Items.NETHER_BRICK), has(Items.NETHER_BRICK))
						.save(configuredOutput("blue_nether_bricks"));


				for (int i = 0; i < PyriteBlocks.ARMADILLO_BOXES.size(); i++) {
					var box =  PyriteBlocks.ARMADILLO_BOXES.get(i);
					if (i == 0) {
						shaped(RecipeCategory.DECORATIONS, box)
								.define('#', Items.BUNDLE)
								.define('-', Items.ARMADILLO_SCUTE)
								.define('I', ConventionalItemTags.IRON_INGOTS)
								.pattern("-I-")
								.pattern("I#I")
								.pattern("---")
								.unlockedBy("has_armadillo_scute", this.has(Items.ARMADILLO_SCUTE)).save(configuredOutput("armadillo_box"));
					} else {
						shapeless(RecipeCategory.DECORATIONS, box).requires(getDyeTag(box.id().withPath(p->p.replace("_armadillo_box", "")))).requires(ingredientOf(PyriteBlockItemTags.ARMADILLO_BOXES.item())).group("armadillo_box").unlockedBy("has_armadillo_scute", this.has(Items.ARMADILLO_SCUTE)).save(configuredOutput("armadillo_box"), "dye_" + box.id().getPath());
					}
				}


				shaped(RecipeCategory.REDSTONE, PyriteBlocks.SWITCHABLE_GLASS, 4)
						.pattern(" X ")
						.pattern("X#X")
						.pattern(" X ")
						.define('#', Items.TINTED_GLASS)
						.define('X', Items.REDSTONE)
						.unlockedBy(getItemName(Items.TINTED_GLASS), has(Items.TINTED_GLASS))
						.save(configuredOutput(List.of("switchable_glass")));

				for (WoodSet woodSet : WOOD_SETS) {
					List<String> requiredOptions = getRequiredOptions(woodSet.planks().id());
					addAll(requiredOptions, getRequiredOptions(Pyrite.of(woodSet.blockID())));
					boat(woodSet.boat(), woodSet.planks(), requiredOptions);
					chestBoat(woodSet.chestBoat().value(), woodSet.boat(), requiredOptions);
					fenceBuilder(woodSet.fence(), Ingredient.of(woodSet.planks())).unlockedBy(getHasName(woodSet.planks()), has(woodSet.planks())).save(configuredOutput(requiredOptions));
					fenceGateBuilder(woodSet.fenceGate(), Ingredient.of(woodSet.planks())).unlockedBy(getHasName(woodSet.planks()), has(woodSet.planks())).save(configuredOutput(requiredOptions));
					hangingSign(woodSet.hangingSign(), woodSet.planks(), requiredOptions);
					sign(woodSet.sign(), woodSet.planks(), requiredOptions);
					shelf(woodSet.shelf(), woodSet.planks(), requiredOptions);
					slabBuilder(RecipeCategory.BUILDING_BLOCKS, woodSet.slab(), Ingredient.of(woodSet.planks())).unlockedBy(getHasName(woodSet.planks()), has(woodSet.planks())).save(configuredOutput(requiredOptions));
					stairBuilder(woodSet.stairs(), Ingredient.of(woodSet.planks())).unlockedBy(getHasName(woodSet.planks()), has(woodSet.planks())).save(configuredOutput(requiredOptions));
					trapdoorBuilder(woodSet.trapdoor(), Ingredient.of(woodSet.planks())).unlockedBy(getHasName(woodSet.planks()), has(woodSet.planks())).save(configuredOutput(requiredOptions));
					doorBuilder(woodSet.door(), Ingredient.of(woodSet.planks())).unlockedBy(getHasName(woodSet.planks()), has(woodSet.planks())).save(configuredOutput(requiredOptions));
					buttonBuilder(woodSet.button(), Ingredient.of(woodSet.planks())).unlockedBy(getHasName(woodSet.planks()), has(woodSet.planks())).save(configuredOutput(requiredOptions));
					pressurePlateBuilder(RecipeCategory.REDSTONE, woodSet.pressurePlate(), Ingredient.of(woodSet.planks())).unlockedBy(getHasName(woodSet.planks()), has(woodSet.planks())).save(configuredOutput(requiredOptions));

					// compat
					chest(woodSet.chest(), woodSet.planks(), requiredOptions);
					cabinet(woodSet.cabinet(), woodSet.slab(), woodSet.trapdoor(), requiredOptions);

				}

				for (TurfSet turfSet : TURF_SETS) {
					List<String> requiredOptions = getRequiredOptions(Pyrite.of(turfSet.name() + "_turf"));
					twoByTwoPacker(RecipeCategory.BUILDING_BLOCKS, turfSet.turf(), turfSet.grassBlock(), 3, requiredOptions);
					slab(turfSet.slab(), turfSet.turf(), requiredOptions);
					stairs(turfSet.stair(), turfSet.turf(), requiredOptions);
					carpet(turfSet.carpet(), turfSet.turf(), requiredOptions);
				}

				for (BrickSet brickSet : BRICK_SETS) {
					List<String> requiredOptions = getRequiredOptions(Pyrite.of(brickSet.blockID()));
					slab(brickSet.slab(), brickSet.base(), requiredOptions);
					stairs(brickSet.stairs(), brickSet.base().asItem(), requiredOptions);
					wall(brickSet.wall(), brickSet.base().asItem(), requiredOptions);
					var wallGateOptions = new ArrayList<>(requiredOptions);
					wallGateOptions.add("wall_gates");
					wallGate(brickSet.wallGate(), brickSet.base().asItem(), brickSet.wall().asItem(), wallGateOptions);
					stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, brickSet.slab(), brickSet.base(), 2, requiredOptions);
					stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, brickSet.stairs(), brickSet.base(), requiredOptions);
					stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, brickSet.wall(), brickSet.base(), requiredOptions);
					stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, brickSet.wallGate(), brickSet.base(), wallGateOptions);
				}

				for (Block wall : ModLists.VANILLA_WALLS) {
					ResourceLocation wallId = wall.asphodel$identifier();
					Item wallGate = getItem(Pyrite.of(wallId.getPath()+"_gate"));
					Item base = getItem(wallId.withPath(block -> block.replace("_wall", "").replace("brick", "bricks").replace("tile", "tiles")));
					wallGate(wallGate, base, wall, List.of("wall_gates"));
					stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, wallGate, base, List.of("wall_gates"));
				}

				for (String name : List.of(
						"cobblestone", "cobbled_deepslate", "smooth_stone", "andesite", "diorite", "calcite", "granite", "sandstone", "red_sandstone"
				)) {
					Item base = getItem(ResourceLocation.withDefaultNamespace(name));
					Item bricks = getItem(name + "_bricks");
					List<String> options = List.of(name + "_bricks");
					if (!name.contains("sandstone")) {
						bricksBuilder(RecipeCategory.BUILDING_BLOCKS, bricks, Ingredient.of(base)).unlockedBy(getHasName(base), has(base)).save(configuredOutput(options));
						shapeless(RecipeCategory.BUILDING_BLOCKS, getItem("mossy_"+name+"_bricks")).requires(bricks).requires(Items.MOSS_BLOCK).unlockedBy(getHasName(base), has(base)).save(configuredOutput(options), "mossy_"+name+"_bricks_from_moss");
						shapeless(RecipeCategory.BUILDING_BLOCKS, getItem("mossy_"+name+"_bricks")).requires(bricks).requires(Items.VINE).unlockedBy(getHasName(base), has(base)).save(configuredOutput(options), "mossy_"+name+"_bricks_from_vine");
					}
					stoneStonecuttingShortcut(name, bricks, base);
				}
				// mossy deepslate
				shapeless(RecipeCategory.BUILDING_BLOCKS, getItem("mossy_deepslate_bricks")).requires(Items.DEEPSLATE_BRICKS).requires(Items.MOSS_BLOCK).unlockedBy(getHasName(Items.DEEPSLATE_BRICKS), has(Items.DEEPSLATE_BRICKS)).save(configuredOutput(List.of("mossy_deepslate_bricks")), "mossy_deepslate_bricks_from_moss");
				shapeless(RecipeCategory.BUILDING_BLOCKS, getItem("mossy_deepslate_bricks")).requires(Items.DEEPSLATE_BRICKS).requires(Items.VINE).unlockedBy(getHasName(Items.DEEPSLATE_BRICKS), has(Items.DEEPSLATE_BRICKS)).save(configuredOutput(List.of("mossy_deepslate_bricks")), "mossy_deepslate_bricks_from_vine");
				// mossy tuff
				shapeless(RecipeCategory.BUILDING_BLOCKS, getItem("mossy_tuff_bricks")).requires(Items.TUFF_BRICKS).requires(Items.MOSS_BLOCK).unlockedBy(getHasName(Items.TUFF_BRICKS), has(Items.TUFF_BRICKS)).save(configuredOutput(List.of("mossy_tuff_bricks")), "mossy_tuff_bricks_from_moss");
				shapeless(RecipeCategory.BUILDING_BLOCKS, getItem("mossy_tuff_bricks")).requires(Items.TUFF_BRICKS).requires(Items.VINE).unlockedBy(getHasName(Items.TUFF_BRICKS), has(Items.TUFF_BRICKS)).save(configuredOutput(List.of("mossy_tuff_bricks")), "mossy_tuff_bricks_from_vine");
				// shortcuts
				twoByTwoPacker(RecipeCategory.BUILDING_BLOCKS, getItem("mossy_cobblestone_bricks"), Items.MOSSY_COBBLESTONE, 4, List.of("cobblestone_bricks"));
				stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, getItem("cobbled_deepslate_bricks"), Items.DEEPSLATE, 1, List.of("cobbled_deepslate_bricks"));
				stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, getItem("cobblestone_bricks"), Items.STONE, 1, List.of("cobblestone_bricks"));
				stoneStonecuttingShortcut("smooth_stone", getItem("smooth_stone_bricks"), Items.STONE);
				stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, getItem("smooth_stone_stairs"), Items.STONE, 1, List.of("smooth_stone_stairs"));

				WAXABLES.forEach((rawId, waxedId)->{
					Item waxedBlock = getItemOrVanilla(waxedId);
					Item rawBlock = getItem(rawId);
					shapeless(RecipeCategory.BUILDING_BLOCKS, (ItemLike) waxedBlock)
							.requires(rawBlock).requires(Items.HONEYCOMB)
							.unlockedBy(getHasName(rawBlock), has(rawBlock))
							.save(output, getConversionRecipeName(waxedBlock, Items.HONEYCOMB));
				});

				for (ResourceBlockSet resourceBlockSet : PyriteDataGeneratorUtil.getResourceBlockSets()) {
					var id = ModHelpers.findVanillaBlockID(resourceBlockSet.block());
					var requiredOptions = getRequiredOptions(Pyrite.of(id));
					Block baseBlock = resourceBlockSet.block();
					var cutBlock = resourceBlockSet.cutBlocks().block();
					if (!cutBlock.isVanilla()) {
						// cut
						cut(RecipeCategory.BUILDING_BLOCKS, cutBlock, baseBlock, requiredOptions);
						stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, cutBlock, baseBlock, 4, requiredOptions);
						// cut slab
						ItemLikeEntry<Block> slab = resourceBlockSet.cutBlocks().slab();
						slab(slab, cutBlock, requiredOptions);
						stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, slab, cutBlock, 2, requiredOptions);
						stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, slab, baseBlock, 8, requiredOptions);
						// cut stairs
						ItemLikeEntry<Block> stairs = resourceBlockSet.cutBlocks().stairs();
						stairs(stairs, cutBlock, requiredOptions);
						stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, stairs, cutBlock, 1, requiredOptions);
						stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, stairs, baseBlock, 4, requiredOptions);
					}
					// cut wall
					ItemLikeEntry<Block> wall = resourceBlockSet.cutBlocks().wall();
					wall(wall, cutBlock, requiredOptions);
					stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, wall, cutBlock, 1, requiredOptions);
//					stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, wall, baseBlock, 4, requiredOptions); FIXME
					// cut wall gate
					ItemLikeEntry<Block> wallGate = resourceBlockSet.cutBlocks().wallGate();
					wallGate(wallGate, cutBlock, wall, requiredOptions);
					stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, wallGate, cutBlock, 1, requiredOptions);
//					stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, wallGate, baseBlock, 4, requiredOptions); FIXME
					// smooth blocks
					var smoothBlock = resourceBlockSet.smoothBlocks().block();
					if (!smoothBlock.isVanilla()) {
						// smooth
						smeltingResultFromBase(smoothBlock, baseBlock, requiredOptions);
						stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, smoothBlock, baseBlock, 8, requiredOptions);
						// smooth slab
						ItemLikeEntry<Block> slab = resourceBlockSet.smoothBlocks().slab();
						slab(slab, smoothBlock, requiredOptions);
						stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, slab, smoothBlock, 2, requiredOptions);
						stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, slab, baseBlock, 8, requiredOptions);
						// smooth stairs
						ItemLikeEntry<Block> stairs = resourceBlockSet.smoothBlocks().stairs();
						stairs(stairs, smoothBlock, requiredOptions);
						stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, stairs, smoothBlock, 1, requiredOptions);
						stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, stairs, baseBlock, 4, requiredOptions);
					}
					// smooth wall
					ItemLikeEntry<Block> smoothWall = resourceBlockSet.smoothBlocks().wall();
					wall(smoothWall, smoothBlock, requiredOptions);
					stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, smoothWall, smoothBlock, 1, requiredOptions);
					stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, smoothWall, baseBlock, 4, requiredOptions);
					// smooth wall gate
					ItemLikeEntry<Block> smoothWallGate = resourceBlockSet.smoothBlocks().wallGate();
					wallGate(smoothWallGate, smoothBlock, smoothWall, requiredOptions);
					stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, smoothWallGate, smoothBlock, 1, requiredOptions);
					stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, smoothWallGate, baseBlock, 4, requiredOptions);
					var brickBlockId = "%s_brick".formatted(id.replace("_block", ""));
					BuiltInRegistries.ITEM.getHolder(ResourceKey.create(Registries.ITEM, Pyrite.of(brickBlockId + "s"))).map(Holder.Reference::value).ifPresent((brickBlock) -> {
						// brick
						twoByTwoPacker(RecipeCategory.BUILDING_BLOCKS, brickBlock, cutBlock, 4, requiredOptions);
						stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, brickBlock, baseBlock, 8, requiredOptions);
					});

					// chiseled
					if (!resourceBlockSet.chiseled().isVanilla())
						stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, resourceBlockSet.chiseled(), baseBlock, 1, requiredOptions);

					// pillar
					if (!resourceBlockSet.pillar().isVanilla())
						stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, resourceBlockSet.pillar(), baseBlock, 1, requiredOptions);

					// button
					var buttonId = resourceBlockSet.button();
					//~ if >26.1 'ItemTags.BUTTONS' -> 'BlockItemTags.BUTTONS.item()' {
					shapeless(RecipeCategory.REDSTONE, resourceBlockSet.button()).group("button").requires(baseBlock).requires(ItemTags.BUTTONS).unlockedBy(getHasName(baseBlock), has(baseBlock)).save(configuredOutput(requiredOptions));
					//~}
					// door
					var door = resourceBlockSet.door();
					if (!door.isVanilla()) {
						doorBuilder(door, Ingredient.of(baseBlock)).unlockedBy(getHasName(baseBlock), has(baseBlock)).save(configuredOutput(requiredOptions));
					};
					// trapdoor
					var trapdoor = resourceBlockSet.trapdoor();
					if (!trapdoor.isVanilla()) {
						trapdoorBuilder(trapdoor, Ingredient.of(baseBlock)).unlockedBy(getHasName(baseBlock), has(baseBlock)).save(configuredOutput(requiredOptions));
					};
					// pressure plate
					var pressurePlate = resourceBlockSet.pressurePlate();
					if (!pressurePlate.isVanilla()) {
						pressurePlateBuilder(RecipeCategory.REDSTONE, pressurePlate, Ingredient.of(baseBlock)).unlockedBy(getHasName(baseBlock), has(baseBlock)).save(configuredOutput(requiredOptions));
					};
					var bars = resourceBlockSet.bars();
					System.out.println(resourceBlockSet.bars());
					if (!bars.asItem().equals(Items.IRON_BARS) && !bars.getPath().equals("copper_bars")) {
						shaped(RecipeCategory.DECORATIONS, bars, 32)
								.define('C', cutBlock)
								.pattern("CC")
								.pattern("CC")
								.unlockedBy(getHasName(cutBlock), has(cutBlock)).save(configuredOutput(requiredOptions));
					};
				}

				Item baseFramedGlass = PyriteBlocks.FRAMED_GLASS.asItem();
				Item glowstoneLamp = getItem(Pyrite.of("glowstone_lamp"));
				List<TagKey<Item>> pyriteDyes = ModLists.PYRITE_DYES.stream().map(s->CommonUtils.itemTag("c", "dyes/"+s)).toList();


				colorItemWithDye(WOOL_SETS.stream().map(c->c.dyeTag()).toList(), WOOL_SETS.stream().map(c->c.slab().asItem()).toList(), "wool_slab", RecipeCategory.BUILDING_BLOCKS, List.of("wool_stairs_and_slabs"));
				colorItemWithDye(WOOL_SETS.stream().map(c->c.dyeTag()).toList(), WOOL_SETS.stream().map(c->c.stairs().asItem()).toList(), "wool_stairs", RecipeCategory.BUILDING_BLOCKS, List.of("wool_stairs_and_slabs"));
				colorItemWithDye(WOOL_SETS.stream().map(c->c.dyeTag()).toList(), WOOL_SETS.stream().map(c->c.base().orElse(Pyrite.entryOf(Blocks.AIR)).asItem()).toList(), "wool", RecipeCategory.BUILDING_BLOCKS, List.of("oddities"));
				colorItemWithDye(WOOL_SETS.stream().map(c->c.dyeTag()).toList(), WOOL_SETS.stream().map(c->c.carpet().orElse(Pyrite.entryOf(Blocks.AIR)).asItem()).toList(), "wool_carpet", RecipeCategory.BUILDING_BLOCKS, List.of("oddities"));

				for (String dye : ModLists.DYES) {
					var dyeTag = TagKey.create(Registries.ITEM, CommonUtils.id("c", "dyes/"+dye));
					Ingredient dyeIngredient = ingredientOf(dyeTag);
					List<String> requiredOptions = new ArrayList<>();
					if (ModLists.PYRITE_DYES.contains(dye)) {
						requiredOptions.add("oddities");
					}
					ResourceLocation torchId = Pyrite.of(dye + "_torch");
					shapeless(RecipeCategory.DECORATIONS, getItem(torchId)).group("torch").requires(dyeTag).requires(Items.TORCH).unlockedBy(getItemName(Items.TORCH), has(Items.TORCH)).save(configuredOutput(requiredOptions, "torches"));
					ResourceLocation torchLeverId = Pyrite.of(dye + "_torch_lever");
					shapeless(RecipeCategory.REDSTONE, getItem(torchLeverId)).group("torch_lever").requires(getItem(torchId)).requires(Items.LEVER).unlockedBy(getItemName(Items.TORCH), has(Items.TORCH)).save(configuredOutput(requiredOptions, "torch_levers", "torches"));
					// wool
					//? if =26.1 {
					/*var wool = getItemOrVanilla((dye + "_wool"));
					var woolOptions = new ArrayList<>(requiredOptions);
					woolOptions.add("wool_stairs_and_slabs");
					Item woolSlab = getItem(Pyrite.of(dye + "_wool_slab"));
					slab(woolSlab, wool, woolOptions);
					Item woolStairs = getItem(Pyrite.of(dye + "_wool_stairs"));
					stairs(woolStairs, wool, woolOptions);
					// concrete
					var concrete = getItemOrVanilla(dye + "_concrete");
					var concreteOptions = new ArrayList<>(requiredOptions);
					concreteOptions.add("concrete_stairs_and_slabs");
					Item concreteSlab = getItem(Pyrite.of(dye + "_concrete_slab"));
					slab(concreteSlab, concrete, concreteOptions);
					stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, concreteSlab, concrete, 2, concreteOptions);
					Item concreteStairs = getItem(Pyrite.of(dye + "_concrete_stairs"));
					stairs(concreteStairs, concrete, concreteOptions);
					stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, concreteStairs, concrete, 1, concreteOptions);
					*///?}
					// framed glass
					var framedGlassOptions = new ArrayList<>(requiredOptions);
					framedGlassOptions.add("framed_glass");
					Item dyedFramedGlass = getItem(Pyrite.of(dye + "_framed_glass"));
					coloredBaseBlockFromBaseBlockAndDye(dyedFramedGlass, dyeIngredient, baseFramedGlass, framedGlassOptions, "framed_glass");
					paneFromGlass(getItem(dye+"_framed_glass_pane"), dyedFramedGlass, framedGlassOptions);
					// terracotta bricks
					var terracottaOptions = new ArrayList<>(requiredOptions);
					terracottaOptions.add("terracotta_bricks");
					Item terracotta = getItemOrVanilla(dye + "_terracotta");
					Item terracottaBricks = getItem(dye + "_terracotta_bricks");
					coloredBaseBlockFromBaseBlockAndDye(terracottaBricks, dyeIngredient, getItem("terracotta_bricks"), terracottaOptions, "terracotta_bricks");
					bricksBuilder(RecipeCategory.BUILDING_BLOCKS, terracottaBricks, Ingredient.of(terracotta)).unlockedBy(getHasName(terracotta), has(terracotta)).save(configuredOutput(terracottaOptions), dye+"_terracotta_bricks_from_terracotta");
					stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, terracottaBricks, terracotta, terracottaOptions);
					// dyed lamps
					var dyedLampOptions = new ArrayList<>(requiredOptions);
					dyedLampOptions.add("lamps");
					Item dyedLamp = getItem(Pyrite.of(dye + "_lamp"));
					coloredBaseBlockFromBaseBlockAndDye(dyedLamp, dyeIngredient, glowstoneLamp, dyedLampOptions, "lamps");
					// dyed bricks
					var brickOptions = new ArrayList<>(requiredOptions);
					brickOptions.add("dyed_bricks");
					coloredBaseBlockFromBaseBlockAndDye(getItem(dye + "_bricks"), dyeIngredient, getItemOrVanilla("bricks"), brickOptions, "dyed_bricks");
				}
				// terracotta
				Item terracotta = getItemOrVanilla("terracotta");
				Item terracottaBricks = getItem("terracotta_bricks");
				bricksBuilder(RecipeCategory.BUILDING_BLOCKS, terracottaBricks, Ingredient.of(terracotta)).unlockedBy(getHasName(terracotta), has(terracotta)).save(configuredOutput(List.of("terracotta_bricks")));
				stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, terracottaBricks, terracotta, List.of("terracotta_bricks"));
				// torch lever
				shapeless(RecipeCategory.REDSTONE, getItem(Pyrite.of("torch_lever"))).group("torch_lever").requires(Items.TORCH).requires(Items.LEVER).unlockedBy(getItemName(Items.TORCH), has(Items.TORCH)).save(configuredOutput(List.of("torch_levers")));
				shapeless(RecipeCategory.REDSTONE, getItem(Pyrite.of("redstone_torch_lever"))).group("torch_lever").requires(Items.REDSTONE_TORCH).requires(Items.LEVER).unlockedBy(getItemName(Items.REDSTONE_TORCH), has(Items.REDSTONE_TORCH)).save(configuredOutput(List.of("torch_levers")));
				shapeless(RecipeCategory.REDSTONE, getItem(Pyrite.of("soul_torch_lever"))).group("torch_lever").requires(Items.SOUL_TORCH).requires(Items.LEVER).unlockedBy(getItemName(Items.SOUL_TORCH), has(Items.SOUL_TORCH)).save(configuredOutput(List.of("torch_levers")));
				shapeless(RecipeCategory.REDSTONE, getItem(Pyrite.of("copper_torch_lever"))).group("torch_lever").requires(ModBlocks.COPPER_TORCH.getFirst().get()).requires(Items.LEVER).unlockedBy(getItemName(ModBlocks.COPPER_TORCH.getFirst().get()), has(ModBlocks.COPPER_TORCH.getFirst().get())).save(configuredOutput(List.of("torch_levers")));
				// framed glass
				shaped(RecipeCategory.BUILDING_BLOCKS, baseFramedGlass)
						.group("framed_glass")
						.pattern("X#X")
						.pattern("#X#")
						.pattern("X#X")
						.define('#', Items.GLASS)
						.define('X', Items.IRON_NUGGET)
						.unlockedBy(getItemName(Items.IRON_INGOT), has(Items.IRON_INGOT))
						.save(configuredOutput(List.of("framed_glass")));
				paneFromGlass(getItem("framed_glass_pane"), baseFramedGlass, List.of("framed_glass"));
				// lamps
				shaped(RecipeCategory.BUILDING_BLOCKS, glowstoneLamp, 4)
						.group("framed_glass")
						.pattern("X#X")
						.pattern("#X#")
						.pattern("X#X")
						.define('#', Items.GLOWSTONE)
						.define('X', Items.IRON_NUGGET)
						.unlockedBy(getItemName(Items.IRON_INGOT), has(Items.IRON_INGOT))
						.save(configuredOutput(List.of("lamps")));

				for (ItemLikeEntry<Block> entry : BlockCreator.BLOCKS) {
					ResourceLocation blockId = entry.id();
					List<String> requiredOptions = getRequiredOptions(blockId);
					if (entry.value() instanceof ModCraftingTable) {
						Item planks = getItemOrVanilla(blockId.withPath(p -> p.replace("crafting_table", "planks")));
						craftingTable(entry, planks, requiredOptions);
					} else if (entry.value() instanceof LadderBlock) {
						var ladderOptions = new ArrayList<>(requiredOptions);
						ladderOptions.add("ladders");
						Item planks = getItemOrVanilla(blockId.withPath(p -> p.replace("ladder", "planks")));
						shaped(RecipeCategory.DECORATIONS, entry.asItem(), 3)
								.group("ladder")
								.define('#', planks)
								.define('S', ConventionalItemTags.WOODEN_RODS)
								.pattern("S S")
								.pattern("S#S")
								.pattern("S S")
								.unlockedBy(getItemName(planks), has(planks))
								.save(configuredOutput(ladderOptions));
					} else if (entry.id().getPath().contains("_planks")) {
						if (entry.id().getPath().contains("azalea")) {
							planksFromLogs(entry.value(), PyriteBlockItemTags.AZALEA_LOGS.item(), 4, requiredOptions);
						} else if (entry.id().getPath().contains("red_mushroom")) {
							planksFromLogs(entry.value(), getItem(Pyrite.of("red_mushroom_stem")), 4, requiredOptions);
						}else if (entry.id().getPath().contains("brown_mushroom")) {
							planksFromLogs(entry.value(), getItem(Pyrite.of("brown_mushroom_stem")), 4, requiredOptions);
						} else {
							Ingredient dye = getDyeTag(blockId.withPath(p -> p.replace("_stained_planks", "")));
							shaped(RecipeCategory.BUILDING_BLOCKS, entry.value(), 8)
									.define('#', ItemTags.PLANKS)
									.define('X', dye)
									.pattern("###")
									.pattern("#X#")
									.pattern("###")
									.group("planks")
									.unlockedBy("has_base", has(getItem(ResourceLocation.withDefaultNamespace("oak_planks"))))
									.save(configuredOutput(requiredOptions));
						}
					} else if (entry.id().getPath().contains("_wood")) {
						woodFromLogs(entry.value(), getItem(Pyrite.of(entry.getPath().replace("wood", "log"))), requiredOptions);
					}
				}
			}

			private void smeltingResultFromBase(ItemLike result, ItemLike base, List<String> requiredOptions) {
				SimpleCookingRecipeBuilder.smelting(Ingredient.of(base), RecipeCategory.BUILDING_BLOCKS, result, 0.1F, 200).unlockedBy(getHasName(base), has(base)).save(configuredOutput(requiredOptions));
			}

			private void smeltingResultFromBase(ItemLike result, ItemLike base, String... requiredOptions) {
				SimpleCookingRecipeBuilder.smelting(Ingredient.of(base), RecipeCategory.BUILDING_BLOCKS, result, 0.1F, 200).unlockedBy(getHasName(base), has(base)).save(configuredOutput(requiredOptions));
			}

			private void stoneStonecuttingShortcut(String name, ItemLike bricks, Item stone) {
				var options = List.of(name+"_bricks");
				stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, bricks, stone, options);
				stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, getItem(name +"_brick_stairs"), stone, options);
				stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, getItem(name +"_brick_slab"), stone, 2, options);
				stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, getItem(name +"_brick_wall"), stone, options);
				stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, getItem(name +"_brick_wall_gate"), stone, List.of(name+"_bricks", "wall_gates"));
			}

			private void addAll(List<String> requiredOptions, List<String> requiredOptions1) {
				for (String s : requiredOptions1) {
					if (!requiredOptions.contains(s)) {
						requiredOptions.add(s);
					}
				}
			}

			private void craftingTable(ItemLike entry, ItemLike planks, List<String> requiredOptions) {
				shaped(RecipeCategory.DECORATIONS, entry.asItem())
						.group("crafting_table")
						.define('#', planks)
						.pattern("##")
						.pattern("##")
						.unlockedBy("unlock_right_away", PlayerTrigger.TriggerInstance.tick())
						.showNotification(false)
						.save(configuredOutput(requiredOptions));
			}

			public void colorItemWithDye(final List<TagKey<Item>> dyes, final List<Item> items, final String groupName, final RecipeCategory category, List<String> requiredOptions) {
				colorWithDye(dyes, items, (Item)null, groupName, category, requiredOptions);
			}

			public void colorWithDye(final List<TagKey<Item>> dyes, final List<Item> dyedItems, final @Nullable Item uncoloredItem, final String groupName, final RecipeCategory category, List<String> requiredOptions) {
				for(int dyeIndex = 0; dyeIndex < dyes.size(); ++dyeIndex) {
					TagKey<Item> dye = dyes.get(dyeIndex);
					Item dyedItem = (Item)dyedItems.get(dyeIndex);
					Stream<Item> sourceItems = dyedItems.stream().filter((b) -> !b.equals(dyedItem)).filter(b->!b.equals(Items.AIR));
					if (uncoloredItem != null) {
						sourceItems = Stream.concat(sourceItems, Stream.of(uncoloredItem));
					}

					if (dyedItem != Items.AIR)
						shapeless(category, (ItemLike)dyedItem).requires(dye).requires(Ingredient.of(sourceItems.toList().toArray(new Item[0]))).group(groupName).unlockedBy("has_needed_dye", has(dye)).save(configuredOutput(requiredOptions), "dye_" + getItemName(dyedItem));
				}

			}

			private Optional<Item> getOptionalItem(String doorId) {
                return BuiltInRegistries.ITEM.getHolder(ResourceKey.create(Registries.ITEM, Pyrite.of(doorId))).map(Holder::value);
            }

			public void carpet(final ItemLike result, final ItemLike sourceItem, List<String> requiredOptions) {
				shaped(RecipeCategory.DECORATIONS, result, 3)
						.define('#', sourceItem)
						.pattern("##")
						.group("carpet")
						.unlockedBy(getHasName(sourceItem), has(sourceItem))
						.save(configuredOutput(requiredOptions));
			}

			public void slab(final ItemLike result, final ItemLike base, List<String> requiredOptions) {
				slabBuilder(RecipeCategory.BUILDING_BLOCKS, result, Ingredient.of(base)).unlockedBy(getHasName(base), has(base)).unlockedBy(getHasName(base), has(base)).save(configuredOutput(requiredOptions));
			}

			public void stairs(final ItemLike result, final ItemLike base, List<String> requiredOptions) {
				shaped(RecipeCategory.BUILDING_BLOCKS, result, 4).define('#', base).pattern("#  ").pattern("## ").pattern("###").unlockedBy(getHasName(base), has(base)).save(configuredOutput(requiredOptions));
			}

			public void wall(final ItemLike result, final ItemLike base, List<String> requiredOptions) {
				wallBuilder(RecipeCategory.BUILDING_BLOCKS, result, Ingredient.of(base)).unlockedBy(getHasName(base), has(base)).save(configuredOutput(requiredOptions));
			}

			public void wallGate(final ItemLike result, final ItemLike base, final ItemLike wall, List<String> requiredOptions) {
				shaped(RecipeCategory.REDSTONE, result, 6)
						.define('#', wall)
						.define('W', base)
						.pattern("#W#")
						.pattern("#W#").unlockedBy(getItemName(base), has(base)).save(configuredOutput(requiredOptions));
			}

			public void shelf(final ItemLike result, final ItemLike planks, List<String> requiredOptions) {
				shaped(RecipeCategory.DECORATIONS, result, 2)
						.define('#', planks)
						.pattern("###")
						.pattern("   ")
						.pattern("###")
						.group("shelf")
						.unlockedBy(getHasName(planks), has(planks))
						.save(configuredOutput(requiredOptions));
			}

			public void chest(final ItemLike result, final ItemLike planks, List<String> requiredOptions) {
				shaped(RecipeCategory.DECORATIONS, result, 1)
						.define('#', planks)
						.pattern("###")
						.pattern("# #")
						.pattern("###")
						.group("chest")
						.unlockedBy(getHasName(planks), has(planks))
						.save(withConditions(configuredOutput(requiredOptions), new AllModsLoadedResourceCondition(List.of("lolmcv"))));
			}

			public void cabinet(final ItemLike result, final ItemLike slab, ItemLikeEntry<Block> trapdoor, List<String> requiredOptions) {
				shaped(RecipeCategory.MISC, result, 1)
						.define('D', trapdoor)
						.define('_', slab)
						.pattern("___")
						.pattern("D D")
						.pattern("___")
						.group("fd_cabinet")
						.unlockedBy(getHasName(slab), has(slab))
						.save(withConditions(configuredOutput(requiredOptions), new AllModsLoadedResourceCondition(List.of("farmersdelight"))));
			}

			/// @return `c:dyes/${path}`
			private Ingredient getDyeTag(ResourceLocation path) {
                return ingredientOf(CommonUtils.itemTag("c", "dyes/"+path.getPath()));
            }

			public void planksFromLogs(final ItemLike result, final TagKey<Item> logs, final int count, List<String> requiredOptions) {
				shapeless(RecipeCategory.BUILDING_BLOCKS, result, count).requires(logs).group("planks").unlockedBy("has_logs", has(logs)).save(configuredOutput(requiredOptions));
			}

			public void planksFromLogs(final ItemLike result, final Item logs, final int count, List<String> requiredOptions) {
				shapeless(RecipeCategory.BUILDING_BLOCKS, result, count).requires(logs).group("planks").unlockedBy("has_logs", has(logs)).save(configuredOutput(requiredOptions));
			}

			public void woodFromLogs(final ItemLike result, final ItemLike log, List<String> requiredOptions) {
				shaped(RecipeCategory.BUILDING_BLOCKS, result, 3).define('#', log).pattern("##").pattern("##").group("bark").unlockedBy("has_log", has(log)).save(configuredOutput(requiredOptions));
			}

			private Ingredient ingredientOf(TagKey<Item> planks) {
                return Ingredient.of(planks);
            }

			public void coloredBaseBlockFromBaseBlockAndDye(final ItemLike result, final Ingredient dye, ItemLike baseBlock, List<String> requiredOptions, String group) {
				shaped(RecipeCategory.BUILDING_BLOCKS, result, 8)
						.define('#', baseBlock)
						.define('X', dye)
						.pattern("###")
						.pattern("#X#")
						.pattern("###")
						.group(group)
						.unlockedBy("has_base", has(getItem(ResourceLocation.withDefaultNamespace("oak_planks"))))
						.save(configuredOutput(requiredOptions));
			}

			public void paneFromGlass(final ItemLike result, final ItemLike glass, List<String> requiredOptions) {
				shaped(RecipeCategory.DECORATIONS, result, 16)
						.define('#', glass)
						.pattern("###")
						.pattern("###")
						.group("glass_pane")
						.unlockedBy("has_glass", has(glass))
						.save(configuredOutput(requiredOptions));
			}

			private RecipeBuilder bricksBuilder(final RecipeCategory category, final ItemLike result, final Ingredient base) {
				return shaped(category, result, 4).define('#', base).pattern("##").pattern("##");
			}


			private Item getItem(ResourceLocation id) {
                return BuiltInRegistries.ITEM.getHolderOrThrow(ResourceKey.create(Registries.ITEM, id)).value();
            }

			private Item getItem(String id) {
				return BuiltInRegistries.ITEM.getHolderOrThrow(ResourceKey.create(Registries.ITEM, Pyrite.of(id))).value();
			}

			private Item getItemOrVanilla(String id) {
				ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Pyrite.of(id));
				if (BuiltInRegistries.ITEM.getHolder(key).isPresent()) {
					return BuiltInRegistries.ITEM.getHolderOrThrow(key).value();
				} else {
					return BuiltInRegistries.ITEM.getHolderOrThrow(ResourceKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace(id))).value();
				}
			}

			private Item getItemOrVanilla(ResourceLocation id) {
				return getItemOrVanilla(id.getPath());
			}

			private boolean is(Holder<Block> holder, BlockItemTagId planks) {
                return holder.is(planks.block());
            }

			public void boat(final ItemLike result, final ItemLike planks, List<String> requiredOptions) {
				shaped(RecipeCategory.TRANSPORTATION, result)
						.define('#', planks)
						.pattern("# #")
						.pattern("###")
						.group("boat")
						.unlockedBy("in_water", insideOf(Blocks.WATER))
						.save(configuredOutput(requiredOptions));
			}

			public void chestBoat(final ItemLike chestBoat, final ItemLike boat, List<String> requiredOptions) {
				shapeless(RecipeCategory.TRANSPORTATION, chestBoat)
						.requires(ConventionalItemTags.WOODEN_CHESTS)
						.requires(boat)
						.group("chest_boat")
						.unlockedBy("has_boat", has(ItemTags.BOATS))
						.save(configuredOutput(requiredOptions));
			}

			private RecipeOutput configuredOutput(ResourceLocation id) {
				List<String> requiredOptions = getRequiredOptions(id);
				return withConditions(configuredOutput(requiredOptions));
			}

			private RecipeOutput configuredOutput(String... requiredOptions) {
				return withConditions(output, PyriteResourceConditions.config(requiredOptions));
			}

			private RecipeOutput configuredOutput(List<String> requiredOptions, String... additionalOptionsArray) {
				var options = new ArrayList<>(requiredOptions);
				options.addAll(Arrays.stream(additionalOptionsArray).toList());
				if (options.isEmpty()) return output;
				return withConditions(output, PyriteResourceConditions.config(options));
			}

			public final void fenceGate(final ItemLike result, final Ingredient planks, final Ingredient stick, List<String> requiredOptions) {
				shaped(RecipeCategory.REDSTONE, result).define('#', stick).define('W', planks).pattern("#W#").pattern("#W#").unlockedBy(getHasName(Items.NETHER_BRICK), has(Items.NETHER_BRICK)).save(configuredOutput(requiredOptions));
			}

			public final void sign(final ItemLike result, final ItemLike planks, List<String> requiredOptions) {
				shaped(RecipeCategory.DECORATIONS, result, 3).group("sign").define('#', planks).define('X', Items.STICK).pattern("###").pattern("###").pattern(" X ").unlockedBy("has_planks", has(planks)).save(configuredOutput(requiredOptions));
			}

			public void hangingSign(final ItemLike result, final ItemLike planks, List<String> requiredOptions) {
				shaped(RecipeCategory.DECORATIONS, result, 6).group("hanging_sign").define('#', planks).define('X', Items.CHAIN).pattern("X X").pattern("###").pattern("###").unlockedBy("has_stripped_logs", has(planks)).save(configuredOutput(requiredOptions));
			}

			public void twoByTwoPacker(final RecipeCategory category, final ItemLike result, final ItemLike ingredient, List<String> requiredOptions) {
				twoByTwoPacker(category, result, ingredient, 1, requiredOptions);
			}

			public void twoByTwoPacker(final RecipeCategory category, final ItemLike result, final ItemLike ingredient, int count, List<String> requiredOptions) {
				shaped(category, result, count)
						.define('#', ingredient)
						.pattern("##")
						.pattern("##")
						.unlockedBy(getHasName(ingredient), has(ingredient))
						.save(configuredOutput(requiredOptions));
			}

			public void stonecutterResultFromBase(final RecipeCategory category, final ItemLike result, final ItemLike base, List<String> requiredOptions) {
				stonecutterResultFromBase(category, result, base, 1, requiredOptions);
			}

			public void stonecutterResultFromBase(final RecipeCategory category, final ItemLike result, final ItemLike base, final int count, List<String> requiredOptions) {
				SingleItemRecipeBuilder.stonecutting(Ingredient.of(base), category, result, count)
						.unlockedBy(getHasName(base), has(base))
						.save(configuredOutput(requiredOptions), getConversionRecipeName(result, base) + "_stonecutting");
			}

			public void cut(final RecipeCategory category, final ItemLike result, final ItemLike base, List<String> requiredOptions) {
				cutBuilder(category, result, Ingredient.of(base)).unlockedBy(getHasName(base), has(base)).save(configuredOutput(requiredOptions));
			}

	@Override
	public String getName() {
		return "Recipes";
	}
}
//?}