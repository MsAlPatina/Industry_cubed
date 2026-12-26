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

public class SafetyfencerustedBlock extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public SafetyfencerustedBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.COPPER_GRATE).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			return switch (state.getValue(FACING)) {
				case NORTH -> Shapes.or(box(0, 31.25, 0, 1.75, 32, 1.175), box(-0.5, 0, 0, 1.25, 0.75, 1.425), box(1, 14, 0.75, 31.25, 14.25, 0.875), box(1, 14, 1, 31.25, 14.25, 1.125), box(1, 14, 0.75, 31.25, 14.25, 0.875),
						box(30.25, 31.25, 0, 32, 32, 1.175), box(30.25, 0, 0, 32, 0.75, 1.425), box(30.75, 0.75, 0.25, 31.5, 31.25, 1.175), box(29.75, 0.75, 0.5, 30.25, 31.25, 0.675), box(29.75, 0.75, 0.85, 30.25, 31.25, 1.025),
						box(1, 0.75, 0.85, 1.5, 31.25, 1.025), box(1, 0.75, 0.35, 1.5, 31.25, 0.525), box(0, 0.75, 0.25, 0.75, 31.25, 1.175), box(0, 0, 0, 32, 32, 2));
				case EAST -> Shapes.or(box(14.825, 31.25, 0, 16, 32, 1.75), box(14.575, 0, -0.5, 16, 0.75, 1.25), box(15.125, 14, 1, 15.25, 14.25, 31.25), box(14.875, 14, 1, 15, 14.25, 31.25), box(15.125, 14, 1, 15.25, 14.25, 31.25),
						box(14.825, 31.25, 30.25, 16, 32, 32), box(14.575, 0, 30.25, 16, 0.75, 32), box(14.825, 0.75, 30.75, 15.75, 31.25, 31.5), box(15.325, 0.75, 29.75, 15.5, 31.25, 30.25), box(14.975, 0.75, 29.75, 15.15, 31.25, 30.25),
						box(14.975, 0.75, 1, 15.15, 31.25, 1.5), box(15.475, 0.75, 1, 15.65, 31.25, 1.5), box(14.825, 0.75, 0, 15.75, 31.25, 0.75), box(14, 0, 0, 16, 32, 32));
				case WEST -> Shapes.or(box(0, 31.25, 14.25, 1.175, 32, 16), box(0, 0, 14.75, 1.425, 0.75, 16.5), box(0.75, 14, -15.25, 0.875, 14.25, 15), box(1, 14, -15.25, 1.125, 14.25, 15), box(0.75, 14, -15.25, 0.875, 14.25, 15),
						box(0, 31.25, -16, 1.175, 32, -14.25), box(0, 0, -16, 1.425, 0.75, -14.25), box(0.25, 0.75, -15.5, 1.175, 31.25, -14.75), box(0.5, 0.75, -14.25, 0.675, 31.25, -13.75), box(0.85, 0.75, -14.25, 1.025, 31.25, -13.75),
						box(0.85, 0.75, 14.5, 1.025, 31.25, 15), box(0.35, 0.75, 14.5, 0.525, 31.25, 15), box(0.25, 0.75, 15.25, 1.175, 31.25, 16), box(0, 0, -16, 2, 32, 16));
				default -> Shapes.or(box(14.25, 31.25, 14.825, 16, 32, 16), box(14.75, 0, 14.575, 16.5, 0.75, 16), box(-15.25, 14, 15.125, 15, 14.25, 15.25), box(-15.25, 14, 14.875, 15, 14.25, 15), box(-15.25, 14, 15.125, 15, 14.25, 15.25),
						box(-16, 31.25, 14.825, -14.25, 32, 16), box(-16, 0, 14.575, -14.25, 0.75, 16), box(-15.5, 0.75, 14.825, -14.75, 31.25, 15.75), box(-14.25, 0.75, 15.325, -13.75, 31.25, 15.5), box(-14.25, 0.75, 14.975, -13.75, 31.25, 15.15),
						box(14.5, 0.75, 14.975, 15, 31.25, 15.15), box(14.5, 0.75, 15.475, 15, 31.25, 15.65), box(15.25, 0.75, 14.825, 16, 31.25, 15.75), box(-16, 0, 14, 16, 32, 16));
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