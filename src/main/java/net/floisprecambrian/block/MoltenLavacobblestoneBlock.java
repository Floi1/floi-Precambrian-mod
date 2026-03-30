package net.floisprecambrian.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class MoltenLavacobblestoneBlock extends Block {
	public MoltenLavacobblestoneBlock() {
		super(BlockBehaviour.Properties.of().strength(3f, 10f).requiresCorrectToolForDrops());
	}
}