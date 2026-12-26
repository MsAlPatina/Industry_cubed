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

public class ConcreteplatformBlock extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public ConcreteplatformBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.CHAIN).strength(1f, 10f).speedFactor(0.97f).jumpFactor(0.02f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			return switch (state.getValue(FACING)) {
				case NORTH -> Shapes.or(box(0.7, 0, 15.25, 15.2, 16.2, 16.775), box(0.7, 12.85, 10.25, 15.2, 16.2, 11.025), box(0.7, 12.85, 5.25, 15.2, 16.2, 6.025), box(0.7, 0, -0.75, 15.2, 16.2, 0.775), box(15.2, 0, -0.75, 16.95, 16.2, 16.775),
						box(-1, 0, -0.75, 0.75, 16.2, 16.775), box(0, 16.225, 0, 16, 16.275, 16));
				case EAST -> Shapes.or(box(-0.775, 0, 0.7, 0.75, 16.2, 15.2), box(4.975, 12.85, 0.7, 5.75, 16.2, 15.2), box(9.975, 12.85, 0.7, 10.75, 16.2, 15.2), box(15.225, 0, 0.7, 16.75, 16.2, 15.2), box(-0.775, 0, 15.2, 16.75, 16.2, 16.95),
						box(-0.775, 0, -1, 16.75, 16.2, 0.75), box(0, 16.225, 0, 16, 16.275, 16));
				case WEST -> Shapes.or(box(15.25, 0, 0.8, 16.775, 16.2, 15.3), box(10.25, 12.85, 0.8, 11.025, 16.2, 15.3), box(5.25, 12.85, 0.8, 6.025, 16.2, 15.3), box(-0.75, 0, 0.8, 0.775, 16.2, 15.3), box(-0.75, 0, -0.95, 16.775, 16.2, 0.8),
						box(-0.75, 0, 15.25, 16.775, 16.2, 17), box(0, 16.225, 0, 16, 16.275, 16));
				default -> Shapes.or(box(0.8, 0, -0.775, 15.3, 16.2, 0.75), box(0.8, 12.85, 4.975, 15.3, 16.2, 5.75), box(0.8, 12.85, 9.975, 15.3, 16.2, 10.75), box(0.8, 0, 15.225, 15.3, 16.2, 16.75), box(-0.95, 0, -0.775, 0.8, 16.2, 16.75),
						box(15.25, 0, -0.775, 17, 16.2, 16.75), box(0, 16.225, 0, 16, 16.275, 16));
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