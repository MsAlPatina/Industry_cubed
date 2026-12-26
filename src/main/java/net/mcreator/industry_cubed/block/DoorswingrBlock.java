package net.mcreator.industry_cubed.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import net.mcreator.industry_cubed.procedures.Test4OnBlockRightclickedProcedure;

import com.google.common.collect.ImmutableMap;

public class DoorswingrBlock extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	public static final BooleanProperty EAST = BlockStateProperties.EAST;
	public static final BooleanProperty SOUTH = BlockStateProperties.SOUTH;
	public static final BooleanProperty WEST = BlockStateProperties.WEST;
	public static final BooleanProperty NORTH = BlockStateProperties.NORTH;
	public static final BooleanProperty SWITCH_STATE = BooleanProperty.create("switch_state");
	public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public DoorswingrBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.GRAVEL).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(EAST, false).setValue(SOUTH, false).setValue(WEST, false).setValue(NORTH, false).setValue(SWITCH_STATE, false).setValue(POWERED, false));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			if (state.getValue(SWITCH_STATE) == true) {
				return switch (state.getValue(FACING)) {
					case NORTH -> Shapes.or(box(15.25, 0, -4, 16.75, 32, 1), box(15.1, 0, -14.5, 16.9, 9, 0.8), box(15.25, 0, -10, 16.75, 18, -4), box(15.25, 30, -10, 16.75, 32, -4), box(15.25, 0, -14.9, 16.75, 32, -10),
							box(15.15, 0, -14.7, 15.25, 18, 1), box(16.75, 0, -14.7, 16.85, 18, 1), box(16, 18, -10.05, 16.1, 30, -3.95), box(16.75, 30, -10.25, 16.85, 32, -3.75), box(15.15, 30, -10.25, 15.25, 32, -3.75),
							box(15.15, 18, -3.75, 15.25, 32, 1), box(16.75, 18, -3.75, 16.85, 32, 1), box(16.75, 18, -14.7, 16.85, 32, -10.25), box(15.15, 18, -14.7, 15.25, 32, -10.25), box(15, 13, -14, 17, 17, -12));
					case EAST -> Shapes.or(box(15, 0, 15.25, 20, 32, 16.75), box(15.2, 0, 15.1, 30.5, 9, 16.9), box(20, 0, 15.25, 26, 18, 16.75), box(20, 30, 15.25, 26, 32, 16.75), box(26, 0, 15.25, 30.9, 32, 16.75),
							box(15, 0, 15.15, 30.7, 18, 15.25), box(15, 0, 16.75, 30.7, 18, 16.85), box(19.95, 18, 16, 26.05, 30, 16.1), box(19.75, 30, 16.75, 26.25, 32, 16.85), box(19.75, 30, 15.15, 26.25, 32, 15.25),
							box(15, 18, 15.15, 19.75, 32, 15.25), box(15, 18, 16.75, 19.75, 32, 16.85), box(26.25, 18, 16.75, 30.7, 32, 16.85), box(26.25, 18, 15.15, 30.7, 32, 15.25), box(28, 13, 15, 30, 17, 17));
					case WEST -> Shapes.or(box(-4, 0, -0.75, 1, 32, 0.75), box(-14.5, 0, -0.9, 0.8, 9, 0.9), box(-10, 0, -0.75, -4, 18, 0.75), box(-10, 30, -0.75, -4, 32, 0.75), box(-14.9, 0, -0.75, -10, 32, 0.75), box(-14.7, 0, 0.75, 1, 18, 0.85),
							box(-14.7, 0, -0.85, 1, 18, -0.75), box(-10.05, 18, -0.1, -3.95, 30, 0), box(-10.25, 30, -0.85, -3.75, 32, -0.75), box(-10.25, 30, 0.75, -3.75, 32, 0.85), box(-3.75, 18, 0.75, 1, 32, 0.85),
							box(-3.75, 18, -0.85, 1, 32, -0.75), box(-14.7, 18, -0.85, -10.25, 32, -0.75), box(-14.7, 18, 0.75, -10.25, 32, 0.85), box(-14, 13, -1, -12, 17, 1));
					default -> Shapes.or(box(-0.75, 0, 15, 0.75, 32, 20), box(-0.9, 0, 15.2, 0.9, 9, 30.5), box(-0.75, 0, 20, 0.75, 18, 26), box(-0.75, 30, 20, 0.75, 32, 26), box(-0.75, 0, 26, 0.75, 32, 30.9), box(0.75, 0, 15, 0.85, 18, 30.7),
							box(-0.85, 0, 15, -0.75, 18, 30.7), box(-0.1, 18, 19.95, 0, 30, 26.05), box(-0.85, 30, 19.75, -0.75, 32, 26.25), box(0.75, 30, 19.75, 0.85, 32, 26.25), box(0.75, 18, 15, 0.85, 32, 19.75),
							box(-0.85, 18, 15, -0.75, 32, 19.75), box(-0.85, 18, 26.25, -0.75, 32, 30.7), box(0.75, 18, 26.25, 0.85, 32, 30.7), box(-1, 13, 28, 1, 17, 30));
				};
			} else if (state.getValue(SWITCH_STATE) == false) {
				return switch (state.getValue(FACING)) {
					case NORTH -> Shapes.or(box(11, 0, 0.25, 16, 32, 1.75), box(0.5, 0, 0.1, 15.8, 9, 1.9), box(5, 0, 0.25, 11, 18, 1.75), box(5, 30, 0.25, 11, 32, 1.75), box(0.1, 0, 0.25, 5, 32, 1.75), box(0.3, 0, 1.75, 16, 18, 1.85),
							box(0.3, 0, 0.15, 16, 18, 0.25), box(4.95, 18, 0.9, 11.05, 30, 1), box(4.75, 30, 0.15, 11.25, 32, 0.25), box(4.75, 30, 1.75, 11.25, 32, 1.85), box(11.25, 18, 1.75, 16, 32, 1.85), box(11.25, 18, 0.15, 16, 32, 0.25),
							box(0.3, 18, 0.15, 4.75, 32, 0.25), box(0.3, 18, 1.75, 4.75, 32, 1.85), box(1, 13, 0, 3, 17, 2));
					case EAST -> Shapes.or(box(14.25, 0, 11, 15.75, 32, 16), box(14.1, 0, 0.5, 15.9, 9, 15.8), box(14.25, 0, 5, 15.75, 18, 11), box(14.25, 30, 5, 15.75, 32, 11), box(14.25, 0, 0.1, 15.75, 32, 5), box(14.15, 0, 0.3, 14.25, 18, 16),
							box(15.75, 0, 0.3, 15.85, 18, 16), box(15, 18, 4.95, 15.1, 30, 11.05), box(15.75, 30, 4.75, 15.85, 32, 11.25), box(14.15, 30, 4.75, 14.25, 32, 11.25), box(14.15, 18, 11.25, 14.25, 32, 16),
							box(15.75, 18, 11.25, 15.85, 32, 16), box(15.75, 18, 0.3, 15.85, 32, 4.75), box(14.15, 18, 0.3, 14.25, 32, 4.75), box(14, 13, 1, 16, 17, 3));
					case WEST -> Shapes.or(box(0.25, 0, 0, 1.75, 32, 5), box(0.1, 0, 0.2, 1.9, 9, 15.5), box(0.25, 0, 5, 1.75, 18, 11), box(0.25, 30, 5, 1.75, 32, 11), box(0.25, 0, 11, 1.75, 32, 15.9), box(1.75, 0, 0, 1.85, 18, 15.7),
							box(0.15, 0, 0, 0.25, 18, 15.7), box(0.9, 18, 4.95, 1, 30, 11.05), box(0.15, 30, 4.75, 0.25, 32, 11.25), box(1.75, 30, 4.75, 1.85, 32, 11.25), box(1.75, 18, 0, 1.85, 32, 4.75), box(0.15, 18, 0, 0.25, 32, 4.75),
							box(0.15, 18, 11.25, 0.25, 32, 15.7), box(1.75, 18, 11.25, 1.85, 32, 15.7), box(0, 13, 13, 2, 17, 15));
					default -> Shapes.or(box(0, 0, 14.25, 5, 32, 15.75), box(0.2, 0, 14.1, 15.5, 9, 15.9), box(5, 0, 14.25, 11, 18, 15.75), box(5, 30, 14.25, 11, 32, 15.75), box(11, 0, 14.25, 15.9, 32, 15.75), box(0, 0, 14.15, 15.7, 18, 14.25),
							box(0, 0, 15.75, 15.7, 18, 15.85), box(4.95, 18, 15, 11.05, 30, 15.1), box(4.75, 30, 15.75, 11.25, 32, 15.85), box(4.75, 30, 14.15, 11.25, 32, 14.25), box(0, 18, 14.15, 4.75, 32, 14.25), box(0, 18, 15.75, 4.75, 32, 15.85),
							box(11.25, 18, 15.75, 15.7, 32, 15.85), box(11.25, 18, 14.15, 15.7, 32, 14.25), box(13, 13, 14, 15, 17, 16));
				};
			}
			return switch (state.getValue(FACING)) {
				case NORTH -> Shapes.or(box(11, 0, 0.25, 16, 32, 1.75), box(5, 0, 0.25, 11, 18, 1.75), box(5, 30, 0.25, 11, 32, 1.75), box(0, 0, 0.25, 5, 32, 1.75), box(-0.25, 0, 1.75, 16.25, 18, 1.85), box(-0.25, 0, 0.15, 16.25, 18, 0.25),
						box(4.95, 18, 0.9, 11.05, 30, 1), box(4.75, 30, 0.15, 11.25, 32, 0.25), box(4.75, 30, 1.75, 11.25, 32, 1.85), box(11.25, 18, 1.75, 16.25, 32, 1.85), box(11.25, 18, 0.15, 16.25, 32, 0.25), box(-0.25, 18, 0.15, 4.75, 32, 0.25),
						box(-0.25, 18, 1.75, 4.75, 32, 1.85), box(1, 13, 0, 3, 17, 2), box(0, 0, 0, 16, 16, 16));
				case EAST -> Shapes.or(box(14.25, 0, 11, 15.75, 32, 16), box(14.25, 0, 5, 15.75, 18, 11), box(14.25, 30, 5, 15.75, 32, 11), box(14.25, 0, 0, 15.75, 32, 5), box(14.15, 0, -0.25, 14.25, 18, 16.25),
						box(15.75, 0, -0.25, 15.85, 18, 16.25), box(15, 18, 4.95, 15.1, 30, 11.05), box(15.75, 30, 4.75, 15.85, 32, 11.25), box(14.15, 30, 4.75, 14.25, 32, 11.25), box(14.15, 18, 11.25, 14.25, 32, 16.25),
						box(15.75, 18, 11.25, 15.85, 32, 16.25), box(15.75, 18, -0.25, 15.85, 32, 4.75), box(14.15, 18, -0.25, 14.25, 32, 4.75), box(14, 13, 1, 16, 17, 3), box(0, 0, 0, 16, 16, 16));
				case WEST -> Shapes.or(box(0.25, 0, 0, 1.75, 32, 5), box(0.25, 0, 5, 1.75, 18, 11), box(0.25, 30, 5, 1.75, 32, 11), box(0.25, 0, 11, 1.75, 32, 16), box(1.75, 0, -0.25, 1.85, 18, 16.25), box(0.15, 0, -0.25, 0.25, 18, 16.25),
						box(0.9, 18, 4.95, 1, 30, 11.05), box(0.15, 30, 4.75, 0.25, 32, 11.25), box(1.75, 30, 4.75, 1.85, 32, 11.25), box(1.75, 18, -0.25, 1.85, 32, 4.75), box(0.15, 18, -0.25, 0.25, 32, 4.75), box(0.15, 18, 11.25, 0.25, 32, 16.25),
						box(1.75, 18, 11.25, 1.85, 32, 16.25), box(0, 13, 13, 2, 17, 15), box(0, 0, 0, 16, 16, 16));
				default -> Shapes.or(box(0, 0, 14.25, 5, 32, 15.75), box(5, 0, 14.25, 11, 18, 15.75), box(5, 30, 14.25, 11, 32, 15.75), box(11, 0, 14.25, 16, 32, 15.75), box(-0.25, 0, 14.15, 16.25, 18, 14.25), box(-0.25, 0, 15.75, 16.25, 18, 15.85),
						box(4.95, 18, 15, 11.05, 30, 15.1), box(4.75, 30, 15.75, 11.25, 32, 15.85), box(4.75, 30, 14.15, 11.25, 32, 14.25), box(-0.25, 18, 14.15, 4.75, 32, 14.25), box(-0.25, 18, 15.75, 4.75, 32, 15.85),
						box(11.25, 18, 15.75, 16.25, 32, 15.85), box(11.25, 18, 14.15, 16.25, 32, 14.25), box(13, 13, 14, 15, 17, 16), box(0, 0, 0, 16, 16, 16));
			};
		});
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return shapes.get(state);
	}

	@Override
	public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return Shapes.empty();
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(FACING, EAST, SOUTH, WEST, NORTH, SWITCH_STATE, POWERED);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return super.getStateForPlacement(context).setValue(FACING, context.getHorizontalDirection().getOpposite()).setValue(EAST, false).setValue(SOUTH, false).setValue(WEST, false).setValue(NORTH, false).setValue(SWITCH_STATE, false)
				.setValue(POWERED, false);
	}

	public BlockState rotate(BlockState state, Rotation rot) {
		return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
	}

	public BlockState mirror(BlockState state, Mirror mirrorIn) {
		return state.rotate(mirrorIn.getRotation(state.getValue(FACING)));
	}

	@Override
	public void neighborChanged(BlockState blockstate, Level world, BlockPos pos, Block neighborBlock, BlockPos fromPos, boolean moving) {
		super.neighborChanged(blockstate, world, pos, neighborBlock, fromPos, moving);
		if (world.getBestNeighborSignal(pos) > 0) {
			Test4OnBlockRightclickedProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ(), blockstate);
		} else {
			Test4OnBlockRightclickedProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ(), blockstate);
		}
	}
}