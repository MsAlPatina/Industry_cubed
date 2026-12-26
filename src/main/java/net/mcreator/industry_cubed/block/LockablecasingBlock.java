package net.mcreator.industry_cubed.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.Containers;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import net.mcreator.industry_cubed.procedures.LockablecasingOnBlockRightclickedProcedure;
import net.mcreator.industry_cubed.block.entity.LockablecasingBlockEntity;

import com.google.common.collect.ImmutableMap;

public class LockablecasingBlock extends Block implements EntityBlock {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	public static final BooleanProperty OPEN = BooleanProperty.create("open");
	public static final BooleanProperty LOCKED = BooleanProperty.create("locked");
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public LockablecasingBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.METAL).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.HARP));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(OPEN, false).setValue(LOCKED, false));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			if (state.getValue(OPEN) == true && state.getValue(LOCKED) == false) {
				return switch (state.getValue(FACING)) {
					case NORTH -> Shapes.or(box(-0.25, -0.25, 23, 16.25, 0.75, 31.5), box(-0.25, 15.75, 23, 16.25, 16.75, 31.5), box(-0.25, 0.75, 23, 1, 15.75, 31.5), box(15, 0.75, 23, 16.25, 15.75, 31.5), box(-0.5, 0.5, 6, 0.5, 16, 23),
							box(-0.65, 4.5, 7.5, -0.15, 8, 8.5));
					case EAST -> Shapes.or(box(-15.5, -0.25, -0.25, -7, 0.75, 16.25), box(-15.5, 15.75, -0.25, -7, 16.75, 16.25), box(-15.5, 0.75, -0.25, -7, 15.75, 1), box(-15.5, 0.75, 15, -7, 15.75, 16.25), box(-7, 0.5, -0.5, 10, 16, 0.5),
							box(7.5, 4.5, -0.65, 8.5, 8, -0.15));
					case WEST -> Shapes.or(box(23, -0.25, -0.25, 31.5, 0.75, 16.25), box(23, 15.75, -0.25, 31.5, 16.75, 16.25), box(23, 0.75, 15, 31.5, 15.75, 16.25), box(23, 0.75, -0.25, 31.5, 15.75, 1), box(6, 0.5, 15.5, 23, 16, 16.5),
							box(7.5, 4.5, 16.15, 8.5, 8, 16.65));
					default -> Shapes.or(box(-0.25, -0.25, -15.5, 16.25, 0.75, -7), box(-0.25, 15.75, -15.5, 16.25, 16.75, -7), box(15, 0.75, -15.5, 16.25, 15.75, -7), box(-0.25, 0.75, -15.5, 1, 15.75, -7), box(15.5, 0.5, -7, 16.5, 16, 10),
							box(16.15, 4.5, 7.5, 16.65, 8, 8.5));
				};
			} else if (state.getValue(OPEN) == true && state.getValue(LOCKED) == true) {
				return switch (state.getValue(FACING)) {
					case NORTH -> Shapes.or(box(-0.25, -0.25, 23, 16.25, 0.75, 31.5), box(-0.25, 15.75, 23, 16.25, 16.75, 31.5), box(-0.25, 0.75, 23, 1, 15.75, 31.5), box(15, 0.75, 23, 16.25, 15.75, 31.5), box(-0.5, 0.5, 6, 0.5, 16, 23),
							box(-0.65, 4.5, 7.5, -0.15, 8, 8.5));
					case EAST -> Shapes.or(box(-15.5, -0.25, -0.25, -7, 0.75, 16.25), box(-15.5, 15.75, -0.25, -7, 16.75, 16.25), box(-15.5, 0.75, -0.25, -7, 15.75, 1), box(-15.5, 0.75, 15, -7, 15.75, 16.25), box(-7, 0.5, -0.5, 10, 16, 0.5),
							box(7.5, 4.5, -0.65, 8.5, 8, -0.15));
					case WEST -> Shapes.or(box(23, -0.25, -0.25, 31.5, 0.75, 16.25), box(23, 15.75, -0.25, 31.5, 16.75, 16.25), box(23, 0.75, 15, 31.5, 15.75, 16.25), box(23, 0.75, -0.25, 31.5, 15.75, 1), box(6, 0.5, 15.5, 23, 16, 16.5),
							box(7.5, 4.5, 16.15, 8.5, 8, 16.65));
					default -> Shapes.or(box(-0.25, -0.25, -15.5, 16.25, 0.75, -7), box(-0.25, 15.75, -15.5, 16.25, 16.75, -7), box(15, 0.75, -15.5, 16.25, 15.75, -7), box(-0.25, 0.75, -15.5, 1, 15.75, -7), box(15.5, 0.5, -7, 16.5, 16, 10),
							box(16.15, 4.5, 7.5, 16.65, 8, 8.5));
				};
			}
			return switch (state.getValue(FACING)) {
				case NORTH -> Shapes.or(box(0, 0, 16, 16, 16, 32), box(0, 0, 16, 16, 16, 32), box(0, 0, 16, 16, 16, 32), box(0, 0, 16, 16, 16, 32));
				case EAST -> Shapes.or(box(-16, 0, 0, 0, 16, 16), box(-16, 0, 0, 0, 16, 16), box(-16, 0, 0, 0, 16, 16), box(-16, 0, 0, 0, 16, 16));
				case WEST -> Shapes.or(box(16, 0, 0, 32, 16, 16), box(16, 0, 0, 32, 16, 16), box(16, 0, 0, 32, 16, 16), box(16, 0, 0, 32, 16, 16));
				default -> Shapes.or(box(0, 0, -16, 16, 16, 0), box(0, 0, -16, 16, 16, 0), box(0, 0, -16, 16, 16, 0), box(0, 0, -16, 16, 16, 0));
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
		builder.add(FACING, OPEN, LOCKED);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return super.getStateForPlacement(context).setValue(FACING, context.getHorizontalDirection().getOpposite()).setValue(OPEN, false).setValue(LOCKED, false);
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
		LockablecasingOnBlockRightclickedProcedure.execute(world, x, y, z, entity);
		return InteractionResult.SUCCESS;
	}

	@Override
	public MenuProvider getMenuProvider(BlockState state, Level worldIn, BlockPos pos) {
		BlockEntity tileEntity = worldIn.getBlockEntity(pos);
		return tileEntity instanceof MenuProvider menuProvider ? menuProvider : null;
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new LockablecasingBlockEntity(pos, state);
	}

	@Override
	public boolean triggerEvent(BlockState state, Level world, BlockPos pos, int eventID, int eventParam) {
		super.triggerEvent(state, world, pos, eventID, eventParam);
		BlockEntity blockEntity = world.getBlockEntity(pos);
		return blockEntity != null && blockEntity.triggerEvent(eventID, eventParam);
	}

	@Override
	public void onRemove(BlockState state, Level world, BlockPos pos, BlockState newState, boolean isMoving) {
		if (state.getBlock() != newState.getBlock()) {
			BlockEntity blockEntity = world.getBlockEntity(pos);
			if (blockEntity instanceof LockablecasingBlockEntity be) {
				Containers.dropContents(world, pos, be);
				world.updateNeighbourForOutputSignal(pos, this);
			}
			super.onRemove(state, world, pos, newState, isMoving);
		}
	}

	@Override
	public boolean hasAnalogOutputSignal(BlockState state) {
		return true;
	}

	@Override
	public int getAnalogOutputSignal(BlockState blockState, Level world, BlockPos pos) {
		BlockEntity tileentity = world.getBlockEntity(pos);
		if (tileentity instanceof LockablecasingBlockEntity be)
			return AbstractContainerMenu.getRedstoneSignalFromContainer(be);
		else
			return 0;
	}
}