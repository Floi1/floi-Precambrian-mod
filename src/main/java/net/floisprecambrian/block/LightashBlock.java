package net.floisprecambrian.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FallingBlock;

import com.mojang.serialization.MapCodec;

public class LightashBlock extends FallingBlock {
	public static final MapCodec<LightashBlock> CODEC = simpleCodec(properties -> new LightashBlock());

	public MapCodec<LightashBlock> codec() {
		return CODEC;
	}

	public LightashBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.SAND).strength(1f, 10f));
	}
}