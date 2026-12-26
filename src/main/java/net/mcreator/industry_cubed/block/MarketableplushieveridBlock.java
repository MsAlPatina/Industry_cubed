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

public class MarketableplushieveridBlock extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public MarketableplushieveridBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.ANVIL).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			return switch (state.getValue(FACING)) {
				case NORTH -> Shapes.or(box(10, 0, 2, 13, 3, 9), box(4, 0, 3, 7, 3, 11), box(1, 4, 6, 4, 7, 11), box(12.8, 4, 5.5, 15.8, 7, 10.5), box(5.6, 0, 8, 10.6, 7, 12), box(4.3, 7, 6, 12, 15, 14));
				case EAST -> Shapes.or(box(7, 0, 10, 14, 3, 13), box(5, 0, 4, 13, 3, 7), box(5, 4, 1, 10, 7, 4), box(5.5, 4, 12.8, 10.5, 7, 15.8), box(4, 0, 5.6, 8, 7, 10.6), box(2, 7, 4.3, 10, 15, 12));
				case WEST -> Shapes.or(box(2, 0, 3, 9, 3, 6), box(3, 0, 9, 11, 3, 12), box(6, 4, 12, 11, 7, 15), box(5.5, 4, 0.2, 10.5, 7, 3.2), box(8, 0, 5.4, 12, 7, 10.4), box(6, 7, 4, 14, 15, 11.7));
				default -> Shapes.or(box(3, 0, 7, 6, 3, 14), box(9, 0, 5, 12, 3, 13), box(12, 4, 5, 15, 7, 10), box(0.2, 4, 5.5, 3.2, 7, 10.5), box(5.4, 0, 4, 10.4, 7, 8), box(4, 7, 2, 11.7, 15, 10));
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

	@Override
	public boolean isSignalSource(BlockState state) {
		return true;
	}

	@Override
	public int getSignal(BlockState blockstate, BlockGetter blockAccess, BlockPos pos, Direction direction) {
		return 15;
	}
}