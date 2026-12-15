package cc.cassian.pyrite.registry;

import cc.cassian.asphodel.Platform;
import cc.cassian.asphodel.util.ItemLikeEntry;
import cc.cassian.pyrite.PyritePlatform;
import cc.cassian.pyrite.Pyrite;
import cc.cassian.pyrite.blocks.*;
import cc.cassian.pyrite.compat.*;
import cc.cassian.pyrite.entity.ModEntities;
import cc.cassian.pyrite.item.ModSignItem;
import cc.cassian.pyrite.item.PyriteBoatItem;
import cc.cassian.pyrite.util.ModHelpers;
import cc.cassian.pyrite.util.ModLists;
import cc.cassian.pyrite.util.sets.TurfSet;
import cc.cassian.pyrite.util.sets.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
//~ if >26.1 'BlockEntityType' -> 'BlockEntityTypes' {
import net.minecraft.world.level.block.entity.BlockEntityType;
//~}
//? if >=26.4 {
/*import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
*///?}
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.function.Function;

//? fabric
import static cc.cassian.pyrite.fabric.PyriteFabric.FUEL_BLOCKS;
import static cc.cassian.pyrite.util.ModHelpers.*;
import static cc.cassian.pyrite.util.ModLists.*;

public class BlockCreator {
    // All blocks and their IDs.
    public static final ArrayList<ItemLikeEntry<Block>> BLOCKS = new ArrayList<>();
    // All blocks without block items and their IDs.
    public static final ArrayList<ItemLikeEntry<Block>> ITEMLESS_BLOCKS = new ArrayList<>();
    // All items and their IDs.
    public static final LinkedHashMap<String, Item> ITEMS = new LinkedHashMap<>();
    public static final ArrayList<BrickSet> BRICK_SETS = new ArrayList<>();
    public static final ArrayList<WoodSet> WOOD_SETS = new ArrayList<>();
    public static final ArrayList<TurfSet> TURF_SETS = new ArrayList<>();
    public static final ArrayList<ResourceBlockSet> RESOURCE_BLOCK_SETS = new ArrayList<>();
    public static final ArrayList<ColoredSet> WOOL_SETS = new ArrayList<>();

    /**
     * This registers a basic item with no additional settings - primarily used for Dye.
     */
    public static void registerPyriteItem(String itemID) {
        var item = new Item(newItemSettings(itemID));
        ITEMS.put(itemID, item);
        PyriteItemGroups.DYES.add(Pyrite.entryOf(itemID, item));
    }

    /**
     * This registers a custom item.
     */
    public static ItemLikeEntry<Item> registerPyriteItem(String itemID, Function<Item.Properties, Item> itemFactory) {
        var item = itemFactory.apply(newItemSettings(itemID));
        ITEMS.put(itemID, item);
        return Pyrite.entryOf(itemID, item);
    }

    public static ItemLikeEntry<Item> addBlockItem(String blockID, Block block) {
        Item.Properties settings = newBlockItemSettings(blockID);
        if (blockID.contains("netherite"))
            settings = settings.fireResistant();
        return Pyrite.entryOf(blockID, new BlockItem(block, settings));
    }

    public static void register() {
        //Register blocks and block items.
        for (ItemLikeEntry<Block> entry : BLOCKS) {
            final Block block = entry.get();
            final String blockID = entry.getPath();
            Registry.register(BuiltInRegistries.BLOCK, Pyrite.of(blockID), block);
            Registry.register(BuiltInRegistries.ITEM, Pyrite.of(blockID), addBlockItem(blockID, block).get());
        }
        //Registers blocks without block items.
        for (ItemLikeEntry<Block> entry : ITEMLESS_BLOCKS) {
            final Block block = entry.value();
            final ResourceKey<Block> blockID = entry.blockKey();
            Registry.register(BuiltInRegistries.BLOCK, blockID, block);
        }
        //Registers items.
        for (Map.Entry<String, Item> entry : ITEMS.entrySet()) {
            final Item item = entry.getValue();
            final String itemID = entry.getKey();
            Registry.register(BuiltInRegistries.ITEM, Pyrite.of(itemID), item);
        }


        for (ItemLikeEntry<Block> entry : PyriteItemGroups.COPPER_BLOCKS) {
            PyritePlatform.INSTANCE.registerOxidizableBlockPair(entry, getItemLikeEntry(entry.getPath().replace("copper", "exposed_copper")));
        }
        for (ItemLikeEntry<Block> entry : PyriteItemGroups.EXPOSED_COPPER_BLOCKS) {
            PyritePlatform.INSTANCE.registerOxidizableBlockPair(entry, getItemLikeEntry(entry.getPath().replace("exposed", "weathered")));
        }
        for (ItemLikeEntry<Block> entry : PyriteItemGroups.WEATHERED_COPPER_BLOCKS) {
            PyritePlatform.INSTANCE.registerOxidizableBlockPair(entry, getItemLikeEntry(entry.getPath().replace("weathered", "oxidized")));
        }

        // Register item group.
        PyriteItemGroups.addItemGroup("pyrite_group", "glowstone_lamp", BLOCKS);
    }

    //~ if >26.1 'BlockEntityType' -> 'BlockEntityTypes' {

    /// Sets the block ID and any other necessary parameters on the block properties, then adds the block to be registered.
    public static ItemLikeEntry<Block> platformRegister(String blockID, String blockType, BlockBehaviour.Properties blockSettings, WoodType woodType, BlockSetType blockSetType, ParticleOptions particle, Block copyBlock, String group, MapColor color) {
        int power = power(blockID);
        Block newBlock = null;
        blockSettings = blockSettings.setId(registryKeyBlock(blockID));
        boolean burnable = !(blockID.contains("crimson") || blockID.contains("warped"));
        newBlock = getBlock(blockID, blockType, blockSettings, woodType, blockSetType, particle, copyBlock, group, newBlock, power, burnable);
        if (newBlock == null)
            return null;
		return register(blockID, blockType, copyBlock, group, newBlock, true);
    }

