package cc.cassian.pyrite.util.sets;

import cc.cassian.asphodel.util.ItemLikeEntry;
import net.minecraft.world.level.block.Block;

public record NaturalWoodSet(ItemLikeEntry<Block> log, ItemLikeEntry<Block> wood, ItemLikeEntry<Block> strippedLog, ItemLikeEntry<Block> strippedWood, WoodSet set) {
	public Block[] logs() {
		return new Block[]{log.get(), wood.get(), strippedLog.get(), strippedWood.get()};
	}
}
