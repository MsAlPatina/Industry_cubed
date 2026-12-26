package net.mcreator.industry_cubed.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import com.google.common.collect.ImmutableMap;

public class RustedraillayingdownBlock extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	public static final EnumProperty<AttachFace> FACE = FaceAttachedHorizontalDirectionalBlock.FACE;
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public RustedraillayingdownBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.COPPER_GRATE).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(FACE, AttachFace.WALL));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			return switch (state.getValue(FACING)) {
				case NORTH -> switch (state.getValue(FACE)) {
					case FLOOR -> Shapes.or(box(7.5, 0, 15.75, 8.5, 16, 16.25), box(7.25, -2.25, 15.5, 8.75, 0.75, 16.5), box(0, 16, 15.5, 16, 16.5, 16.5), box(0, 8, 15.5, 16, 8.5, 16.5));
					case WALL -> Shapes.or(box(7.5, 15.75, 0, 8.5, 16.25, 16), box(7.25, 15.5, 15.25, 8.75, 16.5, 18.25), box(0, 15.5, -0.5, 16, 16.5, 0), box(0, 15.5, 7.5, 16, 16.5, 8));
					case CEILING -> Shapes.or(box(7.5, 0, 15.75, 8.5, 16, 16.25), box(7.25, 15.25, 15.5, 8.75, 18.25, 16.5), box(0, -0.5, 15.5, 16, 0, 16.5), box(0, 7.5, 15.5, 16, 8, 16.5));
				};
				case EAST -> switch (state.getValue(FACE)) {
					case FLOOR -> Shapes.or(box(-0.25, 0, 7.5, 0.25, 16, 8.5), box(-0.5, -2.25, 7.25, 0.5, 0.75, 8.75), box(-0.5, 16, 0, 0.5, 16.5, 16), box(-0.5, 8, 0, 0.5, 8.5, 16));
					case WALL -> Shapes.or(box(0, 15.75, 7.5, 16, 16.25, 8.5), box(-2.25, 15.5, 7.25, 0.75, 16.5, 8.75), box(16, 15.5, 0, 16.5, 16.5, 16), box(8, 15.5, 0, 8.5, 16.5, 16));
					case CEILING -> Shapes.or(box(-0.25, 0, 7.5, 0.25, 16, 8.5), box(-0.5, 15.25, 7.25, 0.5, 18.25, 8.75), box(-0.5, -0.5, 0, 0.5, 0, 16), box(-0.5, 7.5, 0, 0.5, 8, 16));
				};
				case WEST -> switch (state.getValue(FACE)) {
					case FLOOR -> Shapes.or(box(15.75, 0, 7.5, 16.25, 16, 8.5), box(15.5, -2.25, 7.25, 16.5, 0.75, 8.75), box(15.5, 16, 0, 16.5, 16.5, 16), box(15.5, 8, 0, 16.5, 8.5, 16));
					case WALL -> Shapes.or(box(0, 15.75, 7.5, 16, 16.25, 8.5), box(15.25, 15.5, 7.25, 18.25, 16.5, 8.75), box(-0.5, 15.5, 0, 0, 16.5, 16), box(7.5, 15.5, 0, 8, 16.5, 16));
					case CEILING -> Shapes.or(box(15.75, 0, 7.5, 16.25, 16, 8.5), box(15.5, 15.25, 7.25, 16.5, 18.25, 8.75), box(15.5, -0.5, 0, 16.5, 0, 16), box(15.5, 7.5, 0, 16.5, 8, 16));
				};
				default -> switch (state.getValue(FACE)) {
					case FLOOR -> Shapes.or(box(7.5, 0, -0.25, 8.5, 16, 0.25), box(7.25, -2.25, -0.5, 8.75, 0.75, 0.5), box(0, 16, -0.5, 16, 16.5, 0.5), box(0, 8, -0.5, 16, 8.5, 0.5));
					case WALL -> Shapes.or(box(7.5, 15.75, 0, 8.5, 16.25, 16), box(7.25, 15.5, -2.25, 8.75, 16.5, 0.75), box(0, 15.5, 16, 16, 16.5, 16.5), box(0, 15.5, 8, 16, 16.5, 8.5));
					case CEILING -> Shapes.or(box(7.5, 0, -0.25, 8.5, 16, 0.25), box(7.25, 15.25, -0.5, 8.75, 18.25, 0.5), box(0, -0.5, -0.5, 16, 0, 0.5), box(0, 7.5, -0.5, 16, 8, 0.5));
				};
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
		builder.add(FACING, FACE);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return super.getStateForPlacement(context).setValue(FACE, faceForDirection(context.getNearestLookingDirection())).setValue(FACING, context.getHorizontalDirection().getOpposite());
	}

	public BlockState rotate(BlockState state, Rotation rot) {
		return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
	}

	public BlockState mirror(BlockState state, Mirror mirrorIn) {
		return state.rotate(mirrorIn.getRotation(state.getValue(FACING)));
	}

	private AttachFace faceForDirection(Direction direction) {
		if (direction.getAxis() == Direction.Axis.Y)
			return direction == Direction.UP ? AttachFace.CEILING : AttachFace.FLOOR;
		else
			return AttachFace.WALL;
	}
}