package net.floisprecambrian.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class HadeanportalblockBlock extends Block {
	public HadeanportalblockBlock() {
		super(BlockBehaviour.Properties.of().strength(5f, 100f).requiresCorrectToolForDrops());
	}
}