    public static ItemLikeEntry<Block> platformRegister(String blockID, String blockType, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties blockSettings, Block copyBlock, String group, boolean registerItem) {
		Block newBlock = blockFactory.apply(blockSettings.setId(registryKeyBlock(blockID)));
        return register(blockID, blockType, copyBlock, group, newBlock, registerItem);
    }

    private static Block getBlock(String blockID, String blockType, BlockBehaviour.Properties blockSettings, WoodType woodType, BlockSetType blockSetType, ParticleOptions particle, Block copyBlock, String group, Block newBlock, int power, boolean burnable) {
        switch (blockType.toLowerCase()) {
            case "block", "lamp":
                if (isCopper(blockID)) {
                    newBlock = new WeatheringCopperFullBlock(getOxidizationState(blockID), blockSettings.randomTicks());
                    var waxedBlock = new ModBlock(BlockBehaviour.Properties.ofFullCopy(newBlock).setId(registryKeyBlock("waxed_"+ blockID)));
                    ItemLikeEntry<ModBlock> waxedItemLikeEntry = Pyrite.entryOf("waxed_"+ blockID, waxedBlock);
                    putBlock(waxedItemLikeEntry);
                    PyriteItemGroups.match(waxedItemLikeEntry, copyBlock, "waxed_"+ group);
                    PyritePlatform.INSTANCE.registerWaxableBlockPair(Pyrite.entryOf(blockID, newBlock), waxedItemLikeEntry);
                }
                else
                    newBlock = new ModBlock(blockSettings, power);
                break;
            case "crafting":
                // Register Crafting table.
                if (burnable) {
                    newBlock = new ModCraftingTable(blockSettings.ignitedByLava());
                    //? fabric
                    FUEL_BLOCKS.put(newBlock, 300);
                } else
                    newBlock = new ModCraftingTable(blockSettings);
                break;
            case "shelf":
                // Register Shelf
                newBlock = new ShelfBlock(blockSettings);
                ModHelpers.addSupportedBlock(BlockEntityType.SHELF, newBlock);
                break;
            case "chest":
                if (ModHelpers.generateChests()) {
                    newBlock = new ChestBlock(()->BlockEntityType.CHEST, SoundEvents.CHEST_OPEN, SoundEvents.CHEST_CLOSE, blockSettings);
                    ModHelpers.addSupportedBlock(BlockEntityType.CHEST, newBlock);
                }
                break;
            case "cabinet":
                if (Platform.INSTANCE.isLoaded("farmersdelight")) {
                    newBlock = FarmersDelightCompat.registerCabinet(blockID, blockSettings, group, copyBlock);
                    FarmersDelightCompat.add(newBlock);
                }
                break;
            case "ladder":
                newBlock = new LadderBlock(blockSettings);
                break;
            case "carpet":
                newBlock = new ModCarpet(blockSettings);
                break;
            case "slab":
                if (isCopper(blockID)) {
                    newBlock = new WeatheringCopperSlabBlock(getOxidizationState(blockID), blockSettings);
                    Block waxed = new ModSlab(BlockBehaviour.Properties.ofFullCopy(newBlock).setId(registryKeyBlock("waxed_"+ blockID)));
                    var waxedEntry =  Pyrite.entryOf("waxed_" + blockID, waxed);
                    putBlock(waxedEntry);
                    PyriteItemGroups.match(waxedEntry, copyBlock, "waxed_"+ group);
                    PyritePlatform.INSTANCE.registerWaxableBlockPair(Pyrite.entryOf(blockID, newBlock), waxedEntry);
                } else
                    newBlock = new ModSlab(blockSettings, power);
                break;
            case "stairs":
                if (isCopper(blockID)) {
                    newBlock = new WeatheringCopperStairBlock(getOxidizationState(blockID), copyBlock.defaultBlockState(), blockSettings);
                    var waxed = Pyrite.entryOf("waxed_"+ blockID, new ModStairs(copyBlock.defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(newBlock).setId(registryKeyBlock("waxed_"+ blockID))));
                    putBlock(waxed);
                    PyritePlatform.INSTANCE.registerWaxableBlockPair(Pyrite.entryOf(blockID, newBlock), waxed);
                } else
                    newBlock = new ModStairs(copyBlock.defaultBlockState(), blockSettings);
                break;
            case "wall":
                if (isCopper(blockID)) {
                    // wall
                    newBlock = new OxidizableWallBlock(getOxidizationState(blockID), blockSettings);
                    Block waxed = new ModWall(BlockBehaviour.Properties.ofFullCopy(newBlock).setId(registryKeyBlock("waxed_"+ blockID)));
                    ItemLikeEntry<Block> waxedEntry = Pyrite.entryOf("waxed_" + blockID, waxed);
                    putBlock(waxedEntry);
                    PyriteItemGroups.match(waxedEntry, copyBlock, "waxed_"+ group);
                    PyritePlatform.INSTANCE.registerWaxableBlockPair(Pyrite.entryOf(blockID, newBlock), waxedEntry);
                    // column
                    //? fabric {
                    if (Platform.INSTANCE.isLoaded("columns"))
                        ColumnsCompat.registerCopperColumn(blockID, blockSettings, group, copyBlock);
                    //?}
                } else {
                    newBlock = new ModWall(blockSettings, power);
                    //? fabric {
                    if (Platform.INSTANCE.isLoaded("columns"))
                        ColumnsCompat.registerColumn(blockID.replace("wall", "column"), blockSettings, group, copyBlock);
                    //?}
                }
                break;
            case "fence":
                newBlock = new FenceBlock(blockSettings);
                break;
            case "log":
                if (isCopper(blockID)) {
                    newBlock = new OxidizablePillarBlock(getOxidizationState(blockID), blockSettings);
                    Block waxed = new ModPillar(BlockBehaviour.Properties.ofFullCopy(newBlock).setId(registryKeyBlock("waxed_"+ blockID)));
                    ItemLikeEntry<Block> entry = Pyrite.entryOf("waxed_" + blockID, waxed);
                    putBlock(entry);
                    PyriteItemGroups.match(entry, copyBlock, "waxed_"+ group);
                    PyritePlatform.INSTANCE.registerWaxableBlockPair(Pyrite.entryOf(blockID, newBlock), entry);
                } else
                    newBlock = new ModPillar(blockSettings, power);
                break;
            case "wood":
                newBlock = new ModWood(blockSettings);
                break;
            case "facing":
                newBlock = new ModFacingBlock(blockSettings, power);
                break;
            case "bars", "glass_pane":
                if (isCopper(blockID)) {
                    newBlock = new OxidizableBarsBlock(getOxidizationState(blockID), blockSettings);
                    Block waxed = new ModPane(BlockBehaviour.Properties.ofFullCopy(newBlock).setId(registryKeyBlock("waxed_"+ blockID)));
                    var entry =  Pyrite.entryOf("waxed_" + blockID, waxed);
                    putBlock(entry);
                    PyriteItemGroups.match(entry, copyBlock, "waxed_"+ group);
                    PyritePlatform.INSTANCE.registerWaxableBlockPair(Pyrite.entryOf(blockID, newBlock), entry);
                } else {
                    newBlock = new ModPane(blockSettings, power);
                }
                break;
            case "stained_framed_glass_pane":
                newBlock = new StainedGlassPaneBlock(getDyeColorFromFramedId(blockID), blockSettings);
                break;
            case "glass":
                newBlock = new ModGlass(blockSettings);
                break;
            case "stained_framed_glass":
                newBlock = new StainedFramedGlass(getDyeColorFromFramedId(blockID), blockSettings);
                break;
            case "gravel":
                newBlock = new GravelBlock(blockSettings);
                break;
            case "flower":
                // register flower
                newBlock = new FlowerBlock(MobEffects.NIGHT_VISION, 5, blockSettings);
                // register flower pot
                //? fabric
                final FlowerPotBlock FLOWER_POTTED = new FlowerPotBlock(newBlock, flowerPotProperties(registryKeyBlock("potted_"+ blockID)));
                //? neoforge {
                /*Block finalNewBlock = newBlock;
                final FlowerPotBlock FLOWER_POTTED = new FlowerPotBlock(()-> (FlowerPotBlock) Blocks.FLOWER_POT, () -> finalNewBlock, flowerPotProperties(registryKeyBlock("potted_"+ blockID)));
                *///?}
                ITEMLESS_BLOCKS.add(Pyrite.entryOf("potted_"+ blockID, FLOWER_POTTED));
                PyriteItemGroups.POTTED_FLOWERS.put(blockID, Pyrite.entryOf("potted_"+ blockID, FLOWER_POTTED));
                break;
            case "fence_gate":
                newBlock = new FenceGateBlock(woodType, blockSettings);
                break;
            case "wall_gate":
                if (isCopper(blockID)) {
                    newBlock = new OxidizableWallGateBlock(getOxidizationState(blockID), blockSettings);
                    Block waxed = new WallGateBlock(blockSetType, BlockBehaviour.Properties.ofFullCopy(newBlock).setId(registryKeyBlock("waxed_"+ blockID)));
                    var entry = Pyrite.entryOf("waxed_" + blockID, waxed);
                    putBlock(entry);
                    PyriteItemGroups.match(entry, copyBlock, "waxed_"+ group);
                    PyritePlatform.INSTANCE.registerWaxableBlockPair(Pyrite.entryOf(blockID, newBlock), entry);
                } else
                    newBlock = new WallGateBlock(blockSetType, blockSettings);
                break;
            case "sign":
                //Sign Blocks
                newBlock = new PyriteStandingSignBlock(woodType, blockSettings, blockID);
                ITEMLESS_BLOCKS.add(Pyrite.entryOf(blockID, newBlock));
                //Wall Sign Blocks
                final WallSignBlock WALL_SIGN = new WallSignBlock(woodType, blockSettings.overrideLootTable(newBlock.getLootTable()));
                ITEMLESS_BLOCKS.add(Pyrite.entryOf(blockID.replace("_sign", "_wall_sign"), WALL_SIGN));
                // Register item for signs.
                final Item SIGN_ITEM = new ModSignItem(newBlock, WALL_SIGN, newBlockItemSettings(blockID).stacksTo(16));
                ITEMS.put(blockID, SIGN_ITEM);
                PyriteItemGroups.SIGNS.add(PyriteItemGroups.SIGNS.size(), Pyrite.entryOf(blockID, SIGN_ITEM));
                ModHelpers.addSupportedBlock(BlockEntityType.SIGN, newBlock);
                ModHelpers.addSupportedBlock(BlockEntityType.SIGN, WALL_SIGN);
                break;
            case "hanging_sign":
                //Sign Blocks
                newBlock = new CeilingHangingSignBlock(woodType, blockSettings);
                ITEMLESS_BLOCKS.add(Pyrite.entryOf(blockID, newBlock));
                //Wall Sign Blocks
                final WallHangingSignBlock HANGING_WALL_SIGN = new WallHangingSignBlock(woodType, blockSettings.overrideLootTable(newBlock.getLootTable()));
                ITEMLESS_BLOCKS.add(Pyrite.entryOf(blockID.replace("_sign", "_wall_sign"), HANGING_WALL_SIGN));
                // Register item for signs.
                final Item HANGING_SIGN_ITEM = new HangingSignItem(newBlock, HANGING_WALL_SIGN, newBlockItemSettings(blockID).stacksTo(16));
                ITEMS.put(blockID, HANGING_SIGN_ITEM);
                PyriteItemGroups.SIGNS.add(Pyrite.entryOf(blockID, HANGING_SIGN_ITEM));
                ModHelpers.addSupportedBlock(BlockEntityType.HANGING_SIGN, newBlock);
                ModHelpers.addSupportedBlock(BlockEntityType.HANGING_SIGN, HANGING_WALL_SIGN);
                break;
            case "door":
                if (isCopper(blockID)) {
                    newBlock = new WeatheringCopperDoorBlock(blockSetType, getOxidizationState(blockID), blockSettings.noOcclusion());
                    var waxed = Pyrite.entryOf("waxed_" + blockID, new DoorBlock(blockSetType, BlockBehaviour.Properties.ofFullCopy(newBlock).setId(registryKeyBlock("waxed_" + blockID))));
                    putBlock(waxed);
                    PyriteItemGroups.match(waxed, copyBlock, "waxed_"+ group);
                    PyritePlatform.INSTANCE.registerWaxableBlockPair(Pyrite.entryOf(blockID, newBlock), waxed);
                }
                else
                    newBlock = new DoorBlock(blockSetType, blockSettings.noOcclusion());
                break;
            case "trapdoor":
                if (isCopper(blockID)) {
                    newBlock = new WeatheringCopperTrapDoorBlock(blockSetType, getOxidizationState(blockID), blockSettings.noOcclusion());
                    var waxed = Pyrite.entryOf("waxed_"+ blockID, new TrapDoorBlock(blockSetType, BlockBehaviour.Properties.ofFullCopy(newBlock).setId(registryKeyBlock("waxed_" + blockID))));
                    putBlock(waxed);
                    PyriteItemGroups.match(waxed, copyBlock, "waxed_"+ group);
                    PyritePlatform.INSTANCE.registerWaxableBlockPair(Pyrite.entryOf(blockID, newBlock), waxed);
                }
                else
                    newBlock = new TrapDoorBlock(blockSetType, blockSettings.noOcclusion());
                break;
            case "button":
                if (isCopper(blockID)) {
                    newBlock = new OxidizableButtonBlock(blockSetType, getOxidizationState(blockID), blockSettings);
                    var waxed = Pyrite.entryOf("waxed_" + blockID, new ModWoodenButton(BlockBehaviour.Properties.ofFullCopy(newBlock).setId(registryKeyBlock("waxed_" + blockID)), blockSetType));
                    putBlock(waxed);
                    PyriteItemGroups.match(waxed, copyBlock, "waxed_"+ group);
                    PyritePlatform.INSTANCE.registerWaxableBlockPair(Pyrite.entryOf(blockID, newBlock), waxed);
                }
                else
                    newBlock = new ModWoodenButton(blockSettings, blockSetType);
                break;
            case "pressure_plate":
                if (isCopper(blockID)) {
                    newBlock = new OxidizablePressurePlateBlock(blockSetType, getOxidizationState(blockID), blockSettings);
                    var waxed = Pyrite.entryOf("waxed_" + blockID, new ModPressurePlate(BlockBehaviour.Properties.ofFullCopy(newBlock).setId(registryKeyBlock("waxed_" + blockID)), blockSetType));
                    putBlock(waxed);
                    PyriteItemGroups.match(waxed, copyBlock, "waxed_"+ group);
                    PyritePlatform.INSTANCE.registerWaxableBlockPair(Pyrite.entryOf(blockID, newBlock), waxed);
                }
                else
                    newBlock = new ModPressurePlate(blockSettings, blockSetType);
                break;
            case "torch":
                var torchParticle = particle;
                if (particle == null)
                    torchParticle = ParticleTypes.FLAME;
                newBlock = new ModTorch(blockSettings.noOcclusion(), torchParticle);
                //? fabric {
                if (Platform.INSTANCE.isLoaded("totally_lit") && !ModLists.PYRITE_DYES.contains(blockID.replace("_torch", "")))
                    TotallyLitCompat.registerTorch("unlit_"+ blockID, blockSettings.noOcclusion(), "unlit_torch", newBlock);
                //?}
                break;
            case "torch_lever":
                newBlock = new TorchLever(blockSettings.noOcclusion(), particle);
                break;
            case "concrete_powder":
                newBlock = new ConcretePowderBlock(getLastBlock(), blockSettings);
                break;
            case "switchable_glass":
                newBlock = new SwitchableGlass(blockSettings);
                break;
            default:
                log("%s created as a generic block, block provided: %s".formatted(blockID, blockType));
                newBlock = new Block(blockSettings);
                break;
        }
        return newBlock;
    }

