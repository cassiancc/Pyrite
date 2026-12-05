package cc.cassian.pyrite.compat;

import cc.cassian.pyrite.Pyrite;
import cc.cassian.pyrite.util.ModHelpers;
import cc.cassian.rrv.api.recipe.ItemView;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public class PyriteRRVPlugin {
    public static void hideStacks() {
        ItemView.excludeItems(c-> {
            var itemId = c.item().unwrapKey().orElseThrow().asphodel$identifier();
			return itemId.getNamespace().equals(Pyrite.MOD_ID) && !ModHelpers.enabled(itemId);
		});
    }
}
