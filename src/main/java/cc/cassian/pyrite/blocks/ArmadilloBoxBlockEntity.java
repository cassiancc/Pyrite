package cc.cassian.pyrite.blocks;

import java.util.Objects;
import java.util.stream.IntStream;

import cc.cassian.pyrite.registry.PyriteBlockEntities;
import cc.cassian.pyrite.inventory.ArmadilloBoxMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.ContainerUser;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BarrelBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.ContainerOpenersCounter;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;

public class ArmadilloBoxBlockEntity extends RandomizableContainerBlockEntity implements WorldlyContainer {
	public static final int COLUMNS = 3;
	public static final int ROWS = 3;
	public static final int CONTAINER_SIZE = 9;
	private static final int[] SLOTS = IntStream.range(0, CONTAINER_SIZE).toArray();
	private static final Component DEFAULT_NAME = Component.translatable("container.armadilloBox");
	private NonNullList<ItemStack> itemStacks;
	private int openCount;
	private final @Nullable DyeColor color;
	private final ContainerOpenersCounter openersCounter;

	public ArmadilloBoxBlockEntity(BlockPos worldPosition, BlockState blockState) {
		this(Objects.requireNonNullElse(blockState.getBlock() instanceof ArmadilloBoxBlock ArmadilloBoxBlock ? ArmadilloBoxBlock.getColor() : null, null), worldPosition, blockState);
	}

	public ArmadilloBoxBlockEntity(DyeColor dyeColor, final BlockPos worldPosition, final BlockState blockState) {
		super(PyriteBlockEntities.ARMADILLO_BOX, worldPosition, blockState);
		this.itemStacks = NonNullList.withSize(CONTAINER_SIZE, ItemStack.EMPTY);

		this.color = dyeColor;
		this.openersCounter = new ContainerOpenersCounter() {

			protected void onOpen(Level level, BlockPos pos, BlockState state) {
				ArmadilloBoxBlockEntity.this.playSound(state, SoundEvents.SHULKER_BOX_OPEN);
				ArmadilloBoxBlockEntity.this.updateBlockState(state, true);
			}

			protected void onClose(Level level, BlockPos pos, BlockState state) {
				ArmadilloBoxBlockEntity.this.playSound(state, SoundEvents.SHULKER_BOX_CLOSE);
				ArmadilloBoxBlockEntity.this.updateBlockState(state, false);
			}

			protected void openerCountChanged(Level level, BlockPos pos, BlockState blockState, int previous, int current) {
			}

			public boolean isOwnContainer(Player player) {
				if (player.containerMenu instanceof ChestMenu) {
					Container container = ((ChestMenu)player.containerMenu).getContainer();
					return container == ArmadilloBoxBlockEntity.this;
				} else {
					return false;
				}
			}
		};
	}

	public static void tick(final Level level, final BlockPos pos, final BlockState state, final ArmadilloBoxBlockEntity blockEntity) {
		blockEntity.recheckOpen();
	}

	public void recheckOpen() {
		if (!this.remove) {
			this.openersCounter.recheckOpeners(this.getLevel(), this.getBlockPos(), this.getBlockState());
		}

	}

	public int getContainerSize() {
		return this.itemStacks.size();
	}

	public boolean triggerEvent(final int b0, final int b1) {
		if (b0 == 1) {
			this.openCount = b1;
			return true;
		} else {
			return super.triggerEvent(b0, b1);
		}
	}


	private void playSound(BlockState state, SoundEvent event) {
		Vec3i direction = state.getValue(BarrelBlock.FACING).getUnitVec3i();
		double x = (double)this.worldPosition.getX() + (double)0.5F + (double)direction.getX() / (double)2.0F;
		double y = (double)this.worldPosition.getY() + (double)0.5F + (double)direction.getY() / (double)2.0F;
		double z = (double)this.worldPosition.getZ() + (double)0.5F + (double)direction.getZ() / (double)2.0F;
		this.level.playSound(null, x, y, z, event, SoundSource.BLOCKS, 0.5F, this.level.getRandom().nextFloat() * 0.1F + 0.9F);
	}

	public void preRemoveSideEffects(final BlockPos pos, final BlockState state) {
	}

	public void startOpen(final ContainerUser containerUser) {
		if (!this.remove && !containerUser.getLivingEntity().isSpectator()) {
			if (this.openCount < 0) {
				this.openCount = 0;
			}

			++this.openCount;
			this.level.blockEvent(this.worldPosition, this.getBlockState().getBlock(), 1, this.openCount);
			if (this.openCount == 1) {
				this.level.gameEvent(containerUser.getLivingEntity(), GameEvent.CONTAINER_OPEN, this.worldPosition);
				this.level.playSound(null, this.worldPosition, SoundEvents.SHULKER_BOX_OPEN, SoundSource.BLOCKS, 0.5F, this.level.getRandom().nextFloat() * 0.1F + 0.9F);
				updateBlockState(getBlockState(), true);
			}
		}

	}

	public void stopOpen(final ContainerUser containerUser) {
		if (!this.remove && !containerUser.getLivingEntity().isSpectator()) {
			--this.openCount;
			this.level.blockEvent(this.worldPosition, this.getBlockState().getBlock(), 1, this.openCount);
			if (this.openCount <= 0) {
				this.level.gameEvent(containerUser.getLivingEntity(), GameEvent.CONTAINER_CLOSE, this.worldPosition);
				this.level.playSound(null, this.worldPosition, SoundEvents.SHULKER_BOX_CLOSE, SoundSource.BLOCKS, 0.5F, this.level.getRandom().nextFloat() * 0.1F + 0.9F);
				updateBlockState(getBlockState(), false);
			}
		}

	}

	private void updateBlockState(BlockState state, boolean isOpen) {
		this.level.setBlock(this.getBlockPos(), state.setValue(ArmadilloBoxBlock.OPEN, isOpen), 3);
	}

	protected Component getDefaultName() {
		return DEFAULT_NAME;
	}

	protected void loadAdditional(final ValueInput input) {
		super.loadAdditional(input);
		this.loadFromTag(input);
	}

	protected void saveAdditional(final ValueOutput output) {
		super.saveAdditional(output);
		if (!this.trySaveLootTable(output)) {
			ContainerHelper.saveAllItems(output, this.itemStacks, false);
		}

	}

	public void loadFromTag(final ValueInput input) {
		this.itemStacks = NonNullList.withSize(this.getContainerSize(), ItemStack.EMPTY);
		if (!this.tryLoadLootTable(input)) {
			ContainerHelper.loadAllItems(input, this.itemStacks);
		}

	}

	protected NonNullList<ItemStack> getItems() {
		return this.itemStacks;
	}

	protected void setItems(final NonNullList<ItemStack> items) {
		this.itemStacks = items;
	}

	public int[] getSlotsForFace(final Direction direction) {
		return SLOTS;
	}

	public boolean canPlaceItemThroughFace(final int slot, final ItemStack itemStack, final @Nullable Direction direction) {
		return !(Block.byItem(itemStack.getItem()) instanceof ArmadilloBoxBlock);
	}

	public boolean canTakeItemThroughFace(final int slot, final ItemStack itemStack, final Direction direction) {
		return true;
	}

	public @Nullable DyeColor getColor() {
		return this.color;
	}

	protected AbstractContainerMenu createMenu(final int containerId, final Inventory inventory) {
		return new ArmadilloBoxMenu(containerId, inventory, this);
	}

	public boolean isClosed() {
		return !getBlockState().getValue(ArmadilloBoxBlock.OPEN);
	}

}
