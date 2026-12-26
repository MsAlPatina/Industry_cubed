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

public class RelayboxBlock extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	public static final EnumProperty<AttachFace> FACE = FaceAttachedHorizontalDirectionalBlock.FACE;
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public RelayboxBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.METAL).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(FACE, AttachFace.WALL));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			return switch (state.getValue(FACING)) {
				case NORTH -> switch (state.getValue(FACE)) {
					case FLOOR -> Shapes.or(box(-0.25, -16, -0.25, 2.25, -8.75, 1.25), box(-0.25, -16, 15, 2.25, -8.75, 16.25), box(-0.25, -8.75, 15, 0.75, -7.75, 16.25), box(15.25, -8.75, 15, 16.25, -7.75, 16.25),
							box(15.25, -8.75, -0.25, 16.25, -7.75, 1.25), box(-0.25, -8.75, -0.25, 0.75, -7.75, 1.25), box(13.75, -16, -0.25, 16.25, -8.75, 1.25), box(13.75, -16, 15, 16.25, -8.75, 16.25), box(14.75, -14, 0.25, 14.95, -7.75, 16.25),
							box(1.05, -14, 0.25, 1.25, -7.75, 16.25), box(-0.25, -7.75, -0.25, 1.25, -7.25, 16.25), box(14.75, -7.75, -0.25, 16.25, -7.25, 16.25), box(1.25, -8.75, 0, 14.75, -8.35, 5), box(1.25, -8.75, 9.15, 14.75, -8.35, 12.75),
							box(1.75, -8.65, 4.9, 14.25, -8.6, 9.25), box(14.1, -8.75, 5, 14.75, -8.35, 9.15), box(1.25, -8.75, 5, 1.9, -8.35, 9.15), box(1.25, -8.75, 12.75, 14.75, -8.35, 16.25));
					case WALL -> Shapes.or(box(-0.25, -0.25, 24.75, 2.25, 1.25, 32), box(-0.25, 15, 24.75, 2.25, 16.25, 32), box(-0.25, 15, 23.75, 0.75, 16.25, 24.75), box(15.25, 15, 23.75, 16.25, 16.25, 24.75),
							box(15.25, -0.25, 23.75, 16.25, 1.25, 24.75), box(-0.25, -0.25, 23.75, 0.75, 1.25, 24.75), box(13.75, -0.25, 24.75, 16.25, 1.25, 32), box(13.75, 15, 24.75, 16.25, 16.25, 32), box(14.75, 0.25, 23.75, 14.95, 16.25, 30),
							box(1.05, 0.25, 23.75, 1.25, 16.25, 30), box(-0.25, -0.25, 23.25, 1.25, 16.25, 23.75), box(14.75, -0.25, 23.25, 16.25, 16.25, 23.75), box(1.25, 0, 24.35, 14.75, 5, 24.75), box(1.25, 9.15, 24.35, 14.75, 12.75, 24.75),
							box(1.75, 4.9, 24.6, 14.25, 9.25, 24.65), box(14.1, 5, 24.35, 14.75, 9.15, 24.75), box(1.25, 5, 24.35, 1.9, 9.15, 24.75), box(1.25, 12.75, 24.35, 14.75, 16.25, 24.75));
					case CEILING -> Shapes.or(box(13.75, 24.75, -0.25, 16.25, 32, 1.25), box(13.75, 24.75, 15, 16.25, 32, 16.25), box(15.25, 23.75, 15, 16.25, 24.75, 16.25), box(-0.25, 23.75, 15, 0.75, 24.75, 16.25),
							box(-0.25, 23.75, -0.25, 0.75, 24.75, 1.25), box(15.25, 23.75, -0.25, 16.25, 24.75, 1.25), box(-0.25, 24.75, -0.25, 2.25, 32, 1.25), box(-0.25, 24.75, 15, 2.25, 32, 16.25), box(1.05, 23.75, 0.25, 1.25, 30, 16.25),
							box(14.75, 23.75, 0.25, 14.95, 30, 16.25), box(14.75, 23.25, -0.25, 16.25, 23.75, 16.25), box(-0.25, 23.25, -0.25, 1.25, 23.75, 16.25), box(1.25, 24.35, 0, 14.75, 24.75, 5), box(1.25, 24.35, 9.15, 14.75, 24.75, 12.75),
							box(1.75, 24.6, 4.9, 14.25, 24.65, 9.25), box(1.25, 24.35, 5, 1.9, 24.75, 9.15), box(14.1, 24.35, 5, 14.75, 24.75, 9.15), box(1.25, 24.35, 12.75, 14.75, 24.75, 16.25));
				};
				case EAST -> switch (state.getValue(FACE)) {
					case FLOOR -> Shapes.or(box(14.75, -16, -0.25, 16.25, -8.75, 2.25), box(-0.25, -16, -0.25, 1, -8.75, 2.25), box(-0.25, -8.75, -0.25, 1, -7.75, 0.75), box(-0.25, -8.75, 15.25, 1, -7.75, 16.25),
							box(14.75, -8.75, 15.25, 16.25, -7.75, 16.25), box(14.75, -8.75, -0.25, 16.25, -7.75, 0.75), box(14.75, -16, 13.75, 16.25, -8.75, 16.25), box(-0.25, -16, 13.75, 1, -8.75, 16.25),
							box(-0.25, -14, 14.75, 15.75, -7.75, 14.95), box(-0.25, -14, 1.05, 15.75, -7.75, 1.25), box(-0.25, -7.75, -0.25, 16.25, -7.25, 1.25), box(-0.25, -7.75, 14.75, 16.25, -7.25, 16.25), box(11, -8.75, 1.25, 16, -8.35, 14.75),
							box(3.25, -8.75, 1.25, 6.85, -8.35, 14.75), box(6.75, -8.65, 1.75, 11.1, -8.6, 14.25), box(6.85, -8.75, 14.1, 11, -8.35, 14.75), box(6.85, -8.75, 1.25, 11, -8.35, 1.9), box(-0.25, -8.75, 1.25, 3.25, -8.35, 14.75));
					case WALL -> Shapes.or(box(-16, -0.25, -0.25, -8.75, 1.25, 2.25), box(-16, 15, -0.25, -8.75, 16.25, 2.25), box(-8.75, 15, -0.25, -7.75, 16.25, 0.75), box(-8.75, 15, 15.25, -7.75, 16.25, 16.25),
							box(-8.75, -0.25, 15.25, -7.75, 1.25, 16.25), box(-8.75, -0.25, -0.25, -7.75, 1.25, 0.75), box(-16, -0.25, 13.75, -8.75, 1.25, 16.25), box(-16, 15, 13.75, -8.75, 16.25, 16.25), box(-14, 0.25, 14.75, -7.75, 16.25, 14.95),
							box(-14, 0.25, 1.05, -7.75, 16.25, 1.25), box(-7.75, -0.25, -0.25, -7.25, 16.25, 1.25), box(-7.75, -0.25, 14.75, -7.25, 16.25, 16.25), box(-8.75, 0, 1.25, -8.35, 5, 14.75), box(-8.75, 9.15, 1.25, -8.35, 12.75, 14.75),
							box(-8.65, 4.9, 1.75, -8.6, 9.25, 14.25), box(-8.75, 5, 14.1, -8.35, 9.15, 14.75), box(-8.75, 5, 1.25, -8.35, 9.15, 1.9), box(-8.75, 12.75, 1.25, -8.35, 16.25, 14.75));
					case CEILING -> Shapes.or(box(14.75, 24.75, 13.75, 16.25, 32, 16.25), box(-0.25, 24.75, 13.75, 1, 32, 16.25), box(-0.25, 23.75, 15.25, 1, 24.75, 16.25), box(-0.25, 23.75, -0.25, 1, 24.75, 0.75),
							box(14.75, 23.75, -0.25, 16.25, 24.75, 0.75), box(14.75, 23.75, 15.25, 16.25, 24.75, 16.25), box(14.75, 24.75, -0.25, 16.25, 32, 2.25), box(-0.25, 24.75, -0.25, 1, 32, 2.25), box(-0.25, 23.75, 1.05, 15.75, 30, 1.25),
							box(-0.25, 23.75, 14.75, 15.75, 30, 14.95), box(-0.25, 23.25, 14.75, 16.25, 23.75, 16.25), box(-0.25, 23.25, -0.25, 16.25, 23.75, 1.25), box(11, 24.35, 1.25, 16, 24.75, 14.75), box(3.25, 24.35, 1.25, 6.85, 24.75, 14.75),
							box(6.75, 24.6, 1.75, 11.1, 24.65, 14.25), box(6.85, 24.35, 1.25, 11, 24.75, 1.9), box(6.85, 24.35, 14.1, 11, 24.75, 14.75), box(-0.25, 24.35, 1.25, 3.25, 24.75, 14.75));
				};
				case WEST -> switch (state.getValue(FACE)) {
					case FLOOR -> Shapes.or(box(-0.25, -16, 13.75, 1.25, -8.75, 16.25), box(15, -16, 13.75, 16.25, -8.75, 16.25), box(15, -8.75, 15.25, 16.25, -7.75, 16.25), box(15, -8.75, -0.25, 16.25, -7.75, 0.75),
							box(-0.25, -8.75, -0.25, 1.25, -7.75, 0.75), box(-0.25, -8.75, 15.25, 1.25, -7.75, 16.25), box(-0.25, -16, -0.25, 1.25, -8.75, 2.25), box(15, -16, -0.25, 16.25, -8.75, 2.25), box(0.25, -14, 1.05, 16.25, -7.75, 1.25),
							box(0.25, -14, 14.75, 16.25, -7.75, 14.95), box(-0.25, -7.75, 14.75, 16.25, -7.25, 16.25), box(-0.25, -7.75, -0.25, 16.25, -7.25, 1.25), box(0, -8.75, 1.25, 5, -8.35, 14.75), box(9.15, -8.75, 1.25, 12.75, -8.35, 14.75),
							box(4.9, -8.65, 1.75, 9.25, -8.6, 14.25), box(5, -8.75, 1.25, 9.15, -8.35, 1.9), box(5, -8.75, 14.1, 9.15, -8.35, 14.75), box(12.75, -8.75, 1.25, 16.25, -8.35, 14.75));
					case WALL -> Shapes.or(box(24.75, -0.25, 13.75, 32, 1.25, 16.25), box(24.75, 15, 13.75, 32, 16.25, 16.25), box(23.75, 15, 15.25, 24.75, 16.25, 16.25), box(23.75, 15, -0.25, 24.75, 16.25, 0.75),
							box(23.75, -0.25, -0.25, 24.75, 1.25, 0.75), box(23.75, -0.25, 15.25, 24.75, 1.25, 16.25), box(24.75, -0.25, -0.25, 32, 1.25, 2.25), box(24.75, 15, -0.25, 32, 16.25, 2.25), box(23.75, 0.25, 1.05, 30, 16.25, 1.25),
							box(23.75, 0.25, 14.75, 30, 16.25, 14.95), box(23.25, -0.25, 14.75, 23.75, 16.25, 16.25), box(23.25, -0.25, -0.25, 23.75, 16.25, 1.25), box(24.35, 0, 1.25, 24.75, 5, 14.75), box(24.35, 9.15, 1.25, 24.75, 12.75, 14.75),
							box(24.6, 4.9, 1.75, 24.65, 9.25, 14.25), box(24.35, 5, 1.25, 24.75, 9.15, 1.9), box(24.35, 5, 14.1, 24.75, 9.15, 14.75), box(24.35, 12.75, 1.25, 24.75, 16.25, 14.75));
					case CEILING -> Shapes.or(box(-0.25, 24.75, -0.25, 1.25, 32, 2.25), box(15, 24.75, -0.25, 16.25, 32, 2.25), box(15, 23.75, -0.25, 16.25, 24.75, 0.75), box(15, 23.75, 15.25, 16.25, 24.75, 16.25),
							box(-0.25, 23.75, 15.25, 1.25, 24.75, 16.25), box(-0.25, 23.75, -0.25, 1.25, 24.75, 0.75), box(-0.25, 24.75, 13.75, 1.25, 32, 16.25), box(15, 24.75, 13.75, 16.25, 32, 16.25), box(0.25, 23.75, 14.75, 16.25, 30, 14.95),
							box(0.25, 23.75, 1.05, 16.25, 30, 1.25), box(-0.25, 23.25, -0.25, 16.25, 23.75, 1.25), box(-0.25, 23.25, 14.75, 16.25, 23.75, 16.25), box(0, 24.35, 1.25, 5, 24.75, 14.75), box(9.15, 24.35, 1.25, 12.75, 24.75, 14.75),
							box(4.9, 24.6, 1.75, 9.25, 24.65, 14.25), box(5, 24.35, 14.1, 9.15, 24.75, 14.75), box(5, 24.35, 1.25, 9.15, 24.75, 1.9), box(12.75, 24.35, 1.25, 16.25, 24.75, 14.75));
				};
				default -> switch (state.getValue(FACE)) {
					case FLOOR -> Shapes.or(box(13.75, -16, 14.75, 16.25, -8.75, 16.25), box(13.75, -16, -0.25, 16.25, -8.75, 1), box(15.25, -8.75, -0.25, 16.25, -7.75, 1), box(-0.25, -8.75, -0.25, 0.75, -7.75, 1),
							box(-0.25, -8.75, 14.75, 0.75, -7.75, 16.25), box(15.25, -8.75, 14.75, 16.25, -7.75, 16.25), box(-0.25, -16, 14.75, 2.25, -8.75, 16.25), box(-0.25, -16, -0.25, 2.25, -8.75, 1), box(1.05, -14, -0.25, 1.25, -7.75, 15.75),
							box(14.75, -14, -0.25, 14.95, -7.75, 15.75), box(14.75, -7.75, -0.25, 16.25, -7.25, 16.25), box(-0.25, -7.75, -0.25, 1.25, -7.25, 16.25), box(1.25, -8.75, 11, 14.75, -8.35, 16), box(1.25, -8.75, 3.25, 14.75, -8.35, 6.85),
							box(1.75, -8.65, 6.75, 14.25, -8.6, 11.1), box(1.25, -8.75, 6.85, 1.9, -8.35, 11), box(14.1, -8.75, 6.85, 14.75, -8.35, 11), box(1.25, -8.75, -0.25, 14.75, -8.35, 3.25));
					case WALL -> Shapes.or(box(13.75, -0.25, -16, 16.25, 1.25, -8.75), box(13.75, 15, -16, 16.25, 16.25, -8.75), box(15.25, 15, -8.75, 16.25, 16.25, -7.75), box(-0.25, 15, -8.75, 0.75, 16.25, -7.75),
							box(-0.25, -0.25, -8.75, 0.75, 1.25, -7.75), box(15.25, -0.25, -8.75, 16.25, 1.25, -7.75), box(-0.25, -0.25, -16, 2.25, 1.25, -8.75), box(-0.25, 15, -16, 2.25, 16.25, -8.75), box(1.05, 0.25, -14, 1.25, 16.25, -7.75),
							box(14.75, 0.25, -14, 14.95, 16.25, -7.75), box(14.75, -0.25, -7.75, 16.25, 16.25, -7.25), box(-0.25, -0.25, -7.75, 1.25, 16.25, -7.25), box(1.25, 0, -8.75, 14.75, 5, -8.35), box(1.25, 9.15, -8.75, 14.75, 12.75, -8.35),
							box(1.75, 4.9, -8.65, 14.25, 9.25, -8.6), box(1.25, 5, -8.75, 1.9, 9.15, -8.35), box(14.1, 5, -8.75, 14.75, 9.15, -8.35), box(1.25, 12.75, -8.75, 14.75, 16.25, -8.35));
					case CEILING -> Shapes.or(box(-0.25, 24.75, 14.75, 2.25, 32, 16.25), box(-0.25, 24.75, -0.25, 2.25, 32, 1), box(-0.25, 23.75, -0.25, 0.75, 24.75, 1), box(15.25, 23.75, -0.25, 16.25, 24.75, 1),
							box(15.25, 23.75, 14.75, 16.25, 24.75, 16.25), box(-0.25, 23.75, 14.75, 0.75, 24.75, 16.25), box(13.75, 24.75, 14.75, 16.25, 32, 16.25), box(13.75, 24.75, -0.25, 16.25, 32, 1), box(14.75, 23.75, -0.25, 14.95, 30, 15.75),
							box(1.05, 23.75, -0.25, 1.25, 30, 15.75), box(-0.25, 23.25, -0.25, 1.25, 23.75, 16.25), box(14.75, 23.25, -0.25, 16.25, 23.75, 16.25), box(1.25, 24.35, 11, 14.75, 24.75, 16), box(1.25, 24.35, 3.25, 14.75, 24.75, 6.85),
							box(1.75, 24.6, 6.75, 14.25, 24.65, 11.1), box(14.1, 24.35, 6.85, 14.75, 24.75, 11), box(1.25, 24.35, 6.85, 1.9, 24.75, 11), box(1.25, 24.35, -0.25, 14.75, 24.75, 3.25));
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