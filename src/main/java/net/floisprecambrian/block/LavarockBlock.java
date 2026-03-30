package net.floisprecambrian.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class LavarockBlock extends Block {
	public LavarockBlock() {
		super(BlockBehaviour.Properties.of().strength(3f, 10f).requiresCorrectToolForDrops());
	}
}