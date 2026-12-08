package de.mrjulsen.paw.item.forge;

import de.mrjulsen.paw.PantographsAndWires;
import de.mrjulsen.paw.item.PantographItem;
import de.mrjulsen.paw.item.ScissorPantographItem;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import software.bernie.geckolib.model.DefaultedBlockGeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

import java.util.function.Consumer;

public class ScissorPantographItemImpl extends ScissorPantographItem {

	protected ScissorPantographItemImpl(Block block, Properties properties, boolean expanded) {
		super(block, properties, expanded);
	}

	public static ScissorPantographItem create(Block block, Properties properties, boolean expanded) {
        return new ScissorPantographItemImpl(block, properties, expanded);
	}

	@Override
	public void initializeClient(Consumer<IClientItemExtensions> consumer) {
		consumer.accept(new IClientItemExtensions() {
			private GeoItemRenderer<ScissorPantographItem> renderer = null;

			@Override
			public BlockEntityWithoutLevelRenderer getCustomRenderer() {
				if (this.renderer == null)
					this.renderer = new GeoItemRenderer<>(new DefaultedBlockGeoModel<>(new ResourceLocation(PantographsAndWires.MOD_ID, "scissor_pantograph")));

				return this.renderer;
			}
		});
	}    
}
