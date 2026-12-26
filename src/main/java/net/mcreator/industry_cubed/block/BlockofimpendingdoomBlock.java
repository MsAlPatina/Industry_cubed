package net.mcreator.industry_cubed.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class BlockofimpendingdoomBlock extends Block {
	public BlockofimpendingdoomBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.GRAVEL).strength(1f, 10f).friction(1f).speedFactor(255f).jumpFactor(255f).instrument(NoteBlockInstrument.HARP));
	}
}