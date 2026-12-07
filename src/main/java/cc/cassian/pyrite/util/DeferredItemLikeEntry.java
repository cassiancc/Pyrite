//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package cc.cassian.pyrite.util;

import cc.cassian.asphodel.references.BlockItemId;
import cc.cassian.asphodel.references.Identifiable;
import cc.cassian.asphodel.util.ItemLikeEntry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

/** @deprecated */
@Deprecated
public record DeferredItemLikeEntry<T extends ItemLike>(Registry<T> registry, ResourceLocation id) implements ItemLike, Identifiable {
	public DeferredItemLikeEntry(ItemLikeEntry<Block> bars) {
		this((Registry<T>) BuiltInRegistries.BLOCK, bars.blockKey().location());
	}

	public Item asItem() {
		return this.get().asItem();
	}

	public T get() {
		return registry.get(id);
	}

	public ResourceLocation identifier() {
		return this.id;
	}

	public ResourceLocation asphodel$identifier() {
		return this.id;
	}

	public ResourceLocation id() {
		return this.asphodel$identifier();
	}

	public String getNamespace() {
		return this.asphodel$identifier().getNamespace();
	}

	public String getPath() {
		return this.asphodel$identifier().getPath();
	}

	public boolean isVanilla() {
		return this.id().getNamespace().equals("minecraft");
	}

	public boolean is(ItemStack heldItem) {
		return heldItem.is(this.get().asItem());
	}

	public ResourceKey<Block> blockKey() {
		return ResourceKey.create(Registries.BLOCK, this.id());
	}

	public ResourceKey<Item> itemKey() {
		return ResourceKey.create(Registries.ITEM, this.id());
	}

	public BlockItemId blockItemId() {
		return new BlockItemId(this.blockKey(), this.itemKey());
	}

	public BlockState defaultBlockState() {
		ItemLike var2 = this.get();
		if (var2 instanceof Block block) {
			return block.defaultBlockState();
		} else {
			throw new IllegalStateException("Cannot call defaultBlockState on %s, as it is not a Block.".formatted(this.id));
		}
	}

	public ItemStack getDefaultInstance() {
		return this.get().asItem().getDefaultInstance();
	}

	public String toString() {
		return this.asphodel$identifier().toString();
	}
}
