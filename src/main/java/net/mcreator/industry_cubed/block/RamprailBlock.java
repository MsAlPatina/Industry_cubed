package net.mcreator.industry_cubed.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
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

public class RamprailBlock extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	public static final IntegerProperty SLOPE = IntegerProperty.create("slope", 1, 8);
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public RamprailBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.GRAVEL).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(SLOPE, 1));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			if (state.getValue(SLOPE) == 1) {
				return switch (state.getValue(FACING)) {
					case NORTH -> box(-0.5, 0, 0, 0.5, 16, 16);
					case EAST -> box(0, 0, -0.5, 16, 16, 0.5);
					case WEST -> box(0, 0, 15.5, 16, 16, 16.5);
					default -> box(15.5, 0, 0, 16.5, 16, 16);
				};
			} else if (state.getValue(SLOPE) == 2) {
				return switch (state.getValue(FACING)) {
					case NORTH -> box(-0.5, 0, 0, 0.5, 16, 16);
					case EAST -> box(0, 0, -0.5, 16, 16, 0.5);
					case WEST -> box(0, 0, 15.5, 16, 16, 16.5);
					default -> box(15.5, 0, 0, 16.5, 16, 16);
				};
			} else if (state.getValue(SLOPE) == 3) {
				return switch (state.getValue(FACING)) {
					case NORTH -> box(-0.5, 0, 0, 0.5, 16, 16);
					case EAST -> box(0, 0, -0.5, 16, 16, 0.5);
					case WEST -> box(0, 0, 15.5, 16, 16, 16.5);
					default -> box(15.5, 0, 0, 16.5, 16, 16);
				};
			} else if (state.getValue(SLOPE) == 4) {
				return switch (state.getValue(FACING)) {
					case NORTH -> box(-0.5, 0, 0, 0.5, 16, 16);
					case EAST -> box(0, 0, -0.5, 16, 16, 0.5);
					case WEST -> box(0, 0, 15.5, 16, 16, 16.5);
					default -> box(15.5, 0, 0, 16.5, 16, 16);
				};
			} else if (state.getValue(SLOPE) == 5) {
				return switch (state.getValue(FACING)) {
					case NORTH -> box(-0.5, 0, 0, 0.5, 16, 16);
					case EAST -> box(0, 0, -0.5, 16, 16, 0.5);
					case WEST -> box(0, 0, 15.5, 16, 16, 16.5);
					default -> box(15.5, 0, 0, 16.5, 16, 16);
				};
			} else if (state.getValue(SLOPE) == 6) {
				return switch (state.getValue(FACING)) {
					case NORTH -> box(-0.5, 0, 0, 0.5, 16, 16);
					case EAST -> box(0, 0, -0.5, 16, 16, 0.5);
					case WEST -> box(0, 0, 15.5, 16, 16, 16.5);
					default -> box(15.5, 0, 0, 16.5, 16, 16);
				};
			} else if (state.getValue(SLOPE) == 7) {
				return switch (state.getValue(FACING)) {
					case NORTH -> box(-0.5, 0, 0, 0.5, 16, 16);
					case EAST -> box(0, 0, -0.5, 16, 16, 0.5);
					case WEST -> box(0, 0, 15.5, 16, 16, 16.5);
					default -> box(15.5, 0, 0, 16.5, 16, 16);
				};
			} else if (state.getValue(SLOPE) == 8) {
				return switch (state.getValue(FACING)) {
					case NORTH -> box(-0.5, 0, 0, 0.5, 16, 16);
					case EAST -> box(0, 0, -0.5, 16, 16, 0.5);
					case WEST -> box(0, 0, 15.5, 16, 16, 16.5);
					default -> box(15.5, 0, 0, 16.5, 16, 16);
				};
			}
			return switch (state.getValue(FACING)) {
				case NORTH -> box(0, 0, 0, 16, 16, 16);
				case EAST -> box(0, 0, 0, 16, 16, 16);
				case WEST -> box(0, 0, 0, 16, 16, 16);
				default -> box(0, 0, 0, 16, 16, 16);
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
		builder.add(FACING, SLOPE);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return super.getStateForPlacement(context).setValue(FACING, context.getHorizontalDirection().getOpposite()).setValue(SLOPE, 1);
	}

	public BlockState rotate(BlockState state, Rotation rot) {
		return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
	}

	public BlockState mirror(BlockState state, Mirror mirrorIn) {
		return state.rotate(mirrorIn.getRotation(state.getValue(FACING)));
	}
}