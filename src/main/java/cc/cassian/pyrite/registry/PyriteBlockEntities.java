package cc.cassian.pyrite.registry;

import cc.cassian.asphodel.util.ItemLikeEntry;
import cc.cassian.pyrite.Pyrite;
import cc.cassian.pyrite.blocks.ArmadilloBoxBlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;


public class PyriteBlockEntities {
	public static final BlockEntityType<ArmadilloBoxBlockEntity> ARMADILLO_BOX = Pyrite.REGISTRAR.registerBlockEntity("armadillo_box", ArmadilloBoxBlockEntity::new, PyriteBlocks.ARMADILLO_BOXES.stream().map(ItemLikeEntry::get).toArray(Block[]::new));

	public static void init() {

	}
}
