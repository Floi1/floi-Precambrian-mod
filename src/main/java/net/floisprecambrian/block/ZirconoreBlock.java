package net.floisprecambrian.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class ZirconoreBlock extends Block {
	public ZirconoreBlock() {
		super(BlockBehaviour.Properties.of().strength(1.5f, 10f).requiresCorrectToolForDrops());
	}
}