    /// Final registration method.
    private static ItemLikeEntry<Block> register(String blockID, String blockType, Block copyBlock, String group, Block newBlock, boolean registerItem) {
        if (!blockType.contains("sign")) {
            putBlock(Pyrite.entryOf(blockID, newBlock), registerItem);
        }
        if (blockID.contains("grass")) {
            addGrassBlock();
        }
        ItemLikeEntry<Block> entry = Pyrite.entryOf(blockID, newBlock);
        PyriteItemGroups.match(entry, copyBlock, group);
        return entry;
    }
    //~}

    @SuppressWarnings("all")
	public static void putBlock(ItemLikeEntry<?> entry) {
        putBlock(entry, true);
    }

    public static void putBlock(ItemLikeEntry<?> entry, boolean registerItem) {
        if (registerItem)
            BLOCKS.add((ItemLikeEntry<Block>) entry);
        else
            ITEMLESS_BLOCKS.add((ItemLikeEntry<Block>) entry);
    }

    public static Block getLastBlock() {
        return BLOCKS.getLast().get();
    }

    public static void addGrassBlock() {
        GRASS_BLOCKS.add(getLastBlock());
    }

    public static ItemLikeEntry<Block> createTorchLever(String blockID, Block baseTorch, ParticleOptions particle) {
        return sendToRegistry(blockID, "torch_lever", BlockBehaviour.Properties.ofFullCopy(baseTorch), particle, "torch_lever");
    }
    public static ItemLikeEntry<Block> createTorch(String blockID, ParticleOptions particle) {
        return sendToRegistry(blockID, "torch", BlockBehaviour.Properties.ofFullCopy(Blocks.TORCH), particle, "torch");
    }

