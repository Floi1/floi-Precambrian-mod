package net.floisprecambrian.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class MicrobialmattBlock extends Block {
	public MicrobialmattBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.SLIME_BLOCK).strength(0.8f, 10f).friction(0.7f));
	}
}