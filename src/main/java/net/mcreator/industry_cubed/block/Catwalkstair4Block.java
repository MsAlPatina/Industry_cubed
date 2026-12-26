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

public class Catwalkstair4Block extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public Catwalkstair4Block() {
		super(BlockBehaviour.Properties.of().sound(SoundType.CHAIN).strength(1f, 10f).friction(0.8f).jumpFactor(0.02f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			return switch (state.getValue(FACING)) {
				case NORTH -> Shapes.or(box(0, 0, 0, 16, 0.5, 1), box(0, 2, 2, 16, 2.5, 3), box(0, 4, 4, 16, 4.5, 5), box(0, 6, 6, 16, 6.5, 7), box(0, 8, 8, 16, 8.5, 9), box(0, 10, 10, 16, 10.5, 11), box(0, 12, 12, 16, 12.5, 13),
						box(0, 14, 14, 16, 14.5, 15), box(0, 16, 16, 16, 16.5, 17));
				case EAST -> Shapes.or(box(15, 0, 0, 16, 0.5, 16), box(13, 2, 0, 14, 2.5, 16), box(11, 4, 0, 12, 4.5, 16), box(9, 6, 0, 10, 6.5, 16), box(7, 8, 0, 8, 8.5, 16), box(5, 10, 0, 6, 10.5, 16), box(3, 12, 0, 4, 12.5, 16),
						box(1, 14, 0, 2, 14.5, 16), box(-1, 16, 0, 0, 16.5, 16));
				case WEST -> Shapes.or(box(0, 0, 0, 1, 0.5, 16), box(2, 2, 0, 3, 2.5, 16), box(4, 4, 0, 5, 4.5, 16), box(6, 6, 0, 7, 6.5, 16), box(8, 8, 0, 9, 8.5, 16), box(10, 10, 0, 11, 10.5, 16), box(12, 12, 0, 13, 12.5, 16),
						box(14, 14, 0, 15, 14.5, 16), box(16, 16, 0, 17, 16.5, 16));
				default -> Shapes.or(box(0, 0, 15, 16, 0.5, 16), box(0, 2, 13, 16, 2.5, 14), box(0, 4, 11, 16, 4.5, 12), box(0, 6, 9, 16, 6.5, 10), box(0, 8, 7, 16, 8.5, 8), box(0, 10, 5, 16, 10.5, 6), box(0, 12, 3, 16, 12.5, 4),
						box(0, 14, 1, 16, 14.5, 2), box(0, 16, -1, 16, 16.5, 0));
			};
		});
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return shapes.get(state);
	}

	@Override
	public boolean skipRendering(BlockState state, BlockState adjacentBlockState, Direction side) {
		return adjacentBlockState.getBlock() == this ? true : super.skipRendering(state, adjacentBlockState, side);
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