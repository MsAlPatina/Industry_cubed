package net.mcreator.industry_cubed.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionResult;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import net.mcreator.industry_cubed.procedures.RampbaseOnBlockRightclickedProcedure;

import com.google.common.collect.ImmutableMap;

public class RampbaseBlock extends Block {
	public static final DirectionProperty FACING = DirectionalBlock.FACING;
	public static final IntegerProperty SLOPE = IntegerProperty.create("slope", 1, 8);
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public RampbaseBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.GRAVEL).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(SLOPE, 1));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			if (state.getValue(SLOPE) == 1) {
				return switch (state.getValue(FACING)) {
					case NORTH -> box(0, 0, 0, 16, 2, 16);
					case EAST -> box(0, 0, 0, 16, 2, 16);
					case WEST -> box(0, 0, 0, 16, 2, 16);
					case UP -> box(0, 0, 0, 16, 16, 2);
					case DOWN -> box(0, 0, 14, 16, 16, 16);
					default -> box(0, 0, 0, 16, 2, 16);
				};
			} else if (state.getValue(SLOPE) == 2) {
				return switch (state.getValue(FACING)) {
					case NORTH -> box(0, 0, 0, 16, 4, 16);
					case EAST -> box(0, 0, 0, 16, 4, 16);
					case WEST -> box(0, 0, 0, 16, 4, 16);
					case UP -> box(0, 0, 0, 16, 16, 4);
					case DOWN -> box(0, 0, 12, 16, 16, 16);
					default -> box(0, 0, 0, 16, 4, 16);
				};
			} else if (state.getValue(SLOPE) == 3) {
				return switch (state.getValue(FACING)) {
					case NORTH -> box(0, 0, 0, 16, 6, 16);
					case EAST -> box(0, 0, 0, 16, 6, 16);
					case WEST -> box(0, 0, 0, 16, 6, 16);
					case UP -> box(0, 0, 0, 16, 16, 6);
					case DOWN -> box(0, 0, 10, 16, 16, 16);
					default -> box(0, 0, 0, 16, 6, 16);
				};
			} else if (state.getValue(SLOPE) == 4) {
				return switch (state.getValue(FACING)) {
					case NORTH -> box(0, 0, 0, 16, 8, 16);
					case EAST -> box(0, 0, 0, 16, 8, 16);
					case WEST -> box(0, 0, 0, 16, 8, 16);
					case UP -> box(0, 0, 0, 16, 16, 8);
					case DOWN -> box(0, 0, 8, 16, 16, 16);
					default -> box(0, 0, 0, 16, 8, 16);
				};
			} else if (state.getValue(SLOPE) == 5) {
				return switch (state.getValue(FACING)) {
					case NORTH -> box(0, 0, 0, 16, 10, 16);
					case EAST -> box(0, 0, 0, 16, 10, 16);
					case WEST -> box(0, 0, 0, 16, 10, 16);
					case UP -> box(0, 0, 0, 16, 16, 10);
					case DOWN -> box(0, 0, 6, 16, 16, 16);
					default -> box(0, 0, 0, 16, 10, 16);
				};
			} else if (state.getValue(SLOPE) == 6) {
				return switch (state.getValue(FACING)) {
					case NORTH -> box(0, 0, 0, 16, 12, 16);
					case EAST -> box(0, 0, 0, 16, 12, 16);
					case WEST -> box(0, 0, 0, 16, 12, 16);
					case UP -> box(0, 0, 0, 16, 16, 12);
					case DOWN -> box(0, 0, 4, 16, 16, 16);
					default -> box(0, 0, 0, 16, 12, 16);
				};
			} else if (state.getValue(SLOPE) == 7) {
				return switch (state.getValue(FACING)) {
					case NORTH -> box(0, 0, 0, 16, 14, 16);
					case EAST -> box(0, 0, 0, 16, 14, 16);
					case WEST -> box(0, 0, 0, 16, 14, 16);
					case UP -> box(0, 0, 0, 16, 16, 14);
					case DOWN -> box(0, 0, 2, 16, 16, 16);
					default -> box(0, 0, 0, 16, 14, 16);
				};
			}
			return switch (state.getValue(FACING)) {
				case NORTH -> box(0, 0, 0, 16, 16, 16);
				case EAST -> box(0, 0, 0, 16, 16, 16);
				case WEST -> box(0, 0, 0, 16, 16, 16);
				case UP -> box(0, 0, 0, 16, 16, 16);
				case DOWN -> box(0, 0, 0, 16, 16, 16);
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
		return super.getStateForPlacement(context).setValue(FACING, context.getNearestLookingDirection().getOpposite()).setValue(SLOPE, 1);
	}

	public BlockState rotate(BlockState state, Rotation rot) {
		return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
	}

	public BlockState mirror(BlockState state, Mirror mirrorIn) {
		return state.rotate(mirrorIn.getRotation(state.getValue(FACING)));
	}

	@Override
	public InteractionResult useWithoutItem(BlockState blockstate, Level world, BlockPos pos, Player entity, BlockHitResult hit) {
		super.useWithoutItem(blockstate, world, pos, entity, hit);
		int x = pos.getX();
		int y = pos.getY();
		int z = pos.getZ();
		double hitX = hit.getLocation().x;
		double hitY = hit.getLocation().y;
		double hitZ = hit.getLocation().z;
		Direction direction = hit.getDirection();
		RampbaseOnBlockRightclickedProcedure.execute(world, x, y, z, blockstate, entity);
		return InteractionResult.SUCCESS;
	}
}