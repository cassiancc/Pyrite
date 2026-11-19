package cc.cassian.pyrite.util.sets;

import net.minecraft.world.level.block.Block;

public record TurfSet(String name, Block grassBlock, cc.cassian.asphodel.util.ItemLikeEntry<Block> turf, cc.cassian.asphodel.util.ItemLikeEntry<Block> stair, cc.cassian.asphodel.util.ItemLikeEntry<Block> slab, cc.cassian.asphodel.util.ItemLikeEntry<Block> carpet) {
}
