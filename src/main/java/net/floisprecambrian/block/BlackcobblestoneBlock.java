package net.floisprecambrian.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class BlackcobblestoneBlock extends Block {
	public BlackcobblestoneBlock() {
		super(BlockBehaviour.Properties.of().strength(3f, 10f).requiresCorrectToolForDrops());
	}
}