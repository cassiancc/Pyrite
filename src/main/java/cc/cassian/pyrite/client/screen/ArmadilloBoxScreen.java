package cc.cassian.pyrite.client.screen;

import cc.cassian.pyrite.Pyrite;
import cc.cassian.pyrite.inventory.ArmadilloBoxMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class ArmadilloBoxScreen extends AbstractContainerScreen<ArmadilloBoxMenu> {
	private static final Identifier CONTAINER_TEXTURE = Pyrite.of("textures/gui/container/armadillo_box.png");

	public ArmadilloBoxScreen(final ArmadilloBoxMenu menu, final Inventory inventory, final Component title) {
		super(menu, inventory, title);
	}

	@Override
	protected void init() {
		super.init();
		this.titleLabelX = (this.imageWidth - this.font.width(this.title)) / 2;

	}

	@Override
	public void extractBackground(GuiGraphicsExtractor graphics
								  //? if <26.4
			, int mouseX, int mouseY, float a
	) {
		super.extractBackground(graphics
				//? if <26.4
				, mouseX, mouseY, a
		);
		int xo = (this.width - this.imageWidth) / 2;
		int yo = (this.height - this.imageHeight) / 2;
		graphics.blit(RenderPipelines.GUI_TEXTURED, CONTAINER_TEXTURE, xo, yo, 0.0F, 0.0F, this.imageWidth, this.imageHeight, 256, 256);
	}
}