    public static void generateVanillaCraftingTables() {
        //Autogenerate Vanilla Crafting Tables
        for (Block plankBlock : VANILLA_WOOD) {
            //Find block ID
            String block = findVanillaBlockID(plankBlock);
            //If the block provided isn't a wall block, add the wall tag.
            if (block.contains("planks")) {
                block = block.substring(0, block.indexOf("_planks"));
            }
            //Create block.
            createPyriteBlock(block + "_crafting_table","crafting", plankBlock, "crafting_table");
        }
    }

    //Primarily used for Framed Glass, Glowstone/Dyed Lamps, Glowing Obsidian
    public static ItemLikeEntry<Block> createPyriteBlock(String blockID, String blockType, Float strength, MapColor color, int lightLevel, String group) {
        BlockBehaviour.Properties settings = BlockBehaviour.Properties.of().strength(strength).lightLevel(state -> lightLevel).mapColor(color);
        if (Objects.equals(blockType, "obsidian")) {
            //~ if >26.2 '.BLOCK'->'.IMMOVEABLE'
            return sendToRegistry(blockID, "block", settings.strength(strength, 1200f).pushReaction(PushReaction.BLOCK), group);
        }
        //~ if >=26.4 'SoundType'->'BlockSoundSets' {
        else if (blockType.equals("lamp")) {
            return sendToRegistry(blockID, blockType, settings.sound(SoundType.GLASS), group);
        }
        else {
            return sendToRegistry(blockID, blockType, settings.sound(SoundType.GLASS).noOcclusion().isRedstoneConductor(BlockCreator::never), group);
        }
        //~}
    }

