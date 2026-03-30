package net.floisprecambrian.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class ProterozoicportalblockBlock extends Block {
	public ProterozoicportalblockBlock() {
		super(BlockBehaviour.Properties.of().strength(5f, 100f).requiresCorrectToolForDrops());
	}
}