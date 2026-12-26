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

public class MarketableplushiekmyBlock extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public MarketableplushiekmyBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.ANVIL).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			return switch (state.getValue(FACING)) {
				case NORTH -> Shapes.or(box(5, 0, 0, 11, 6, 11), box(5.3, 1.4, -6, 10.8, 6, 0), box(5.3, 0, 11, 10.7, 5.7, 16), box(7.3, 3, 2, 8.7, 8.7, 5), box(7.3, 3, 17, 8.7, 8.7, 22), box(7.3, -3.7, 17, 8.7, 2, 22),
						box(12.3, 1, 5, 13.7, 3.7, 10), box(3.3, 1, 2, 4.7, 3.7, 7), box(6.3, 0, 16, 9.7, 4.7, 21), box(6, 0.3, -5, 10, 1.3, 0));
				case EAST -> Shapes.or(box(5, 0, 5, 16, 6, 11), box(16, 1.4, 5.3, 22, 6, 10.8), box(0, 0, 5.3, 5, 5.7, 10.7), box(11, 3, 7.3, 14, 8.7, 8.7), box(-6, 3, 7.3, -1, 8.7, 8.7), box(-6, -3.7, 7.3, -1, 2, 8.7),
						box(6, 1, 12.3, 11, 3.7, 13.7), box(9, 1, 3.3, 14, 3.7, 4.7), box(-5, 0, 6.3, 0, 4.7, 9.7), box(16, 0.3, 6, 21, 1.3, 10));
				case WEST -> Shapes.or(box(0, 0, 5, 11, 6, 11), box(-6, 1.4, 5.2, 0, 6, 10.7), box(11, 0, 5.3, 16, 5.7, 10.7), box(2, 3, 7.3, 5, 8.7, 8.7), box(17, 3, 7.3, 22, 8.7, 8.7), box(17, -3.7, 7.3, 22, 2, 8.7), box(5, 1, 2.3, 10, 3.7, 3.7),
						box(2, 1, 11.3, 7, 3.7, 12.7), box(16, 0, 6.3, 21, 4.7, 9.7), box(-5, 0.3, 6, 0, 1.3, 10));
				default -> Shapes.or(box(5, 0, 5, 11, 6, 16), box(5.2, 1.4, 16, 10.7, 6, 22), box(5.3, 0, 0, 10.7, 5.7, 5), box(7.3, 3, 11, 8.7, 8.7, 14), box(7.3, 3, -6, 8.7, 8.7, -1), box(7.3, -3.7, -6, 8.7, 2, -1), box(2.3, 1, 6, 3.7, 3.7, 11),
						box(11.3, 1, 9, 12.7, 3.7, 14), box(6.3, 0, -5, 9.7, 4.7, 0), box(6, 0.3, 16, 10, 1.3, 21));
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