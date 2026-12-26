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

public class BlankshroudBlock extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	public static final EnumProperty<AttachFace> FACE = FaceAttachedHorizontalDirectionalBlock.FACE;
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public BlankshroudBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.METAL).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(FACE, AttachFace.WALL));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			return switch (state.getValue(FACING)) {
				case NORTH -> switch (state.getValue(FACE)) {
					case FLOOR -> Shapes.or(box(-0.25, -16, -0.25, 2.25, -13.75, 1.25), box(-0.25, -16, 15, 2.25, -13.75, 16.25), box(13.75, -16, -0.25, 16.25, -13.75, 1.25), box(13.75, -16, 15, 16.25, -13.75, 16.25));
					case WALL -> Shapes.or(box(-0.25, -0.25, 29.75, 2.25, 1.25, 32), box(-0.25, 15, 29.75, 2.25, 16.25, 32), box(13.75, -0.25, 29.75, 16.25, 1.25, 32), box(13.75, 15, 29.75, 16.25, 16.25, 32));
					case CEILING -> Shapes.or(box(13.75, 29.75, -0.25, 16.25, 32, 1.25), box(13.75, 29.75, 15, 16.25, 32, 16.25), box(-0.25, 29.75, -0.25, 2.25, 32, 1.25), box(-0.25, 29.75, 15, 2.25, 32, 16.25));
				};
				case EAST -> switch (state.getValue(FACE)) {
					case FLOOR -> Shapes.or(box(14.75, -16, -0.25, 16.25, -13.75, 2.25), box(-0.25, -16, -0.25, 1, -13.75, 2.25), box(14.75, -16, 13.75, 16.25, -13.75, 16.25), box(-0.25, -16, 13.75, 1, -13.75, 16.25));
					case WALL -> Shapes.or(box(-16, -0.25, -0.25, -13.75, 1.25, 2.25), box(-16, 15, -0.25, -13.75, 16.25, 2.25), box(-16, -0.25, 13.75, -13.75, 1.25, 16.25), box(-16, 15, 13.75, -13.75, 16.25, 16.25));
					case CEILING -> Shapes.or(box(14.75, 29.75, 13.75, 16.25, 32, 16.25), box(-0.25, 29.75, 13.75, 1, 32, 16.25), box(14.75, 29.75, -0.25, 16.25, 32, 2.25), box(-0.25, 29.75, -0.25, 1, 32, 2.25));
				};
				case WEST -> switch (state.getValue(FACE)) {
					case FLOOR -> Shapes.or(box(-0.25, -16, 13.75, 1.25, -13.75, 16.25), box(15, -16, 13.75, 16.25, -13.75, 16.25), box(-0.25, -16, -0.25, 1.25, -13.75, 2.25), box(15, -16, -0.25, 16.25, -13.75, 2.25));
					case WALL -> Shapes.or(box(29.75, -0.25, 13.75, 32, 1.25, 16.25), box(29.75, 15, 13.75, 32, 16.25, 16.25), box(29.75, -0.25, -0.25, 32, 1.25, 2.25), box(29.75, 15, -0.25, 32, 16.25, 2.25));
					case CEILING -> Shapes.or(box(-0.25, 29.75, -0.25, 1.25, 32, 2.25), box(15, 29.75, -0.25, 16.25, 32, 2.25), box(-0.25, 29.75, 13.75, 1.25, 32, 16.25), box(15, 29.75, 13.75, 16.25, 32, 16.25));
				};
				default -> switch (state.getValue(FACE)) {
					case FLOOR -> Shapes.or(box(13.75, -16, 14.75, 16.25, -13.75, 16.25), box(13.75, -16, -0.25, 16.25, -13.75, 1), box(-0.25, -16, 14.75, 2.25, -13.75, 16.25), box(-0.25, -16, -0.25, 2.25, -13.75, 1));
					case WALL -> Shapes.or(box(13.75, -0.25, -16, 16.25, 1.25, -13.75), box(13.75, 15, -16, 16.25, 16.25, -13.75), box(-0.25, -0.25, -16, 2.25, 1.25, -13.75), box(-0.25, 15, -16, 2.25, 16.25, -13.75));
					case CEILING -> Shapes.or(box(-0.25, 29.75, 14.75, 2.25, 32, 16.25), box(-0.25, 29.75, -0.25, 2.25, 32, 1), box(13.75, 29.75, 14.75, 16.25, 32, 16.25), box(13.75, 29.75, -0.25, 16.25, 32, 1));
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