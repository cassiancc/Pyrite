package cc.cassian.pyrite.blocks;

import cc.cassian.pyrite.registry.PyriteBlockEntities;
import cc.cassian.pyrite.registry.PyriteStats;
import com.mojang.serialization.MapCodec;

import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Shulker;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

public class ArmadilloBoxBlock extends BaseEntityBlock {
	public static final BooleanProperty OPEN = BlockStateProperties.OPEN;
	public static final ResourceLocation CONTENTS = ResourceLocation.withDefaultNamespace("contents");

	public MapCodec<ArmadilloBoxBlock> codec() {
		return null;
	}

	public ArmadilloBoxBlock(BlockBehaviour.Properties properties) {
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(OPEN, false));
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
		return new ArmadilloBoxBlockEntity(worldPosition, blockState);
	}

	@Override
	public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
		return createTickerHelper(type, PyriteBlockEntities.ARMADILLO_BOX, ArmadilloBoxBlockEntity::tick);
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
		if (level instanceof ServerLevel serverLevel) {
			BlockEntity var8 = level.getBlockEntity(pos);
			if (var8 instanceof ArmadilloBoxBlockEntity ArmadilloBoxBlockEntity) {
				if (canOpen(state, level, pos, ArmadilloBoxBlockEntity)) {
					player.openMenu(ArmadilloBoxBlockEntity);
					player.awardStat(PyriteStats.OPEN_ARMADILLO_BOX);
					PiglinAi.angerNearbyPiglins(player, true);
				}
			}
		}

		return InteractionResult.SUCCESS;
	}

	private static boolean canOpen(BlockState state, Level level, BlockPos pos, ArmadilloBoxBlockEntity blockEntity) {
		if (blockEntity.isClosed()) {
			return true;
		} else {
			AABB lidOpenBoundingBox = Shulker.getProgressDeltaAabb(1.0F, Direction.UP,0.0F, 0.5F);
			return level.noCollision(lidOpenBoundingBox);
		}
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(OPEN);
	}

	@Override
	public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
		BlockEntity blockEntity = level.getBlockEntity(pos);
		if (blockEntity instanceof ArmadilloBoxBlockEntity ArmadilloBoxBlockEntity) {
			if (!level.isClientSide() && player.isCreative() && !ArmadilloBoxBlockEntity.isEmpty()) {
				ItemStack itemStack = new ItemStack(state.getBlock());
				itemStack.applyComponents(blockEntity.collectComponents());
				ItemEntity entity = new ItemEntity(level, (double)pos.getX() + (double)0.5F, (double)pos.getY() + (double)0.5F, (double)pos.getZ() + (double)0.5F, itemStack);
				entity.setDefaultPickUpDelay();
				level.addFreshEntity(entity);
			} else {
				ArmadilloBoxBlockEntity.unpackLootTable(player);
			}
		}

		return super.playerWillDestroy(level, pos, state, player);
	}

	protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
		BlockEntity blockEntity = params.getOptionalParameter(LootContextParams.BLOCK_ENTITY);
		if (blockEntity instanceof ArmadilloBoxBlockEntity ArmadilloBoxBlockEntity) {
			params = params.withDynamicDrop(CONTENTS, (output) -> {
				for(int i = 0; i < ArmadilloBoxBlockEntity.getContainerSize(); ++i) {
					output.accept(ArmadilloBoxBlockEntity.getItem(i));
				}

			});
		}

		return super.getDrops(state, params);
	}

	@Override
	protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
		if (!state.is(newState.getBlock())) {
			BlockEntity blockEntity = level.getBlockEntity(pos);
			super.onRemove(state, level, pos, newState, movedByPiston);
			if (blockEntity instanceof ArmadilloBoxBlockEntity) {
				level.updateNeighbourForOutputSignal(pos, state.getBlock());
			}
		}
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return Shapes.or(
				Block.box(3, 0, 3, 13, 10, 13),
				Block.box(5, 10, 5, 11, 12, 11)
		);
	}

	@Override
	protected boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) {
		return false;
	}

	@Override
	protected boolean hasAnalogOutputSignal(BlockState state) {
		return true;
	}

	@Override
	protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos) {
		return AbstractContainerMenu.getRedstoneSignalFromBlockEntity(level.getBlockEntity(pos));
	}

	protected RenderShape getRenderShape(BlockState state) {
		return RenderShape.MODEL;
	}
}
