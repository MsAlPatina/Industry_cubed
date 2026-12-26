package net.mcreator.industry_cubed.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.IronBarsBlock;

public class LateralgratingBlock extends IronBarsBlock {
	public LateralgratingBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.COPPER).strength(1f, 10f).instrument(NoteBlockInstrument.HARP));
	}
}