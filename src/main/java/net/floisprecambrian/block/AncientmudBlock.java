package net.floisprecambrian.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class AncientmudBlock extends Block {
	public AncientmudBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.MUD).strength(1f, 10f).friction(0.8f));
	}
}