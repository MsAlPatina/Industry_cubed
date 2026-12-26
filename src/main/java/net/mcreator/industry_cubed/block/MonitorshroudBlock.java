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

public class MonitorshroudBlock extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	public static final EnumProperty<AttachFace> FACE = FaceAttachedHorizontalDirectionalBlock.FACE;
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public MonitorshroudBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.METAL).strength(1f, 10f).noCollission().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(FACE, AttachFace.WALL));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			return switch (state.getValue(FACING)) {
				case NORTH -> switch (state.getValue(FACE)) {
					case FLOOR -> Shapes.or(box(-0.25, 0.6, -0.25, 2.5, 2.85, 1.25), box(-0.25, 1, 15, 2.5, 2.85, 16.25), box(13.5, 0.6, -0.25, 16.25, 2.85, 1.25), box(13.5, 1, 15, 16.25, 2.85, 16.25), box(1.75, -0.225, 13, 14, 0.525, 13.75),
							box(1.75, -0.225, 2, 14, 0.525, 2.75), box(13.25, -0.225, 1.75, 14.25, 0.525, 14), box(1.5, -0.225, 1.75, 2.5, 0.525, 14), box(8, 0.85, 1.75, 14.75, 2.775, 2), box(1.25, 0.85, 1.75, 8, 2.775, 2),
							box(0.725, 2.65, 15, 15.225, 2.9, 17.25), box(0.1, 2.85, -1.35, 15.85, 2.925, 1.5), box(0.1, 0.625, 0.7, 1.6, 2.825, 15.05), box(0.1, 3.025, 15.25, 15.85, 3.05, 17.25), box(13.5, 0.15, 15, 16.25, 2, 16.25),
							box(14.35, 0.625, 0.7, 15.85, 2.825, 15.05), box(13.975, -0.475, 0.7, 14.45, 0.9, 15.05), box(1.35, 0.65, 0.7, 1.6, 2, 15.05), box(1.6, 1.625, 12.7, 14.35, 1.75, 14.175), box(1.35, 1.625, -0.3, 14.35, 1.825, 3.05));
					case WALL -> Shapes.or(box(-0.25, -0.25, 13.15, 2.5, 1.25, 15.4), box(-0.25, 15, 13.15, 2.5, 16.25, 15), box(13.5, -0.25, 13.15, 16.25, 1.25, 15.4), box(13.5, 15, 13.15, 16.25, 16.25, 15), box(1.75, 13, 15.475, 14, 13.75, 16.225),
							box(1.75, 2, 15.475, 14, 2.75, 16.225), box(13.25, 1.75, 15.475, 14.25, 14, 16.225), box(1.5, 1.75, 15.475, 2.5, 14, 16.225), box(8, 1.75, 13.225, 14.75, 2, 15.15), box(1.25, 1.75, 13.225, 8, 2, 15.15),
							box(0.725, 15, 13.1, 15.225, 17.25, 13.35), box(0.1, -1.35, 13.075, 15.85, 1.5, 13.15), box(0.1, 0.7, 13.175, 1.6, 15.05, 15.375), box(0.1, 15.25, 12.95, 15.85, 17.25, 12.975), box(13.5, 15, 14, 16.25, 16.25, 15.85),
							box(14.35, 0.7, 13.175, 15.85, 15.05, 15.375), box(13.975, 0.7, 15.1, 14.45, 15.05, 16.475), box(1.35, 0.7, 14, 1.6, 15.05, 15.35), box(1.6, 12.7, 14.25, 14.35, 14.175, 14.375),
							box(1.35, -0.3, 14.175, 14.35, 3.05, 14.375));
					case CEILING -> Shapes.or(box(13.5, 13.15, -0.25, 16.25, 15.4, 1.25), box(13.5, 13.15, 15, 16.25, 15, 16.25), box(-0.25, 13.15, -0.25, 2.5, 15.4, 1.25), box(-0.25, 13.15, 15, 2.5, 15, 16.25),
							box(2, 15.475, 13, 14.25, 16.225, 13.75), box(2, 15.475, 2, 14.25, 16.225, 2.75), box(1.75, 15.475, 1.75, 2.75, 16.225, 14), box(13.5, 15.475, 1.75, 14.5, 16.225, 14), box(1.25, 13.225, 1.75, 8, 15.15, 2),
							box(8, 13.225, 1.75, 14.75, 15.15, 2), box(0.775, 13.1, 15, 15.275, 13.35, 17.25), box(0.15, 13.075, -1.35, 15.9, 13.15, 1.5), box(14.4, 13.175, 0.7, 15.9, 15.375, 15.05), box(0.15, 12.95, 15.25, 15.9, 12.975, 17.25),
							box(-0.25, 14, 15, 2.5, 15.85, 16.25), box(0.15, 13.175, 0.7, 1.65, 15.375, 15.05), box(1.55, 15.1, 0.7, 2.025, 16.475, 15.05), box(14.4, 14, 0.7, 14.65, 15.35, 15.05), box(1.65, 14.25, 12.7, 14.4, 14.375, 14.175),
							box(1.65, 14.175, -0.3, 14.65, 14.375, 3.05));
				};
				case EAST -> switch (state.getValue(FACE)) {
					case FLOOR -> Shapes.or(box(14.75, 0.6, -0.25, 16.25, 2.85, 2.5), box(-0.25, 1, -0.25, 1, 2.85, 2.5), box(14.75, 0.6, 13.5, 16.25, 2.85, 16.25), box(-0.25, 1, 13.5, 1, 2.85, 16.25), box(2.25, -0.225, 1.75, 3, 0.525, 14),
							box(13.25, -0.225, 1.75, 14, 0.525, 14), box(2, -0.225, 13.25, 14.25, 0.525, 14.25), box(2, -0.225, 1.5, 14.25, 0.525, 2.5), box(14, 0.85, 8, 14.25, 2.775, 14.75), box(14, 0.85, 1.25, 14.25, 2.775, 8),
							box(-1.25, 2.65, 0.725, 1, 2.9, 15.225), box(14.5, 2.85, 0.1, 17.35, 2.925, 15.85), box(0.95, 0.625, 0.1, 15.3, 2.825, 1.6), box(-1.25, 3.025, 0.1, 0.75, 3.05, 15.85), box(-0.25, 0.15, 13.5, 1, 2, 16.25),
							box(0.95, 0.625, 14.35, 15.3, 2.825, 15.85), box(0.95, -0.475, 13.975, 15.3, 0.9, 14.45), box(0.95, 0.65, 1.35, 15.3, 2, 1.6), box(1.825, 1.625, 1.6, 3.3, 1.75, 14.35), box(12.95, 1.625, 1.35, 16.3, 1.825, 14.35));
					case WALL -> Shapes.or(box(0.6, -0.25, -0.25, 2.85, 1.25, 2.5), box(1, 15, -0.25, 2.85, 16.25, 2.5), box(0.6, -0.25, 13.5, 2.85, 1.25, 16.25), box(1, 15, 13.5, 2.85, 16.25, 16.25), box(-0.225, 13, 1.75, 0.525, 13.75, 14),
							box(-0.225, 2, 1.75, 0.525, 2.75, 14), box(-0.225, 1.75, 13.25, 0.525, 14, 14.25), box(-0.225, 1.75, 1.5, 0.525, 14, 2.5), box(0.85, 1.75, 8, 2.775, 2, 14.75), box(0.85, 1.75, 1.25, 2.775, 2, 8),
							box(2.65, 15, 0.725, 2.9, 17.25, 15.225), box(2.85, -1.35, 0.1, 2.925, 1.5, 15.85), box(0.625, 0.7, 0.1, 2.825, 15.05, 1.6), box(3.025, 15.25, 0.1, 3.05, 17.25, 15.85), box(0.15, 15, 13.5, 2, 16.25, 16.25),
							box(0.625, 0.7, 14.35, 2.825, 15.05, 15.85), box(-0.475, 0.7, 13.975, 0.9, 15.05, 14.45), box(0.65, 0.7, 1.35, 2, 15.05, 1.6), box(1.625, 12.7, 1.6, 1.75, 14.175, 14.35), box(1.625, -0.3, 1.35, 1.825, 3.05, 14.35));
					case CEILING -> Shapes.or(box(14.75, 13.15, 13.5, 16.25, 15.4, 16.25), box(-0.25, 13.15, 13.5, 1, 15, 16.25), box(14.75, 13.15, -0.25, 16.25, 15.4, 2.5), box(-0.25, 13.15, -0.25, 1, 15, 2.5),
							box(2.25, 15.475, 2, 3, 16.225, 14.25), box(13.25, 15.475, 2, 14, 16.225, 14.25), box(2, 15.475, 1.75, 14.25, 16.225, 2.75), box(2, 15.475, 13.5, 14.25, 16.225, 14.5), box(14, 13.225, 1.25, 14.25, 15.15, 8),
							box(14, 13.225, 8, 14.25, 15.15, 14.75), box(-1.25, 13.1, 0.775, 1, 13.35, 15.275), box(14.5, 13.075, 0.15, 17.35, 13.15, 15.9), box(0.95, 13.175, 14.4, 15.3, 15.375, 15.9), box(-1.25, 12.95, 0.15, 0.75, 12.975, 15.9),
							box(-0.25, 14, -0.25, 1, 15.85, 2.5), box(0.95, 13.175, 0.15, 15.3, 15.375, 1.65), box(0.95, 15.1, 1.55, 15.3, 16.475, 2.025), box(0.95, 14, 14.4, 15.3, 15.35, 14.65), box(1.825, 14.25, 1.65, 3.3, 14.375, 14.4),
							box(12.95, 14.175, 1.65, 16.3, 14.375, 14.65));
				};
				case WEST -> switch (state.getValue(FACE)) {
					case FLOOR -> Shapes.or(box(-0.25, 0.6, 13.5, 1.25, 2.85, 16.25), box(15, 1, 13.5, 16.25, 2.85, 16.25), box(-0.25, 0.6, -0.25, 1.25, 2.85, 2.5), box(15, 1, -0.25, 16.25, 2.85, 2.5), box(13, -0.225, 2, 13.75, 0.525, 14.25),
							box(2, -0.225, 2, 2.75, 0.525, 14.25), box(1.75, -0.225, 1.75, 14, 0.525, 2.75), box(1.75, -0.225, 13.5, 14, 0.525, 14.5), box(1.75, 0.85, 1.25, 2, 2.775, 8), box(1.75, 0.85, 8, 2, 2.775, 14.75),
							box(15, 2.65, 0.775, 17.25, 2.9, 15.275), box(-1.35, 2.85, 0.15, 1.5, 2.925, 15.9), box(0.7, 0.625, 14.4, 15.05, 2.825, 15.9), box(15.25, 3.025, 0.15, 17.25, 3.05, 15.9), box(15, 0.15, -0.25, 16.25, 2, 2.5),
							box(0.7, 0.625, 0.15, 15.05, 2.825, 1.65), box(0.7, -0.475, 1.55, 15.05, 0.9, 2.025), box(0.7, 0.65, 14.4, 15.05, 2, 14.65), box(12.7, 1.625, 1.65, 14.175, 1.75, 14.4), box(-0.3, 1.625, 1.65, 3.05, 1.825, 14.65));
					case WALL -> Shapes.or(box(13.15, -0.25, 13.5, 15.4, 1.25, 16.25), box(13.15, 15, 13.5, 15, 16.25, 16.25), box(13.15, -0.25, -0.25, 15.4, 1.25, 2.5), box(13.15, 15, -0.25, 15, 16.25, 2.5), box(15.475, 13, 2, 16.225, 13.75, 14.25),
							box(15.475, 2, 2, 16.225, 2.75, 14.25), box(15.475, 1.75, 1.75, 16.225, 14, 2.75), box(15.475, 1.75, 13.5, 16.225, 14, 14.5), box(13.225, 1.75, 1.25, 15.15, 2, 8), box(13.225, 1.75, 8, 15.15, 2, 14.75),
							box(13.1, 15, 0.775, 13.35, 17.25, 15.275), box(13.075, -1.35, 0.15, 13.15, 1.5, 15.9), box(13.175, 0.7, 14.4, 15.375, 15.05, 15.9), box(12.95, 15.25, 0.15, 12.975, 17.25, 15.9), box(14, 15, -0.25, 15.85, 16.25, 2.5),
							box(13.175, 0.7, 0.15, 15.375, 15.05, 1.65), box(15.1, 0.7, 1.55, 16.475, 15.05, 2.025), box(14, 0.7, 14.4, 15.35, 15.05, 14.65), box(14.25, 12.7, 1.65, 14.375, 14.175, 14.4), box(14.175, -0.3, 1.65, 14.375, 3.05, 14.65));
					case CEILING -> Shapes.or(box(-0.25, 13.15, -0.25, 1.25, 15.4, 2.5), box(15, 13.15, -0.25, 16.25, 15, 2.5), box(-0.25, 13.15, 13.5, 1.25, 15.4, 16.25), box(15, 13.15, 13.5, 16.25, 15, 16.25),
							box(13, 15.475, 1.75, 13.75, 16.225, 14), box(2, 15.475, 1.75, 2.75, 16.225, 14), box(1.75, 15.475, 13.25, 14, 16.225, 14.25), box(1.75, 15.475, 1.5, 14, 16.225, 2.5), box(1.75, 13.225, 8, 2, 15.15, 14.75),
							box(1.75, 13.225, 1.25, 2, 15.15, 8), box(15, 13.1, 0.725, 17.25, 13.35, 15.225), box(-1.35, 13.075, 0.1, 1.5, 13.15, 15.85), box(0.7, 13.175, 0.1, 15.05, 15.375, 1.6), box(15.25, 12.95, 0.1, 17.25, 12.975, 15.85),
							box(15, 14, 13.5, 16.25, 15.85, 16.25), box(0.7, 13.175, 14.35, 15.05, 15.375, 15.85), box(0.7, 15.1, 13.975, 15.05, 16.475, 14.45), box(0.7, 14, 1.35, 15.05, 15.35, 1.6), box(12.7, 14.25, 1.6, 14.175, 14.375, 14.35),
							box(-0.3, 14.175, 1.35, 3.05, 14.375, 14.35));
				};
				default -> switch (state.getValue(FACE)) {
					case FLOOR -> Shapes.or(box(13.5, 0.6, 14.75, 16.25, 2.85, 16.25), box(13.5, 1, -0.25, 16.25, 2.85, 1), box(-0.25, 0.6, 14.75, 2.5, 2.85, 16.25), box(-0.25, 1, -0.25, 2.5, 2.85, 1), box(2, -0.225, 2.25, 14.25, 0.525, 3),
							box(2, -0.225, 13.25, 14.25, 0.525, 14), box(1.75, -0.225, 2, 2.75, 0.525, 14.25), box(13.5, -0.225, 2, 14.5, 0.525, 14.25), box(1.25, 0.85, 14, 8, 2.775, 14.25), box(8, 0.85, 14, 14.75, 2.775, 14.25),
							box(0.775, 2.65, -1.25, 15.275, 2.9, 1), box(0.15, 2.85, 14.5, 15.9, 2.925, 17.35), box(14.4, 0.625, 0.95, 15.9, 2.825, 15.3), box(0.15, 3.025, -1.25, 15.9, 3.05, 0.75), box(-0.25, 0.15, -0.25, 2.5, 2, 1),
							box(0.15, 0.625, 0.95, 1.65, 2.825, 15.3), box(1.55, -0.475, 0.95, 2.025, 0.9, 15.3), box(14.4, 0.65, 0.95, 14.65, 2, 15.3), box(1.65, 1.625, 1.825, 14.4, 1.75, 3.3), box(1.65, 1.625, 12.95, 14.65, 1.825, 16.3));
					case WALL -> Shapes.or(box(13.5, -0.25, 0.6, 16.25, 1.25, 2.85), box(13.5, 15, 1, 16.25, 16.25, 2.85), box(-0.25, -0.25, 0.6, 2.5, 1.25, 2.85), box(-0.25, 15, 1, 2.5, 16.25, 2.85), box(2, 13, -0.225, 14.25, 13.75, 0.525),
							box(2, 2, -0.225, 14.25, 2.75, 0.525), box(1.75, 1.75, -0.225, 2.75, 14, 0.525), box(13.5, 1.75, -0.225, 14.5, 14, 0.525), box(1.25, 1.75, 0.85, 8, 2, 2.775), box(8, 1.75, 0.85, 14.75, 2, 2.775),
							box(0.775, 15, 2.65, 15.275, 17.25, 2.9), box(0.15, -1.35, 2.85, 15.9, 1.5, 2.925), box(14.4, 0.7, 0.625, 15.9, 15.05, 2.825), box(0.15, 15.25, 3.025, 15.9, 17.25, 3.05), box(-0.25, 15, 0.15, 2.5, 16.25, 2),
							box(0.15, 0.7, 0.625, 1.65, 15.05, 2.825), box(1.55, 0.7, -0.475, 2.025, 15.05, 0.9), box(14.4, 0.7, 0.65, 14.65, 15.05, 2), box(1.65, 12.7, 1.625, 14.4, 14.175, 1.75), box(1.65, -0.3, 1.625, 14.65, 3.05, 1.825));
					case CEILING -> Shapes.or(box(-0.25, 13.15, 14.75, 2.5, 15.4, 16.25), box(-0.25, 13.15, -0.25, 2.5, 15, 1), box(13.5, 13.15, 14.75, 16.25, 15.4, 16.25), box(13.5, 13.15, -0.25, 16.25, 15, 1),
							box(1.75, 15.475, 2.25, 14, 16.225, 3), box(1.75, 15.475, 13.25, 14, 16.225, 14), box(13.25, 15.475, 2, 14.25, 16.225, 14.25), box(1.5, 15.475, 2, 2.5, 16.225, 14.25), box(8, 13.225, 14, 14.75, 15.15, 14.25),
							box(1.25, 13.225, 14, 8, 15.15, 14.25), box(0.725, 13.1, -1.25, 15.225, 13.35, 1), box(0.1, 13.075, 14.5, 15.85, 13.15, 17.35), box(0.1, 13.175, 0.95, 1.6, 15.375, 15.3), box(0.1, 12.95, -1.25, 15.85, 12.975, 0.75),
							box(13.5, 14, -0.25, 16.25, 15.85, 1), box(14.35, 13.175, 0.95, 15.85, 15.375, 15.3), box(13.975, 15.1, 0.95, 14.45, 16.475, 15.3), box(1.35, 14, 0.95, 1.6, 15.35, 15.3), box(1.6, 14.25, 1.825, 14.35, 14.375, 3.3),
							box(1.35, 14.175, 12.95, 14.35, 14.375, 16.3));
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