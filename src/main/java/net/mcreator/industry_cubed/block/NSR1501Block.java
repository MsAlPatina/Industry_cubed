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

public class NSR1501Block extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public NSR1501Block() {
		super(BlockBehaviour.Properties.of().sound(SoundType.METAL).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			return switch (state.getValue(FACING)) {
				case NORTH -> Shapes.or(box(0, -10, 0.25, 32, 15.725, 16), box(0, 16, 0.25, 32, 29, 16), box(30, 16, -9, 32, 29, 0), box(0, 16, -9, 4, 27, 0), box(4, 16, -9.25, 11, 27, -7.25), box(3, 16, -9.15, 7, 26, -7.25),
						box(3, 17.25, -9.25, 4, 25.75, -7.25), box(3, 26, -9.25, 4, 27, -7.25), box(3, 16, -9.25, 4, 17, -7.25), box(9.5, 19, -9.5, 10, 23, -9.25), box(11, 16, -8.5, 30, 27, -7.25), box(0.25, -1, -8.75, 31.75, 14, -7.25),
						box(0.25, -11, -7.825, 31.75, 28, 30.75), box(0, 14, -9, 32, 16, -8), box(0, 2.5, -9, 32, 5, -8), box(0, 1, -9, 32, 2, -8), box(0, -10, -8.675, 32, -1, -8), box(9, -1, -8.875, 23, 1, -8), box(0, -1, -8.775, 8, 1, -8),
						box(24, -1, -8.775, 32, 1, -8), box(16.25, 5, -9, 17, 14, -8), box(10, 16, -9, 12, 27, -8), box(30, 5, -9, 32, 14, -8), box(0, 5, -9, 2, 14, -8), box(0, 27, -9, 30, 29, 0), box(0.25, 27.25, -9.025, 12, 28.75, -9),
						box(12, 24, -8.75, 30, 27, 0), box(12, 23.7, -8.65, 30, 26.7, 0), box(26, 24.5, -9.975, 28, 26.5, -9.225), box(26.175, 24.675, -10.125, 27.825, 26.325, -9.375), box(26.5, 24.75, -9.225, 27.75, 26.25, -8.475),
						box(26, 24.5, -8.975, 28, 26.5, -0.225), box(1, 16, -8, 30, 23, 0), box(8, 29, -7, 31, 32, 3), box(0.5, 29, -8, 32, 30, 4), box(0.5, 29, 4, 7, 30, 13), box(22, 29, 2, 30, 31, 26), box(13, 28.25, 12, 31, 32, 27),
						box(12, 28.5, 11, 31.75, 30.25, 27.75), box(1, 29, -7, 7, 32, 12), box(8, 23, -8, 30, 27, -7), box(0, -8, -8.25, 32, 15.725, 0), box(0, 16, 16.75, 32, 29, 31), box(0, -10, 16.75, 32, 15.725, 31), box(1, -6, 31, 31, -5, 32),
						box(1, 28, 31, 31, 29, 32), box(1, 20, 31, 31, 21, 32), box(1, -10, 31, 31, -9, 32), box(0, -10, 31, 1, 29, 32), box(31, -10, 31, 32, 29, 32));
				case EAST -> Shapes.or(box(0, -10, 0, 15.75, 15.725, 32), box(0, 16, 0, 15.75, 29, 32), box(16, 16, 30, 25, 29, 32), box(16, 16, 0, 25, 27, 4), box(23.25, 16, 4, 25.25, 27, 11), box(23.25, 16, 3, 25.15, 26, 7),
						box(23.25, 17.25, 3, 25.25, 25.75, 4), box(23.25, 26, 3, 25.25, 27, 4), box(23.25, 16, 3, 25.25, 17, 4), box(25.25, 19, 9.5, 25.5, 23, 10), box(23.25, 16, 11, 24.5, 27, 30), box(23.25, -1, 0.25, 24.75, 14, 31.75),
						box(-14.75, -11, 0.25, 23.825, 28, 31.75), box(24, 14, 0, 25, 16, 32), box(24, 2.5, 0, 25, 5, 32), box(24, 1, 0, 25, 2, 32), box(24, -10, 0, 24.675, -1, 32), box(24, -1, 9, 24.875, 1, 23), box(24, -1, 0, 24.775, 1, 8),
						box(24, -1, 24, 24.775, 1, 32), box(24, 5, 16.25, 25, 14, 17), box(24, 16, 10, 25, 27, 12), box(24, 5, 30, 25, 14, 32), box(24, 5, 0, 25, 14, 2), box(16, 27, 0, 25, 29, 30), box(25, 27.25, 0.25, 25.025, 28.75, 12),
						box(16, 24, 12, 24.75, 27, 30), box(16, 23.7, 12, 24.65, 26.7, 30), box(25.225, 24.5, 26, 25.975, 26.5, 28), box(25.375, 24.675, 26.175, 26.125, 26.325, 27.825), box(24.475, 24.75, 26.5, 25.225, 26.25, 27.75),
						box(16.225, 24.5, 26, 24.975, 26.5, 28), box(16, 16, 1, 24, 23, 30), box(13, 29, 8, 23, 32, 31), box(12, 29, 0.5, 24, 30, 32), box(3, 29, 0.5, 12, 30, 7), box(-10, 29, 22, 14, 31, 30), box(-11, 28.25, 13, 4, 32, 31),
						box(-11.75, 28.5, 12, 5, 30.25, 31.75), box(4, 29, 1, 23, 32, 7), box(23, 23, 8, 24, 27, 30), box(16, -8, 0, 24.25, 15.725, 32), box(-15, 16, 0, -0.75, 29, 32), box(-15, -10, 0, -0.75, 15.725, 32),
						box(-16, -6, 1, -15, -5, 31), box(-16, 28, 1, -15, 29, 31), box(-16, 20, 1, -15, 21, 31), box(-16, -10, 1, -15, -9, 31), box(-16, -10, 0, -15, 29, 1), box(-16, -10, 31, -15, 29, 32));
				case WEST -> Shapes.or(box(0.25, -10, -16, 16, 15.725, 16), box(0.25, 16, -16, 16, 29, 16), box(-9, 16, -16, 0, 29, -14), box(-9, 16, 12, 0, 27, 16), box(-9.25, 16, 5, -7.25, 27, 12), box(-9.15, 16, 9, -7.25, 26, 13),
						box(-9.25, 17.25, 12, -7.25, 25.75, 13), box(-9.25, 26, 12, -7.25, 27, 13), box(-9.25, 16, 12, -7.25, 17, 13), box(-9.5, 19, 6, -9.25, 23, 6.5), box(-8.5, 16, -14, -7.25, 27, 5), box(-8.75, -1, -15.75, -7.25, 14, 15.75),
						box(-7.825, -11, -15.75, 30.75, 28, 15.75), box(-9, 14, -16, -8, 16, 16), box(-9, 2.5, -16, -8, 5, 16), box(-9, 1, -16, -8, 2, 16), box(-8.675, -10, -16, -8, -1, 16), box(-8.875, -1, -7, -8, 1, 7),
						box(-8.775, -1, 8, -8, 1, 16), box(-8.775, -1, -16, -8, 1, -8), box(-9, 5, -1, -8, 14, -0.25), box(-9, 16, 4, -8, 27, 6), box(-9, 5, -16, -8, 14, -14), box(-9, 5, 14, -8, 14, 16), box(-9, 27, -14, 0, 29, 16),
						box(-9.025, 27.25, 4, -9, 28.75, 15.75), box(-8.75, 24, -14, 0, 27, 4), box(-8.65, 23.7, -14, 0, 26.7, 4), box(-9.975, 24.5, -12, -9.225, 26.5, -10), box(-10.125, 24.675, -11.825, -9.375, 26.325, -10.175),
						box(-9.225, 24.75, -11.75, -8.475, 26.25, -10.5), box(-8.975, 24.5, -12, -0.225, 26.5, -10), box(-8, 16, -14, 0, 23, 15), box(-7, 29, -15, 3, 32, 8), box(-8, 29, -16, 4, 30, 15.5), box(4, 29, 9, 13, 30, 15.5),
						box(2, 29, -14, 26, 31, -6), box(12, 28.25, -15, 27, 32, 3), box(11, 28.5, -15.75, 27.75, 30.25, 4), box(-7, 29, 9, 12, 32, 15), box(-8, 23, -14, -7, 27, 8), box(-8.25, -8, -16, 0, 15.725, 16), box(16.75, 16, -16, 31, 29, 16),
						box(16.75, -10, -16, 31, 15.725, 16), box(31, -6, -15, 32, -5, 15), box(31, 28, -15, 32, 29, 15), box(31, 20, -15, 32, 21, 15), box(31, -10, -15, 32, -9, 15), box(31, -10, 15, 32, 29, 16), box(31, -10, -16, 32, 29, -15));
				default -> Shapes.or(box(-16, -10, 0, 16, 15.725, 15.75), box(-16, 16, 0, 16, 29, 15.75), box(-16, 16, 16, -14, 29, 25), box(12, 16, 16, 16, 27, 25), box(5, 16, 23.25, 12, 27, 25.25), box(9, 16, 23.25, 13, 26, 25.15),
						box(12, 17.25, 23.25, 13, 25.75, 25.25), box(12, 26, 23.25, 13, 27, 25.25), box(12, 16, 23.25, 13, 17, 25.25), box(6, 19, 25.25, 6.5, 23, 25.5), box(-14, 16, 23.25, 5, 27, 24.5), box(-15.75, -1, 23.25, 15.75, 14, 24.75),
						box(-15.75, -11, -14.75, 15.75, 28, 23.825), box(-16, 14, 24, 16, 16, 25), box(-16, 2.5, 24, 16, 5, 25), box(-16, 1, 24, 16, 2, 25), box(-16, -10, 24, 16, -1, 24.675), box(-7, -1, 24, 7, 1, 24.875),
						box(8, -1, 24, 16, 1, 24.775), box(-16, -1, 24, -8, 1, 24.775), box(-1, 5, 24, -0.25, 14, 25), box(4, 16, 24, 6, 27, 25), box(-16, 5, 24, -14, 14, 25), box(14, 5, 24, 16, 14, 25), box(-14, 27, 16, 16, 29, 25),
						box(4, 27.25, 25, 15.75, 28.75, 25.025), box(-14, 24, 16, 4, 27, 24.75), box(-14, 23.7, 16, 4, 26.7, 24.65), box(-12, 24.5, 25.225, -10, 26.5, 25.975), box(-11.825, 24.675, 25.375, -10.175, 26.325, 26.125),
						box(-11.75, 24.75, 24.475, -10.5, 26.25, 25.225), box(-12, 24.5, 16.225, -10, 26.5, 24.975), box(-14, 16, 16, 15, 23, 24), box(-15, 29, 13, 8, 32, 23), box(-16, 29, 12, 15.5, 30, 24), box(9, 29, 3, 15.5, 30, 12),
						box(-14, 29, -10, -6, 31, 14), box(-15, 28.25, -11, 3, 32, 4), box(-15.75, 28.5, -11.75, 4, 30.25, 5), box(9, 29, 4, 15, 32, 23), box(-14, 23, 23, 8, 27, 24), box(-16, -8, 16, 16, 15.725, 24.25),
						box(-16, 16, -15, 16, 29, -0.75), box(-16, -10, -15, 16, 15.725, -0.75), box(-15, -6, -16, 15, -5, -15), box(-15, 28, -16, 15, 29, -15), box(-15, 20, -16, 15, 21, -15), box(-15, -10, -16, 15, -9, -15),
						box(15, -10, -16, 16, 29, -15), box(-16, -10, -16, -15, 29, -15));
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