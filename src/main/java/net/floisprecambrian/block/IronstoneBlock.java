package net.floisprecambrian.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class IronstoneBlock extends Block {
	public IronstoneBlock() {
		super(BlockBehaviour.Properties.of().strength(1.5f, 10f));
	}
}