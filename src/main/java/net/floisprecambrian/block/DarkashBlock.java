package net.floisprecambrian.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FallingBlock;

import com.mojang.serialization.MapCodec;

public class DarkashBlock extends FallingBlock {
	public static final MapCodec<DarkashBlock> CODEC = simpleCodec(properties -> new DarkashBlock());

	public MapCodec<DarkashBlock> codec() {
		return CODEC;
	}

	public DarkashBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.SAND).strength(1f, 10f));
	}
}