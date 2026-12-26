package net.mcreator.industry_cubed.procedures;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class CKBhydroelectricturbineBlockDestroyedByPlayerProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		CKBhydroelectricturbineBlockAddedProcedure.execute(world, x, y, z);
		if (!world.isClientSide()) {
			BlockPos center = BlockPos.containing(x, y, z);
			long ownerId = center.asLong();
			final boolean DROP_BUFFERS = false; // true makes the buffers drop as items
			net.minecraft.world.level.block.Block bufferBlock = net.minecraft.core.registries.BuiltInRegistries.BLOCK.get(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("the_mod_of_all_time", "buffer"));
			if (bufferBlock != null && bufferBlock != net.minecraft.world.level.block.Blocks.AIR) {
				for (int dx = -1; dx <= 1; dx++) {
					for (int dy = -1; dy <= 1; dy++) {
						for (int dz = -1; dz <= 1; dz++) {
							if (dx == 0 && dy == 0 && dz == 0)
								continue;
							BlockPos p = center.offset(dx, dy, dz);
							if (world.getBlockState(p).is(bufferBlock)) {
								BlockEntity be = world.getBlockEntity(p);
								if (be != null) {
									net.minecraft.nbt.CompoundTag t = be.getPersistentData();
									if (t.contains("owner") && t.getLong("owner") == ownerId) {
										world.destroyBlock(p, DROP_BUFFERS);
									}
								}
							}
						}
					}
				}
			}
		}
	}
}