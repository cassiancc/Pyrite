package cc.cassian.pyrite.client;

import cc.cassian.asphodel.client.events.ClientEventDispatcher;
import cc.cassian.asphodel.client.events.ClientRegisterEvent;
import cc.cassian.pyrite.Pyrite;
import cc.cassian.pyrite.util.ModHelpers;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Collections;
import java.util.List;

import static cc.cassian.pyrite.Pyrite.MOD_ID;

public class PyriteClient implements ClientRegisterEvent {

	public static ClientEventDispatcher EVENTS = new ClientEventDispatcher(Pyrite.MOD_ID);


	public static int registerColor(BlockState state, BlockAndTintGetter view, BlockPos pos, int tintIndex) {
		if (view == null  || pos == null) return 9551193;
		return BiomeColors.getAverageGrassColor(view, pos);
	}

	public static int registerColor(ItemStack stack, int i) {
		return 9551193;
	}

	private static void addRequiredOptions(List<Component> lines, ResourceLocation id) {
		for (String requiredOption : ModHelpers.getRequiredOptions(id)) {
			var color = ModHelpers.enabled(List.of(requiredOption)) ? ChatFormatting.GREEN : ChatFormatting.RED;
			lines.add(Component.literal("  - " + requiredOption).withStyle(color));
		}
	}

	@Override
	public void onInitializeClient() {
		EVENTS.modifyItemTooltip(tooltipAccess -> {
			var stack = tooltipAccess.stack();
			var lines = tooltipAccess.lines();
			ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
			if ((Pyrite.CONFIG.disabledContentTooltip || Pyrite.CONFIG.enabledContentTooltip) && id.getNamespace().equals(MOD_ID)) {
				boolean enabled = ModHelpers.enabled(id);
				if (enabled && Pyrite.CONFIG.enabledContentTooltip) {
					lines.add(Component.translatable("config.pyrite.enabled").withStyle(ChatFormatting.GREEN));
					addRequiredOptions(lines, id);
				}
				if (!enabled && Pyrite.CONFIG.disabledContentTooltip) {
					lines.add(Component.translatable("config.pyrite.disabled").withStyle(ChatFormatting.RED));
					addRequiredOptions(lines, id);
				}
			}
		});
		Pyrite.CONFIG.registerCallback((config)->{
			LocalPlayer player = Minecraft.getInstance().player;
			if (player != null) {
				player.sendSystemMessage(Component.translatable("config.pyrite.changed").withStyle(ChatFormatting.GREEN));
			}
		});
	}
}
