package net.mcreator.industry_cubed.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import com.google.common.collect.ImmutableMap;

public class NSRConsoleBlock extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public NSRConsoleBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.METAL).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			return switch (state.getValue(FACING)) {
				case NORTH -> Shapes.or(box(1, -11, -4, 15, 5, 19), box(1, 5, -4, 15, 31, 19), box(0, -12, 3, 16, 32, 32), box(0, -12, -5, 16, 32, 2), box(1, -16, -5, 15, -12, 31), box(0, 14, -6, 16, 32, -5), box(1, 19, -6.275, 9, 28, -6),
						box(10, 19, -6.275, 14, 28, -6), box(1, -11, -6.275, 15, -1, -6), box(0, 5.55, -6, 16, 6, -5), box(0, -3.175, -16, 16, 1, -5), box(0.075, 4, -8, 15.975, 8, 1), box(1.575, 5, -7, 2.975, 6.425, -6.25),
						box(0.575, 2.85, -10.775, 14.975, 4.775, -8.025), box(1.575, 5.225, -6, 2.975, 6.65, -5.25), box(6.825, 5.375, -5.375, 7.975, 6.8, -4.625), box(6.825, 5.6, -4.575, 7.975, 7.025, -3.825),
						box(6.825, 5.1, -6.375, 7.975, 6.525, -5.625), box(1.575, 5.6, -4.65, 2.975, 7.025, -3.9), box(0.15, -8, -7, 15.95, -5, -5), box(0.65, -6.75, -7.225, 15.7, -5.5, -7), box(1.075, 8.25, -7, 14.975, 8.475, 0),
						box(11.075, 6, -5, 11.975, 9.225, -4), box(10.325, 5.575, -6, 12.725, 7.3, -3), box(0, -12, -6, 16, 0, -5), box(5, 6, -6, 7, 14, -5), box(1.975, 6, -5.55, 4.975, 14, -4.55), box(2.975, 11, -5.825, 3.975, 14, -5.55),
						box(0, 6, -6, 2, 14, -5), box(7, 6, -5.5, 14, 7, -5), box(7, 13, -5.5, 14, 14, -5), box(7, 7, -5.1, 14, 13, -5), box(7, 7, -5.5, 8, 13, -5), box(13, 7, -5.5, 14, 13, -5), box(14, 6, -6, 16, 14, -5));
				case EAST -> Shapes.or(box(-3, -11, 1, 20, 5, 15), box(-3, 5, 1, 20, 31, 15), box(-16, -12, 0, 13, 32, 16), box(14, -12, 0, 21, 32, 16), box(-15, -16, 1, 21, -12, 15), box(21, 14, 0, 22, 32, 16), box(22, 19, 1, 22.275, 28, 9),
						box(22, 19, 10, 22.275, 28, 14), box(22, -11, 1, 22.275, -1, 15), box(21, 5.55, 0, 22, 6, 16), box(21, -3.175, 0, 32, 1, 16), box(15, 4, 0.075, 24, 8, 15.975), box(22.25, 5, 1.575, 23, 6.425, 2.975),
						box(24.025, 2.85, 0.575, 26.775, 4.775, 14.975), box(21.25, 5.225, 1.575, 22, 6.65, 2.975), box(20.625, 5.375, 6.825, 21.375, 6.8, 7.975), box(19.825, 5.6, 6.825, 20.575, 7.025, 7.975),
						box(21.625, 5.1, 6.825, 22.375, 6.525, 7.975), box(19.9, 5.6, 1.575, 20.65, 7.025, 2.975), box(21, -8, 0.15, 23, -5, 15.95), box(23, -6.75, 0.65, 23.225, -5.5, 15.7), box(16, 8.25, 1.075, 23, 8.475, 14.975),
						box(20, 6, 11.075, 21, 9.225, 11.975), box(19, 5.575, 10.325, 22, 7.3, 12.725), box(21, -12, 0, 22, 0, 16), box(21, 6, 5, 22, 14, 7), box(20.55, 6, 1.975, 21.55, 14, 4.975), box(21.55, 11, 2.975, 21.825, 14, 3.975),
						box(21, 6, 0, 22, 14, 2), box(21, 6, 7, 21.5, 7, 14), box(21, 13, 7, 21.5, 14, 14), box(21, 7, 7, 21.1, 13, 14), box(21, 7, 7, 21.5, 13, 8), box(21, 7, 13, 21.5, 13, 14), box(21, 6, 14, 22, 14, 16));
				case WEST -> Shapes.or(box(-4, -11, 1, 19, 5, 15), box(-4, 5, 1, 19, 31, 15), box(3, -12, 0, 32, 32, 16), box(-5, -12, 0, 2, 32, 16), box(-5, -16, 1, 31, -12, 15), box(-6, 14, 0, -5, 32, 16), box(-6.275, 19, 7, -6, 28, 15),
						box(-6.275, 19, 2, -6, 28, 6), box(-6.275, -11, 1, -6, -1, 15), box(-6, 5.55, 0, -5, 6, 16), box(-16, -3.175, 0, -5, 1, 16), box(-8, 4, 0.025, 1, 8, 15.925), box(-7, 5, 13.025, -6.25, 6.425, 14.425),
						box(-10.775, 2.85, 1.025, -8.025, 4.775, 15.425), box(-6, 5.225, 13.025, -5.25, 6.65, 14.425), box(-5.375, 5.375, 8.025, -4.625, 6.8, 9.175), box(-4.575, 5.6, 8.025, -3.825, 7.025, 9.175),
						box(-6.375, 5.1, 8.025, -5.625, 6.525, 9.175), box(-4.65, 5.6, 13.025, -3.9, 7.025, 14.425), box(-7, -8, 0.05, -5, -5, 15.85), box(-7.225, -6.75, 0.3, -7, -5.5, 15.35), box(-7, 8.25, 1.025, 0, 8.475, 14.925),
						box(-5, 6, 4.025, -4, 9.225, 4.925), box(-6, 5.575, 3.275, -3, 7.3, 5.675), box(-6, -12, 0, -5, 0, 16), box(-6, 6, 9, -5, 14, 11), box(-5.55, 6, 11.025, -4.55, 14, 14.025), box(-5.825, 11, 12.025, -5.55, 14, 13.025),
						box(-6, 6, 14, -5, 14, 16), box(-5.5, 6, 2, -5, 7, 9), box(-5.5, 13, 2, -5, 14, 9), box(-5.1, 7, 2, -5, 13, 9), box(-5.5, 7, 8, -5, 13, 9), box(-5.5, 7, 2, -5, 13, 3), box(-6, 6, 0, -5, 14, 2));
				default -> Shapes.or(box(1, -11, -3, 15, 5, 20), box(1, 5, -3, 15, 31, 20), box(0, -12, -16, 16, 32, 13), box(0, -12, 14, 16, 32, 21), box(1, -16, -15, 15, -12, 21), box(0, 14, 21, 16, 32, 22), box(7, 19, 22, 15, 28, 22.275),
						box(2, 19, 22, 6, 28, 22.275), box(1, -11, 22, 15, -1, 22.275), box(0, 5.55, 21, 16, 6, 22), box(0, -3.175, 21, 16, 1, 32), box(0.025, 4, 15, 15.925, 8, 24), box(13.025, 5, 22.25, 14.425, 6.425, 23),
						box(1.025, 2.85, 24.025, 15.425, 4.775, 26.775), box(13.025, 5.225, 21.25, 14.425, 6.65, 22), box(8.025, 5.375, 20.625, 9.175, 6.8, 21.375), box(8.025, 5.6, 19.825, 9.175, 7.025, 20.575),
						box(8.025, 5.1, 21.625, 9.175, 6.525, 22.375), box(13.025, 5.6, 19.9, 14.425, 7.025, 20.65), box(0.05, -8, 21, 15.85, -5, 23), box(0.3, -6.75, 23, 15.35, -5.5, 23.225), box(1.025, 8.25, 16, 14.925, 8.475, 23),
						box(4.025, 6, 20, 4.925, 9.225, 21), box(3.275, 5.575, 19, 5.675, 7.3, 22), box(0, -12, 21, 16, 0, 22), box(9, 6, 21, 11, 14, 22), box(11.025, 6, 20.55, 14.025, 14, 21.55), box(12.025, 11, 21.55, 13.025, 14, 21.825),
						box(14, 6, 21, 16, 14, 22), box(2, 6, 21, 9, 7, 21.5), box(2, 13, 21, 9, 14, 21.5), box(2, 7, 21, 9, 13, 21.1), box(8, 7, 21, 9, 13, 21.5), box(2, 7, 21, 3, 13, 21.5), box(0, 6, 21, 2, 14, 22));
			};
		});
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return shapes.get(state);
	}

	@Override
	public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
		return true;
	}

	@Override
	public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
		return 0;
	}

	@Override
	public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return Shapes.empty();
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(FACING);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return super.getStateForPlacement(context).setValue(FACING, context.getHorizontalDirection().getOpposite());
	}

	public BlockState rotate(BlockState state, Rotation rot) {
		return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
	}

	public BlockState mirror(BlockState state, Mirror mirrorIn) {
		return state.rotate(mirrorIn.getRotation(state.getValue(FACING)));
	}
}