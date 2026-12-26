package net.mcreator.industry_cubed.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.SlabBlock;

public class RusteddiamondplatingBlock extends SlabBlock {
	public RusteddiamondplatingBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.COPPER_GRATE).strength(1f, 10f).instrument(NoteBlockInstrument.HARP));
	}
}