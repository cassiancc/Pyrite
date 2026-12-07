package cc.cassian.pyrite.mixin;

import cc.cassian.pyrite.core.PyriteBlockTags;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.item.component.Tool;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.ArrayList;
import java.util.List;

@Mixin(ShearsItem.class)
public class ShearsItemMixin {
	//? <26.2 {
	@ModifyReturnValue(method = "createToolProperties", at = @At(value = "RETURN"))
	private static Tool extendShears(Tool original) {
		var rules = new ArrayList<>(List.of(
				Tool.Rule.overrideSpeed((PyriteBlockTags.SHEARS_EXTREME_BREAKING_SPEED), 15.0F),
				Tool.Rule.overrideSpeed((PyriteBlockTags.SHEARS_MAJOR_BREAKING_SPEED), 5.0F),
				Tool.Rule.overrideSpeed((PyriteBlockTags.SHEARS_MINOR_BREAKING_SPEED), 2.0F)
		));
		rules.addAll(original.rules());
		return new Tool(rules, original.defaultMiningSpeed(), original.damagePerBlock());
	}
	//?}
}
