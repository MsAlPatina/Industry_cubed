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

public class PedestriansafteyrailstairBlock extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public PedestriansafteyrailstairBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.COPPER_GRATE).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			return switch (state.getValue(FACING)) {
				case NORTH -> Shapes.or(box(7.5, 0, 15.75, 8.5, 16, 16.25), box(7.25, -2.25, 15.5, 8.75, 0.75, 16.5), box(0, 16, 15.5, 15.45, 16.5, 16.5), box(15.25, 8.5, 15.5, 15.75, 16, 16.5), box(0, 8, 15.5, 15.45, 8.5, 16.5));
				case EAST -> Shapes.or(box(-0.25, 0, 7.5, 0.25, 16, 8.5), box(-0.5, -2.25, 7.25, 0.5, 0.75, 8.75), box(-0.5, 16, 0, 0.5, 16.5, 15.45), box(-0.5, 8.5, 15.25, 0.5, 16, 15.75), box(-0.5, 8, 0, 0.5, 8.5, 15.45));
				case WEST -> Shapes.or(box(15.75, 0, 7.5, 16.25, 16, 8.5), box(15.5, -2.25, 7.25, 16.5, 0.75, 8.75), box(15.5, 16, 0.55, 16.5, 16.5, 16), box(15.5, 8.5, 0.25, 16.5, 16, 0.75), box(15.5, 8, 0.55, 16.5, 8.5, 16));
				default -> Shapes.or(box(7.5, 0, -0.25, 8.5, 16, 0.25), box(7.25, -2.25, -0.5, 8.75, 0.75, 0.5), box(0.55, 16, -0.5, 16, 16.5, 0.5), box(0.25, 8.5, -0.5, 0.75, 16, 0.5), box(0.55, 8, -0.5, 16, 8.5, 0.5));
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