package net.floisprecambrian.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class MeteoriticironBlock extends Block {
	public MeteoriticironBlock() {
		super(BlockBehaviour.Properties.of().strength(2f, 100f).requiresCorrectToolForDrops());
	}
}