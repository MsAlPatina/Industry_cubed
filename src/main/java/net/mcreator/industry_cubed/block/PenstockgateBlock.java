package net.mcreator.industry_cubed.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.core.BlockPos;

import com.google.common.collect.ImmutableMap;

public class PenstockgateBlock extends Block {
	public static final IntegerProperty PENSTOCK_GATE = IntegerProperty.create("penstock_gate", 0, 16);
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public PenstockgateBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.GRAVEL).strength(1f, 10f).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(PENSTOCK_GATE, 16));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			if (state.getValue(PENSTOCK_GATE) == 1) {
				return box(0, 15, 0, 16, 16, 16);
			} else if (state.getValue(PENSTOCK_GATE) == 2) {
				return box(0, 14, 0, 16, 16, 16);
			} else if (state.getValue(PENSTOCK_GATE) == 3) {
				return box(0, 13, 0, 16, 16, 16);
			} else if (state.getValue(PENSTOCK_GATE) == 4) {
				return box(0, 12, 0, 16, 16, 16);
			} else if (state.getValue(PENSTOCK_GATE) == 5) {
				return box(0, 11, 0, 16, 16, 16);
			} else if (state.getValue(PENSTOCK_GATE) == 6) {
				return box(0, 10, 0, 16, 16, 16);
			} else if (state.getValue(PENSTOCK_GATE) == 7) {
				return box(0, 9, 0, 16, 16, 16);
			} else if (state.getValue(PENSTOCK_GATE) == 8) {
				return box(0, 8, 0, 16, 16, 16);
			} else if (state.getValue(PENSTOCK_GATE) == 9) {
				return box(0, 7, 0, 16, 16, 16);
			} else if (state.getValue(PENSTOCK_GATE) == 10) {
				return box(0, 6, 0, 16, 16, 16);
			} else if (state.getValue(PENSTOCK_GATE) == 11) {
				return box(0, 5, 0, 16, 16, 16);
			} else if (state.getValue(PENSTOCK_GATE) == 12) {
				return box(0, 4, 0, 16, 16, 16);
			} else if (state.getValue(PENSTOCK_GATE) == 13) {
				return box(0, 3, 0, 16, 16, 16);
			} else if (state.getValue(PENSTOCK_GATE) == 14) {
				return box(0, 2, 0, 16, 16, 16);
			} else if (state.getValue(PENSTOCK_GATE) == 15) {
				return box(0, 1, 0, 16, 16, 16);
			}
			return box(0, 0, 0, 16, 16, 16);
		});
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return shapes.get(state);
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(PENSTOCK_GATE);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return super.getStateForPlacement(context).setValue(PENSTOCK_GATE, 16);
	}
}