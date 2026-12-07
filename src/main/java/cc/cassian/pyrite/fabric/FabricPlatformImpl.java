package cc.cassian.pyrite.fabric;

//? fabric {
import cc.cassian.asphodel.fabric.VersionedUtil;
import cc.cassian.pyrite.PyritePlatform;
import cc.cassian.pyrite.Pyrite;
import cc.cassian.asphodel.util.ItemLikeEntry;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.fabricmc.fabric.api.registry.OxidizableBlocksRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class FabricPlatformImpl implements PyritePlatform {

    public static Map<ResourceLocation, ResourceLocation> WAXABLES = new HashMap<>();
    public static Map<ResourceLocation, ResourceLocation> OXIDIZABLES = new HashMap<>();
    public static Map<ResourceLocation, ResourceLocation> STRIPPABLES = new HashMap<>();

    @Override
    public void registerWaxableBlockPair(ItemLikeEntry<?> newBlock, ItemLikeEntry<?> waxed) {
        OxidizableBlocksRegistry.registerWaxableBlockPair(  (Block) newBlock.get(), (Block) waxed.get());
        WAXABLES.put(newBlock.id(),  waxed.id());
    }

    @Override
    public void registerStrippableBlockPair(ItemLikeEntry<?> newBlock, ItemLikeEntry<?> waxed) {
        VersionedUtil.registerStrippable((Block) newBlock.get(), (Block) waxed.get());
        STRIPPABLES.put(newBlock.id(),  waxed.id());
    }

    @Override
    public WoodType createWoodType(String blockID, BlockSetType setType) {
        //~ if >=26.4 'register'->'build'
        return WoodTypeBuilder.copyOf(WoodType.OAK).register(Pyrite.of(blockID), setType);
    }

    @Override
    public void registerOxidizableBlockPair(ItemLikeEntry<?> block, ItemLikeEntry<?> block1) {
        OxidizableBlocksRegistry.registerOxidizableBlockPair((Block) block.get(), (Block) block1.get());
        OXIDIZABLES.put(block.id(),  block1.id());
    }

}
//?}