package cc.cassian.pyrite.blocks;

import cc.cassian.pyrite.registry.PyriteBlockEntities;
import cc.cassian.pyrite.registry.PyriteStats;
import com.mojang.serialization.MapCodec;

import java.util.List;
import java.util.Map;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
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
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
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
	public static final Map<Direction, VoxelShape> SHAPES_OPEN_SUPPORT = Shapes.rotateAll(Block.boxZ(16.0F, 0.0F, 1.0F));
	public static final EnumProperty<Direction> FACING = DirectionalBlock.FACING;
	public static final BooleanProperty OPEN = BlockStateProperties.OPEN;
	public static final Identifier CONTENTS = Identifier.withDefaultNamespace("contents");
	private final @Nullable DyeColor color;

	public MapCodec<ArmadilloBoxBlock> codec() {
		return null;
	}

	public ArmadilloBoxBlock(@Nullable DyeColor color, BlockBehaviour.Properties properties) {
		super(properties);
		this.color = color;
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.UP).setValue(OPEN, false));
	}

	public BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
		return new ArmadilloBoxBlockEntity(this.color, worldPosition, blockState);
	}

	public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
		return createTickerHelper(type, PyriteBlockEntities.ARMADILLO_BOX, ArmadilloBoxBlockEntity::tick);
	}

	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
		if (level instanceof ServerLevel serverLevel) {
			BlockEntity var8 = level.getBlockEntity(pos);
			if (var8 instanceof ArmadilloBoxBlockEntity ArmadilloBoxBlockEntity) {
				if (canOpen(state, level, pos, ArmadilloBoxBlockEntity)) {
					player.openMenu(ArmadilloBoxBlockEntity);
					player.awardStat(PyriteStats.OPEN_ARMADILLO_BOX);
					PiglinAi.angerNearbyPiglins(serverLevel, player, true);
				}
			}
		}

		return InteractionResult.SUCCESS;
	}

	private static boolean canOpen(BlockState state, Level level, BlockPos pos, ArmadilloBoxBlockEntity blockEntity) {
		if (blockEntity.isClosed()) {
			return true;
		} else {
			AABB lidOpenBoundingBox = Shulker.getProgressDeltaAabb(1.0F, state.getValue(FACING), 0.0F, 0.5F, Vec3.atBottomCenterOf(pos)).deflate(1.0E-6);
			return level.noCollision(lidOpenBoundingBox);
		}
	}

	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return this.defaultBlockState().setValue(FACING, context.getClickedFace());
	}

	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(FACING, OPEN);
	}

	public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
		BlockEntity blockEntity = level.getBlockEntity(pos);
		if (blockEntity instanceof ArmadilloBoxBlockEntity ArmadilloBoxBlockEntity) {
			if (!level.isClientSide() && player.preventsBlockDrops() && !ArmadilloBoxBlockEntity.isEmpty()) {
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

	protected void affectNeighborsAfterRemoval(BlockState state, ServerLevel level, BlockPos pos, boolean movedByPiston) {
		Containers.updateNeighboursAfterDestroy(state, level, pos);
	}

	protected VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
		BlockEntity var5 = level.getBlockEntity(pos);
		VoxelShape var10000;
		if (var5 instanceof ArmadilloBoxBlockEntity Armadillo) {
			if (!Armadillo.isClosed()) {
				var10000 = SHAPES_OPEN_SUPPORT.get(state.getValue(FACING).getOpposite());
				return var10000;
			}
		}

		var10000 = Shapes.block();
		return var10000;
	}

	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return Shapes.block();
	}

	protected boolean propagatesSkylightDown(BlockState state) {
		return false;
	}

	protected boolean hasAnalogOutputSignal(BlockState state) {
		return true;
	}

	protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction) {
		return AbstractContainerMenu.getRedstoneSignalFromBlockEntity(level.getBlockEntity(pos));
	}

	public @Nullable DyeColor getColor() {
		return this.color;
	}

	protected BlockState rotate(BlockState state, Rotation rotation) {
		return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
	}

	protected BlockState mirror(BlockState state, Mirror mirror) {
		return state.rotate(mirror.getRotation(state.getValue(FACING)));
	}

}
