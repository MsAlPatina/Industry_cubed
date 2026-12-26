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

public class Archrail2Block extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public Archrail2Block() {
		super(BlockBehaviour.Properties.of().sound(SoundType.GRAVEL).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			return switch (state.getValue(FACING)) {
				case NORTH ->
					Shapes.or(box(15, 0, 15, 16, 17, 16), box(0, 0, 0, 1, 17, 1), box(1, 0, 1, 2, 17, 2), box(2, 0, 2, 3, 17, 3), box(3, 0, 3, 4, 17, 4), box(4, 0, 4, 5, 17, 5), box(5, 0, 5, 6, 17, 6), box(6, 0, 6, 7, 17, 7), box(7, 0, 7, 8, 17, 8),
							box(8, 0, 8, 9, 17, 9), box(9, 0, 9, 10, 17, 10), box(10, 0, 10, 11, 17, 11), box(11, 0, 11, 12, 17, 12), box(12, 0, 12, 13, 17, 13), box(13, 0, 13, 14, 17, 14), box(14, 0, 14, 15, 17, 15), box(15, 0, 15, 16, 17, 16));
				case EAST -> Shapes.or(box(0, 0, 15, 1, 17, 16), box(15, 0, 0, 16, 17, 1), box(14, 0, 1, 15, 17, 2), box(13, 0, 2, 14, 17, 3), box(12, 0, 3, 13, 17, 4), box(11, 0, 4, 12, 17, 5), box(10, 0, 5, 11, 17, 6), box(9, 0, 6, 10, 17, 7),
						box(8, 0, 7, 9, 17, 8), box(7, 0, 8, 8, 17, 9), box(6, 0, 9, 7, 17, 10), box(5, 0, 10, 6, 17, 11), box(4, 0, 11, 5, 17, 12), box(3, 0, 12, 4, 17, 13), box(2, 0, 13, 3, 17, 14), box(1, 0, 14, 2, 17, 15),
						box(0, 0, 15, 1, 17, 16));
				case WEST -> Shapes.or(box(15, 0, 0, 16, 17, 1), box(0, 0, 15, 1, 17, 16), box(1, 0, 14, 2, 17, 15), box(2, 0, 13, 3, 17, 14), box(3, 0, 12, 4, 17, 13), box(4, 0, 11, 5, 17, 12), box(5, 0, 10, 6, 17, 11), box(6, 0, 9, 7, 17, 10),
						box(7, 0, 8, 8, 17, 9), box(8, 0, 7, 9, 17, 8), box(9, 0, 6, 10, 17, 7), box(10, 0, 5, 11, 17, 6), box(11, 0, 4, 12, 17, 5), box(12, 0, 3, 13, 17, 4), box(13, 0, 2, 14, 17, 3), box(14, 0, 1, 15, 17, 2),
						box(15, 0, 0, 16, 17, 1));
				default ->
					Shapes.or(box(0, 0, 0, 1, 17, 1), box(15, 0, 15, 16, 17, 16), box(14, 0, 14, 15, 17, 15), box(13, 0, 13, 14, 17, 14), box(12, 0, 12, 13, 17, 13), box(11, 0, 11, 12, 17, 12), box(10, 0, 10, 11, 17, 11), box(9, 0, 9, 10, 17, 10),
							box(8, 0, 8, 9, 17, 9), box(7, 0, 7, 8, 17, 8), box(6, 0, 6, 7, 17, 7), box(5, 0, 5, 6, 17, 6), box(4, 0, 4, 5, 17, 5), box(3, 0, 3, 4, 17, 4), box(2, 0, 2, 3, 17, 3), box(1, 0, 1, 2, 17, 2), box(0, 0, 0, 1, 17, 1));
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