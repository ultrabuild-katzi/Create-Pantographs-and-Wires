package de.mrjulsen.paw.item;

import de.mrjulsen.paw.blockentity.PantographBlockEntity;
import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.molang.MolangParser;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

public abstract class ScissorPantographItem extends PantographItem {

	protected ScissorPantographItem(Block block, Properties properties, boolean expanded) {
		super(block, properties, expanded);
	}

	@ExpectPlatform
	public static ScissorPantographItem create(Block block, Properties properties, boolean expaned) {
		throw new AssertionError();
	}
}