    private static boolean never(BlockState state, BlockGetter world, BlockPos pos) {
        return false;
    }

    //Create and then add carpets
    private static ItemLikeEntry<Block> createCarpet(String blockID, String group) {
        BlockBehaviour.Properties blockSettings = copyBlock(Blocks.MOSS_CARPET);
        return sendToRegistry(blockID, "carpet", blockSettings, group);
    }

    //Create and then add most of the manually generated blocks.
    public static ItemLikeEntry<Block> createPyriteBlock(String blockID, String blockType, Block copyBlock, String group) {
        return platformRegister(blockID, blockType, copyBlock(copyBlock), WoodType.CRIMSON, BlockSetType.IRON, null, copyBlock, group, null);
    }

    //Create a slab from the last block added.
    public static ItemLikeEntry<Block> createStair(String blockID, Block copyBlock, String group) {
        BlockBehaviour.Properties blockSettings = copyBlock(copyBlock);
        return sendToRegistry(blockID+"_stairs", copyBlock, blockSettings, group);
    }

    //Create a slab from the last block added.
    public static ItemLikeEntry<Block> createSlab(String blockID, Block copyBlock, String group) {
        BlockBehaviour.Properties blockSettings = copyBlock(copyBlock);
        return sendToRegistry(blockID+"_slab", "slab", blockSettings, group);
    }

    //Create blocks that require a change in light level, e.g. Locked Chests
    public static ItemLikeEntry<Block> createPyriteBlock(String blockID, String blockType, Block copyBlock, int lux, String group) {
        BlockBehaviour.Properties blockSettings = copyBlock(copyBlock).lightLevel(parseLux(lux));
        return platformRegister(blockID, blockType, blockSettings, null, null, null, copyBlock, group, null);
    }

    private static ItemLikeEntry<Block> sendToRegistry(String blockID, String blockType, BlockBehaviour.Properties blockSettings, String group) {
        return platformRegister(blockID, blockType, blockSettings, null, null, null, null, group, null);

    }
    private static ItemLikeEntry<Block> sendToRegistry(String blockID, Block copyBlock, BlockBehaviour.Properties blockSettings, String group) {
        return platformRegister(blockID, "stairs", blockSettings,  null, null, null, copyBlock, group, null);
    }
    
    //Add blocks with particles - Torches/Torch Levers
    private static ItemLikeEntry<Block> sendToRegistry(String blockID, String blockType, BlockBehaviour.Properties blockSettings, ParticleOptions particle, String group) {
        return platformRegister(blockID, blockType, blockSettings, null, null, particle, null, group, null);
    }

    //Create blocks that require a Block Set.
    public static ItemLikeEntry<Block> createPyriteBlock(String blockID, String blockType, Block copyBlock, BlockSetType set, String group) {
        return platformRegister(blockID, blockType, copyBlock(copyBlock),  null, set, null, copyBlock, group, null);
    }

    //Create most of the generic Stained Blocks, then add them.
    public static ItemLikeEntry<Block> createPyriteBlock(String blockID, String blockType, Block copyBlock, MapColor color, int lux, String group) {
        BlockBehaviour.Properties blockSettings = copyBlock(copyBlock).mapColor(color).lightLevel(parseLux(lux));
        if ((copyBlock.equals(Blocks.OAK_PLANKS)) || (copyBlock.equals(Blocks.OAK_SLAB) || (copyBlock.equals(Blocks.OAK_STAIRS)))) {
            blockSettings = blockSettings.ignitedByLava();
        }
        return platformRegister(blockID, blockType, blockSettings,  null, null, null, copyBlock, group, color);
    }

    //Create basic blocks.
    public static ItemLikeEntry<Block> createPyriteBlock(String blockID, Block copyBlock, String group) {
        BlockBehaviour.Properties blockSettings = copyBlock(copyBlock);
        return platformRegister(blockID, "block", blockSettings,  null, null, null, null, group, null);
    }

