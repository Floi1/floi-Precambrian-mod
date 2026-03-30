package net.floisprecambrian.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class ScoriaBlock extends Block {
	public ScoriaBlock() {
		super(BlockBehaviour.Properties.of().strength(1f, 10f));
	}
}