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

public class ElectricalcabinetframeBlock extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public ElectricalcabinetframeBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.METAL).strength(1f, 10f).noCollission().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			return switch (state.getValue(FACING)) {
				case NORTH -> Shapes.or(box(-0.25, 0, 0, 16, 1, 1.25), box(-0.25, 0, 14.75, 16, 1, 16), box(14.75, 0, 0.75, 16, 1, 15.25), box(-0.25, 0, 0.75, 1.25, 1, 15.25), box(0.75, 31, 0.75, 15.25, 31.25, 15.25),
						box(-0.25, 14, 0.75, 1.25, 15, 15.25), box(14.75, 14, 0.75, 16, 15, 15.25), box(-0.25, 14, 14.75, 16, 15, 16), box(-0.25, 1, 14.75, 1.25, 14, 16), box(-0.25, 1, 0, 1.25, 14, 1.25), box(14.75, 1, 0, 16, 14, 1.25),
						box(14.75, 1, 14.75, 16, 14, 16), box(-0.25, 14, 0, 16, 15, 1.25), box(-0.25, 31, 0, 16, 31.75, 1.5), box(14.75, 16, 14.75, 16, 31, 16), box(14.75, 16, 0, 16, 31, 1.25), box(-0.25, 16, 0, 1.25, 31, 1.25),
						box(-0.25, 16, 14.75, 1.25, 31, 16), box(-0.25, 31, 14.75, 16, 31.75, 16), box(14.75, 31, 0.75, 16, 31.75, 15.25), box(-0.25, 31, 0.75, 1.25, 31.75, 15.25), box(-0.25, 15, 0.75, 1.25, 16, 15.25),
						box(14.75, 15, 0.75, 16, 16, 15.25), box(-0.25, 15, 14.75, 16, 16, 16), box(-0.25, 15, 0, 16, 16, 1.25));
				case EAST -> Shapes.or(box(14.75, 0, -0.25, 16, 1, 16), box(0, 0, -0.25, 1.25, 1, 16), box(0.75, 0, 14.75, 15.25, 1, 16), box(0.75, 0, -0.25, 15.25, 1, 1.25), box(0.75, 31, 0.75, 15.25, 31.25, 15.25),
						box(0.75, 14, -0.25, 15.25, 15, 1.25), box(0.75, 14, 14.75, 15.25, 15, 16), box(0, 14, -0.25, 1.25, 15, 16), box(0, 1, -0.25, 1.25, 14, 1.25), box(14.75, 1, -0.25, 16, 14, 1.25), box(14.75, 1, 14.75, 16, 14, 16),
						box(0, 1, 14.75, 1.25, 14, 16), box(14.75, 14, -0.25, 16, 15, 16), box(14.5, 31, -0.25, 16, 31.75, 16), box(0, 16, 14.75, 1.25, 31, 16), box(14.75, 16, 14.75, 16, 31, 16), box(14.75, 16, -0.25, 16, 31, 1.25),
						box(0, 16, -0.25, 1.25, 31, 1.25), box(0, 31, -0.25, 1.25, 31.75, 16), box(0.75, 31, 14.75, 15.25, 31.75, 16), box(0.75, 31, -0.25, 15.25, 31.75, 1.25), box(0.75, 15, -0.25, 15.25, 16, 1.25),
						box(0.75, 15, 14.75, 15.25, 16, 16), box(0, 15, -0.25, 1.25, 16, 16), box(14.75, 15, -0.25, 16, 16, 16));
				case WEST -> Shapes.or(box(0, 0, 0, 1.25, 1, 16.25), box(14.75, 0, 0, 16, 1, 16.25), box(0.75, 0, 0, 15.25, 1, 1.25), box(0.75, 0, 14.75, 15.25, 1, 16.25), box(0.75, 31, 0.75, 15.25, 31.25, 15.25),
						box(0.75, 14, 14.75, 15.25, 15, 16.25), box(0.75, 14, 0, 15.25, 15, 1.25), box(14.75, 14, 0, 16, 15, 16.25), box(14.75, 1, 14.75, 16, 14, 16.25), box(0, 1, 14.75, 1.25, 14, 16.25), box(0, 1, 0, 1.25, 14, 1.25),
						box(14.75, 1, 0, 16, 14, 1.25), box(0, 14, 0, 1.25, 15, 16.25), box(0, 31, 0, 1.5, 31.75, 16.25), box(14.75, 16, 0, 16, 31, 1.25), box(0, 16, 0, 1.25, 31, 1.25), box(0, 16, 14.75, 1.25, 31, 16.25),
						box(14.75, 16, 14.75, 16, 31, 16.25), box(14.75, 31, 0, 16, 31.75, 16.25), box(0.75, 31, 0, 15.25, 31.75, 1.25), box(0.75, 31, 14.75, 15.25, 31.75, 16.25), box(0.75, 15, 14.75, 15.25, 16, 16.25),
						box(0.75, 15, 0, 15.25, 16, 1.25), box(14.75, 15, 0, 16, 16, 16.25), box(0, 15, 0, 1.25, 16, 16.25));
				default -> Shapes.or(box(0, 0, 14.75, 16.25, 1, 16), box(0, 0, 0, 16.25, 1, 1.25), box(0, 0, 0.75, 1.25, 1, 15.25), box(14.75, 0, 0.75, 16.25, 1, 15.25), box(0.75, 31, 0.75, 15.25, 31.25, 15.25),
						box(14.75, 14, 0.75, 16.25, 15, 15.25), box(0, 14, 0.75, 1.25, 15, 15.25), box(0, 14, 0, 16.25, 15, 1.25), box(14.75, 1, 0, 16.25, 14, 1.25), box(14.75, 1, 14.75, 16.25, 14, 16), box(0, 1, 14.75, 1.25, 14, 16),
						box(0, 1, 0, 1.25, 14, 1.25), box(0, 14, 14.75, 16.25, 15, 16), box(0, 31, 14.5, 16.25, 31.75, 16), box(0, 16, 0, 1.25, 31, 1.25), box(0, 16, 14.75, 1.25, 31, 16), box(14.75, 16, 14.75, 16.25, 31, 16),
						box(14.75, 16, 0, 16.25, 31, 1.25), box(0, 31, 0, 16.25, 31.75, 1.25), box(0, 31, 0.75, 1.25, 31.75, 15.25), box(14.75, 31, 0.75, 16.25, 31.75, 15.25), box(14.75, 15, 0.75, 16.25, 16, 15.25), box(0, 15, 0.75, 1.25, 16, 15.25),
						box(0, 15, 0, 16.25, 16, 1.25), box(0, 15, 14.75, 16.25, 16, 16));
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