    //Create Stained blocks that require a wood set or wood type, then add them.
    public static ItemLikeEntry<Block> createPyriteBlock(String blockID, String blockType, Block copyBlock, MapColor color, int lux, BlockSetType set, WoodType type, String group) {
        BlockBehaviour.Properties blockSettings = copyBlock(copyBlock).mapColor(color).lightLevel(parseLux(lux));
        if (!blockType.equals("button")) {
            blockSettings = blockSettings.ignitedByLava();
        }
        return platformRegister(blockID, blockType, blockSettings,  type, set, null, null, group, color);
    }

    public static void generateFlowers() {
        for (Map.Entry<String, Block> entry : ModLists.FLOWERS.entrySet()) {
            createPyriteBlock(entry.getKey(), "flower", entry.getValue(), "flower");
        }
    }

    public static void generateTurfSets() {
        for (Map.Entry<String, Block> entry : ModLists.TURF_SETS.entrySet()) {
            createTurfSet(entry.getKey(), entry.getValue());
        }
    }

    public static void generateNostalgiaBlocks() {
        for (Map.Entry<String, Block> entry : NOSTALGIA_BLOCKS.entrySet()) {
            createPyriteBlock(entry.getKey(), "block", entry.getValue(), entry.getKey());
        }
        createPyriteBlock("nostalgia_gravel", "gravel", Blocks.GRAVEL, "gravel");
    }

    /// Generate an entire brick set.
    ///
    /// @return A [BrickSet] containing all blocks registered by this method.
    public static BrickSet generateBrickSet(String blockID, Block copyBlock, MapColor color, int lux, @Nullable String group) {
        if (group == null)
            group = blockID;
        //Bricks
        var base = createPyriteBlock( blockID+"s", "block", copyBlock, color, lux, group);
        //Brick Stairs
        var stairs = createPyriteBlock( blockID+"_stairs", "stairs", copyBlock, color, lux, group);
        //Brick Slab
        var slab = createPyriteBlock( blockID+"_slab", "slab", copyBlock, color, lux, group);
        //Brick Wall
        var wall = createPyriteBlock( blockID+"_wall", "wall", copyBlock, color, lux, group);
        //Brick Wall Gate
        var wallGate = createPyriteBlock(blockID+"_wall_gate","wall_gate", copyBlock, BlockSetType.STONE, group);
        BrickSet set = new BrickSet(blockID, base, stairs, slab, wall, wallGate);
        BRICK_SETS.add(set);
        return set;
    }

    public static BrickSet generateBrickSet(String blockID, Block copyBlock, MapColor color) {
        return generateBrickSet(blockID, copyBlock, color, 0, blockID);
    }

    public static BrickSet generateBrickSet(String blockID, Block copyBlock) {
        return generateBrickSet(blockID, copyBlock, copyBlock.defaultMapColor());
    }

    public static List<BrickSet> generateBrickSet(String blockID, Block copyBlock, MapColor color, boolean generateMossySet, String group) {
        var list = new ArrayList<BrickSet>(2);
        list.add(generateBrickSet(blockID, copyBlock, color, 0, group));
        if (generateMossySet)
            list.add(generateBrickSet("mossy_"+blockID, copyBlock, color, 0, null));
        return list;
    }

    public static List<BrickSet> generateBrickSet(String blockID, Block copyBlock, MapColor color, boolean generateMossySet) {
        return generateBrickSet(blockID, copyBlock, color, generateMossySet, blockID);
    }

    /// Generate a Turf block set - including block and its slab, stair, and carpet variants.
    public static void createTurfSet(String blockID, Block copyBlock) {
        var turf = createPyriteBlock( blockID+"_turf", "block", copyBlock, blockID);
        var stair = createStair(blockID, copyBlock, blockID);
        var slab = createSlab(blockID, copyBlock, blockID);
        var carpet = createCarpet(blockID+"_carpet", blockID);
        TURF_SETS.add(new TurfSet(blockID, copyBlock, turf, stair, slab, carpet));
    }

