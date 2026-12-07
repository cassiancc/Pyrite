package cc.cassian.pyrite.core;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

import static cc.cassian.pyrite.Pyrite.MOD_ID;

public class PyriteBlockTags {
	public static final TagKey<Block> AZALEA_LOGS = tagKey("azalea_logs");
    public static final TagKey<Block> CHESTS = tagKey("chests");

	public static final TagKey<Block> SHEARS_EXTREME_BREAKING_SPEED = tagKey("minecraft","shears_extreme_breaking_speed");
	public static final TagKey<Block> SHEARS_MAJOR_BREAKING_SPEED = tagKey("minecraft","shears_major_breaking_speed");
	public static final TagKey<Block> SHEARS_MINOR_BREAKING_SPEED = tagKey("minecraft","shears_minor_breaking_speed");

	public static TagKey<Block> tagKey(String id) {
        return tagKey(MOD_ID, id);
    }

    public static TagKey<Block> tagKey(String namespace, String id) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(namespace, id));
    }
}
