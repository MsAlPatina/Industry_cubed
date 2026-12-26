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

public class ReghazardsafetyrailstairBlock extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public ReghazardsafetyrailstairBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.COPPER_GRATE).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			return switch (state.getValue(FACING)) {
				case NORTH -> Shapes.or(box(15.5, -3, 15.85, 16.25, 16.25, 16.2), box(0, -13, 15.85, 0.75, 1, 16.2), box(-3, 5.5, 15.5, 20.825, 6.25, 16.5), box(-3, -2.5, 15.5, 20.825, -2, 16.5));
				case EAST -> Shapes.or(box(-0.2, -3, 15.5, 0.15, 16.25, 16.25), box(-0.2, -13, 0, 0.15, 1, 0.75), box(-0.5, 5.5, -3, 0.5, 6.25, 20.825), box(-0.5, -2.5, -3, 0.5, -2, 20.825));
				case WEST -> Shapes.or(box(15.85, -3, -0.25, 16.2, 16.25, 0.5), box(15.85, -13, 15.25, 16.2, 1, 16), box(15.5, 5.5, -4.825, 16.5, 6.25, 19), box(15.5, -2.5, -4.825, 16.5, -2, 19));
				default -> Shapes.or(box(-0.25, -3, -0.2, 0.5, 16.25, 0.15), box(15.25, -13, -0.2, 16, 1, 0.15), box(-4.825, 5.5, -0.5, 19, 6.25, 0.5), box(-4.825, -2.5, -0.5, 19, -2, 0.5));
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