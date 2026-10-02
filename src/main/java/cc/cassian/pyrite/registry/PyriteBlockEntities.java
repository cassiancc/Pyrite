package cc.cassian.pyrite.registry;

import cc.cassian.pyrite.Pyrite;
import cc.cassian.pyrite.blocks.ArmadilloBoxBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;


public class PyriteBlockEntities {
	public static final BlockEntityType<ArmadilloBoxBlockEntity> ARMADILLO_BOX = Pyrite.REGISTRAR.registerBlockEntity("armadillo_box", ArmadilloBoxBlockEntity::new, PyriteBlocks.ARMADILLO_BOX.get());

	public static void init() {

	}
}
