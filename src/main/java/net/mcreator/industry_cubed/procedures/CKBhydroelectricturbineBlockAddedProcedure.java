package net.mcreator.industry_cubed.procedures;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class CKBhydroelectricturbineBlockAddedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			if (!world.isClientSide()) {
				BlockPos placedPos = BlockPos.containing(x, y, z);
				net.minecraft.world.level.block.state.BlockState placedState = world.getBlockState(placedPos);
				java.util.function.Function<net.minecraft.world.level.block.state.BlockState, net.minecraft.core.Direction> dirOf = s -> {
					if (s.hasProperty(net.minecraft.world.level.block.state.properties.BlockStateProperties.FACING))
						return s.getValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.FACING);
					if (s.hasProperty(net.minecraft.world.level.block.state.properties.BlockStateProperties.HORIZONTAL_FACING))
						return s.getValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.HORIZONTAL_FACING);
					return null;
				};
				net.minecraft.core.Direction facing = dirOf.apply(placedState);
				if (facing == null)
					facing = net.minecraft.core.Direction.NORTH;
				// Find true chain head behind placedPos if part of an existing chain
				BlockPos headPos = placedPos;
				while (true) {
					BlockPos prevPos = headPos.relative(facing.getOpposite());
					net.minecraft.world.level.block.state.BlockState prevState = world.getBlockState(prevPos);
					if (prevState.is(placedState.getBlock()) && dirOf.apply(prevState) == facing) {
						headPos = prevPos;
					} else {
						break;
					}
				}
				// Measure full chain length and find end of line along facing
				int chainLength = 0;
				BlockPos cursor = headPos;
				BlockPos tailPos = headPos;
				while (true) {
					net.minecraft.world.level.block.state.BlockState curState = world.getBlockState(cursor);
					if (curState.is(placedState.getBlock()) && dirOf.apply(curState) == facing) {
						chainLength++;
						tailPos = cursor;
						cursor = cursor.relative(facing);
					} else {
						break;
					}
				}
				net.minecraft.world.level.block.Block targetBlock = net.minecraft.core.registries.BuiltInRegistries.BLOCK.get(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("the_mod_of_all_time", "buffer"));
				if (targetBlock != null && targetBlock != net.minecraft.world.level.block.Blocks.AIR) {
					BlockPos segPos = headPos;
					for (int idx = 0; idx < chainLength; idx++) {
						boolean isHead = (idx == 0);
						boolean isTail = segPos.equals(tailPos);
						int topX = 0, topY = 1, topZ = 0;
						int rightX = 1, rightY = 0, rightZ = 0;
						if (facing == net.minecraft.core.Direction.UP) {
							topX = 0;
							topY = 0;
							topZ = -1;
							rightX = 1;
							rightY = 0;
							rightZ = 0;
						} else if (facing == net.minecraft.core.Direction.DOWN) {
							topX = 0;
							topY = 0;
							topZ = 1;
							rightX = 1;
							rightY = 0;
							rightZ = 0;
						} else {
							topX = 0;
							topY = 1;
							topZ = 0;
							rightX = -facing.getStepZ();
							rightY = 0;
							rightZ = facing.getStepX();
						}
						BlockPos sideA = segPos.offset(topX - rightX, topY - rightY, topZ - rightZ);
						BlockPos sideB = segPos.offset(-topX + rightX, -topY + rightY, -topZ + rightZ);
						// UP-facing chains reverse the input/output endpoint assignment.
						// Single-block chains still receive both buffers.
						boolean isFacingUp = facing == net.minecraft.core.Direction.UP;
						boolean placeInOnA = (chainLength == 1) ? true : (isFacingUp ? isTail : isHead);
						boolean placeOutOnB = (chainLength == 1) ? true : (isFacingUp ? isHead : isTail);
						BlockPos[] slotPositions = new BlockPos[]{sideA, sideB};
						boolean[] shouldPlace = new boolean[]{placeInOnA, placeOutOnB};
						boolean[] slotInOutVal = new boolean[]{true, false}; // true = IN, false = OUT
						boolean[] slotIsOut = new boolean[]{false, true};
						for (int i = 0; i < slotPositions.length; i++) {
							BlockPos targetPos = slotPositions[i];
							net.minecraft.world.level.block.state.BlockState existing = world.getBlockState(targetPos);
							if (!shouldPlace[i]) {
								// Remove buffer ("null" slot) when not an active IN or OUT endpoint
								if (existing.is(targetBlock)) {
									BlockEntity oldBe = world.getBlockEntity(targetPos);
									if (oldBe != null) {
										oldBe.getPersistentData().getAllKeys().clear();
										oldBe.setChanged();
									}
									world.setBlock(targetPos, net.minecraft.world.level.block.Blocks.AIR.defaultBlockState(), 3);
								}
							} else if (existing.isAir() || existing.canBeReplaced() || existing.is(targetBlock)) {
								// Determine outward direction from segPos toward targetPos
								int dx = targetPos.getX() - segPos.getX();
								int dy = targetPos.getY() - segPos.getY();
								int dz = targetPos.getZ() - segPos.getZ();
								net.minecraft.core.Direction sideDir = net.minecraft.core.Direction.getNearest(dx, dy, dz);
								net.minecraft.core.Direction horizDir = sideDir.getAxis().isHorizontal() ? sideDir : facing.getClockWise();
								net.minecraft.world.level.block.state.BlockState newState = targetBlock.defaultBlockState();
								for (net.minecraft.world.level.block.state.properties.Property<?> prop : newState.getProperties()) {
									if (prop.getName().equals("in_out") && prop instanceof net.minecraft.world.level.block.state.properties.BooleanProperty boolProp) {
										newState = newState.setValue(boolProp, slotInOutVal[i]);
									} else if (prop.equals(net.minecraft.world.level.block.state.properties.BlockStateProperties.FACING)) {
										newState = newState.setValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.FACING, sideDir);
									} else if (prop.equals(net.minecraft.world.level.block.state.properties.BlockStateProperties.HORIZONTAL_FACING)) {
										newState = newState.setValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.HORIZONTAL_FACING, horizDir);
									}
								}
								if (!existing.equals(newState)) {
									world.setBlock(targetPos, newState, 3);
								}
								BlockEntity nbe = world.getBlockEntity(targetPos);
								if (nbe != null) {
									net.minecraft.nbt.CompoundTag bTag = nbe.getPersistentData();
									bTag.putLong("owner", segPos.asLong());
									bTag.putLong("chain_head_pos", headPos.asLong());
									bTag.putLong("chain_tail_pos", tailPos.asLong());
									bTag.putInt("chain_index", idx);
									bTag.putInt("chain_length", chainLength);
									bTag.putBoolean("out_side", slotIsOut[i]);
									bTag.putBoolean("is_chain_end", isTail);
									nbe.setChanged();
								}
							}
						}
						segPos = segPos.relative(facing);
					}
				} else {
					System.out.println("buffer block not found: the_mod_of_all_time:buffer");
				}
			}
		}
	}
}