    public static ItemLikeEntry<Block> registerArmadilloBox(String id) {
        //~ if <26.3 'POPPED'->'DESTROY'
        var box = BlockCreator.platformRegister(id, "armadillo_block", ArmadilloBoxBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).forceSolidOn().strength(2.0F).dynamicShape().noOcclusion().pushReaction(PushReaction.DESTROY), Blocks.SHULKER_BOX, "armadillo_box", false);
        registerPyriteItem(id, (i)->new BlockItem(box.get(), i.stacksTo(1).component(DataComponents.CONTAINER, ItemContainerContents.EMPTY).useBlockDescriptionPrefix()));
        PyriteBlocks.ARMADILLO_BOXES.add(box);
        return box;
    }

    /// Generate an entire wood set.
    ///
    /// @return The generated wood set
    public static WoodSet createWoodSet(String blockID, MapColor color, int blockLux, String group) {
        //? if >=26.4 {
        /*BlockSetType GENERATED_SET = BlockSetType.DEFAULT_WOOD;
        *///?} else {
        BlockSetType GENERATED_SET = new BlockSetType(blockID);
        //?}
        WoodType GENERATED_TYPE = PyritePlatform.INSTANCE.createWoodType(blockID, GENERATED_SET);

        // Planks
        var planks = createPyriteBlock("%s_planks".formatted(blockID), "block", Blocks.OAK_PLANKS, color, blockLux, group);

        // Stairs
        var stairs = createPyriteBlock("%s_stairs".formatted(blockID), "stairs",Blocks.OAK_STAIRS, color, blockLux, group);

        // Slabs
        var slab = createPyriteBlock("%s_slab".formatted(blockID), "slab", Blocks.OAK_SLAB, color, blockLux, group);

        // Fences
        var fence = createPyriteBlock("%s_fence".formatted(blockID), "fence", Blocks.OAK_FENCE, color, blockLux, GENERATED_SET, GENERATED_TYPE, group);

        // Fence Gates
        var fenceGate = createPyriteBlock("%s_fence_gate".formatted(blockID), "fence_gate", Blocks.OAK_FENCE_GATE, color, blockLux, GENERATED_SET, GENERATED_TYPE, group);

        // Doors
        var door = createPyriteBlock("%s_door".formatted(blockID), "door", Blocks.OAK_DOOR, color, blockLux, GENERATED_SET, GENERATED_TYPE, group);

        // Trapdoors
        var trapdoor = createPyriteBlock("%s_trapdoor".formatted(blockID), "trapdoor", Blocks.OAK_TRAPDOOR, color, blockLux, GENERATED_SET, GENERATED_TYPE, group);

        // Pressure Plates
        var pressurePlate = createPyriteBlock("%s_pressure_plate".formatted(blockID), "pressure_plate", Blocks.OAK_PRESSURE_PLATE, color, blockLux, GENERATED_SET, GENERATED_TYPE, group);

        // Buttons
        var button = createPyriteBlock("%s_button".formatted(blockID), "button", Blocks.OAK_BUTTON, color, blockLux, GENERATED_SET, GENERATED_TYPE, group);

        // Crafting Tables
        var craftingTable = createPyriteBlock("%s_crafting_table".formatted(blockID), "crafting", Blocks.CRAFTING_TABLE, color, blockLux, group);

        // Ladders
        var ladder = createPyriteBlock("%s_ladder".formatted(blockID), "ladder", Blocks.LADDER, color, blockLux, group);

        // Signs
        var sign = createPyriteBlock("%s_sign".formatted(blockID), "sign", Blocks.OAK_SIGN, color, blockLux, GENERATED_SET, GENERATED_TYPE, group);

        // Hanging Signs
        var hangingSign = createPyriteBlock("%s_hanging_sign".formatted(blockID), "hanging_sign", Blocks.OAK_HANGING_SIGN, color, blockLux, GENERATED_SET, GENERATED_TYPE, group);

        // Chest
        ItemLikeEntry<Block> chest = null;
        if (ModHelpers.generateChests())
			chest = createPyriteBlock("%s_chest".formatted(blockID), "chest", Blocks.CHEST, color, blockLux, GENERATED_SET, GENERATED_TYPE, group);

        // Cabinet
        ItemLikeEntry<Block> cabinet = null;
        if (Platform.INSTANCE.isLoaded("farmersdelight"))
            cabinet = createPyriteBlock("%s_cabinet".formatted(blockID), "cabinet", Blocks.BARREL, color, blockLux, GENERATED_SET, GENERATED_TYPE, group);

        // Shelf
        var shelf = createPyriteBlock("%s_shelf".formatted(blockID), "shelf", Blocks.OAK_SHELF, color, blockLux, GENERATED_SET, GENERATED_TYPE, group);

        // Boat
        EntityType<Boat> boatEntityType = ModEntities.registerBoat(blockID, () -> BuiltInRegistries.ITEM.getValue(Pyrite.of("%s_boat".formatted(blockID))));
        var boat = registerPyriteItem("%s_boat".formatted(blockID), (prop)-> new PyriteBoatItem(boatEntityType, prop.stacksTo(1)));
        PyriteItemGroups.BOATS.add(boat);
        EntityType<ChestBoat> chestBoatEntityType = ModEntities.registerChestBoat(blockID, () -> BuiltInRegistries.ITEM.getValue(Pyrite.of("%s_chest_boat".formatted(blockID))));
        var chestBoat = registerPyriteItem("%s_chest_boat".formatted(blockID), (prop)-> new PyriteBoatItem(chestBoatEntityType, prop.stacksTo(1)));
        PyriteItemGroups.BOATS.add(chestBoat);

        WoodSet e = new WoodSet(blockID, GENERATED_SET, GENERATED_TYPE, planks, stairs, slab, fence, fenceGate, door, trapdoor, pressurePlate, button, craftingTable, ladder, sign, hangingSign, shelf, boat, chestBoat, chest, cabinet);
        WOOD_SETS.add(e);
        return e;
    }

    /// Generate an entire wood set, alongside Logs, Wood, and Stripped Logs/Wood.
    public static NaturalWoodSet createWoodSetWithLog(String blockID, MapColor color, int blockLux) {
        var log = createPyriteBlock("%s_log".formatted(blockID), "log", Blocks.OAK_LOG, color, blockLux, "wood");
        var strippedLog = createPyriteBlock("stripped_%s_log".formatted(blockID), "log", Blocks.STRIPPED_OAK_LOG, color, blockLux, "wood");
        var wood = createPyriteBlock("%s_wood".formatted(blockID), "wood", Blocks.OAK_WOOD, color, blockLux, "wood");
        var strippedWood = createPyriteBlock("stripped_%s_wood".formatted(blockID), "wood", Blocks.STRIPPED_OAK_WOOD, color, blockLux, "wood");
        PyritePlatform.INSTANCE.registerStrippableBlockPair(log, strippedLog);
        PyritePlatform.INSTANCE.registerStrippableBlockPair(wood, strippedWood);
        var set = createWoodSet(blockID, color, blockLux, "wood");
        return new NaturalWoodSet(log, wood, strippedLog, strippedWood, set);
    }

    /// Generate an entire Cut Block set.
    public static ResourceBlockSubSet createCutBlocks(String blockID, Block block) {
        String cutBlockID = "cut_" + blockID;
        ItemLikeEntry<Block> cutBlock;
        ItemLikeEntry<Block> cutStairs;
        ItemLikeEntry<Block> cutSlab;
        if (!blockID.contains("copper")) {
            //Cut Block
            cutBlock = createPyriteBlock(cutBlockID, block, blockID);
            //Cut Stairs
            cutStairs = createStair(cutBlockID, block, blockID);
            //Cut Slab
            cutSlab = createSlab(cutBlockID, block, blockID);
        } else {
            String baseBlockId = blockID.replace("_block", "").replace("copper", "cut_copper");
            cutBlock = Pyrite.entryOf(BuiltInRegistries.BLOCK.getValue(Identifier.withDefaultNamespace("%s".formatted(baseBlockId))));
            cutSlab = Pyrite.entryOf(BuiltInRegistries.BLOCK.getValue(Identifier.withDefaultNamespace("%s_slab".formatted(baseBlockId))));
            cutStairs = Pyrite.entryOf(BuiltInRegistries.BLOCK.getValue(Identifier.withDefaultNamespace("%s_stairs".formatted(baseBlockId))));
        }
        //Cut Wall
        var cutWall = createPyriteBlock("%s_wall".formatted(cutBlockID), "wall", block, blockID);
        //Cut Wall Gate
        var wallGate = createPyriteBlock("%s_wall_gate".formatted(cutBlockID),"wall_gate", block, blockID);
        return new ResourceBlockSubSet(cutBlock, cutStairs, cutSlab, cutWall, wallGate);
    }
    /**
     * Generate an entire Smooth Block set.
     *
     * @return A record containing all blocks generated by this method.
     */
    public static ResourceBlockSubSet createSmoothBlocks(String blockID, Block block) {
        ItemLikeEntry<Block> smoothBlock = new ItemLikeEntry<>(Identifier.withDefaultNamespace("smooth_quartz"), Blocks.SMOOTH_QUARTZ);
        ItemLikeEntry<Block> stair = new ItemLikeEntry<>(Identifier.withDefaultNamespace("smooth_quartz_stairs"), Blocks.SMOOTH_QUARTZ_STAIRS);
        ItemLikeEntry<Block> slab = new ItemLikeEntry<>(Identifier.withDefaultNamespace("smooth_quartz_slab"), Blocks.SMOOTH_QUARTZ_SLAB);
        String smoothBlockID = "smooth_" + blockID;
        if (!Objects.equals(blockID, "quartz")) {
            //Smooth Block
            smoothBlock = createPyriteBlock(smoothBlockID, block, blockID);
            //Smooth Stairs
            stair = createStair(smoothBlockID, block, blockID);
            //Smooth Slab
            slab = createSlab(smoothBlockID, block, blockID);
        }
        //Smooth Wall
        var wall = createPyriteBlock("%s_wall".formatted(smoothBlockID), "wall", block, blockID);
        //Smooth Wall Gate
        var wallGate = createPyriteBlock("%s_wall_gate".formatted(smoothBlockID),"wall_gate", block, blockID);
        return new ResourceBlockSubSet(smoothBlock, stair, slab, wall, wallGate);
    }

    //Create a set of Resource Blocks
    public static void createResourceBlockSet(String blockID, Block block) {
        //Create Cut Blocks for those that don't already exist (Copper)
        var cutBlocks = createCutBlocks(blockID, block);
        //Create Bricks/Chiseled/Pillar/Smooth for those that don't already exist (Quartz)
        ItemLikeEntry<Block> bricks = Pyrite.entryOf(Blocks.QUARTZ_BRICKS);
        ItemLikeEntry<Block> chiseled = Pyrite.entryOf(Blocks.CHISELED_QUARTZ_BLOCK);
        ItemLikeEntry<Block> pillar = Pyrite.entryOf(Blocks.QUARTZ_PILLAR);
        ItemLikeEntry<Block> bars = Pyrite.entryOf(Blocks.IRON_BARS);
        ItemLikeEntry<Block> door = Pyrite.entryOf(Blocks.IRON_DOOR);
        ItemLikeEntry<Block> trapdoor = Pyrite.entryOf(Blocks.IRON_TRAPDOOR);
        ItemLikeEntry<Block> pressurePlate = Pyrite.entryOf(Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE);
        if (!Objects.equals(blockID, "quartz")) {
            //Brick Blocks
            bricks = createPyriteBlock("%s_bricks".formatted(blockID), block, blockID);
            //Chiseled Blocks - Copper Blocks
            if (!blockID.contains("copper")) {
               chiseled = createPyriteBlock("chiseled_%s_block".formatted(blockID), "log", block, blockID);
            }
            //Pillar Blocks
            pillar = createPyriteBlock("%s_pillar".formatted(blockID), "log", block, blockID);
        }
        //Smooth Blocks
        var smoothBlocks = createSmoothBlocks(blockID, block);
        var nostalgia = createPyriteBlock("nostalgia_%s_block".formatted(blockID), block, blockID);
        //Block set for modded blocks
        BlockSetType set = getBlockSetType(blockID);
        //Create Bars/Doors/Trapdoors/Plates for those that don't already exist (Iron)
        if (!blockID.equals("iron")) {
            //createPyriteBlock("%s_bars".formatted(blockID),"bars", block, blockID);
            //Disable Copper doors in 1.21+
            if (!blockID.contains("copper")) {
                bars = createPyriteBlock("%s_bars".formatted(blockID),"bars", block, blockID);
                door = createPyriteBlock("%s_door".formatted(blockID),"door", block, set, blockID);
                trapdoor = createPyriteBlock("%s_trapdoor".formatted(blockID),"trapdoor", block, set, blockID);
            } else {
                bars = Pyrite.entryOf(BuiltInRegistries.BLOCK.getValue(Identifier.withDefaultNamespace(blockID.replace("_block", "") + "_bars")));
            }
            //Create Plates for those that don't already exist (Iron and Gold)
            if (!blockID.equals("gold")) {
                pressurePlate = createPyriteBlock("%s_pressure_plate".formatted(blockID),"pressure_plate", block, set, blockID);
            }
        }
        //Create buttons for all blocks.
        var button = createPyriteBlock("%s_button".formatted(blockID),"button", block, set, blockID);
        RESOURCE_BLOCK_SETS.add(new ResourceBlockSet(block, cutBlocks, smoothBlocks, bricks, chiseled, pillar, nostalgia, bars, door, trapdoor, pressurePlate, button));
    }

}
