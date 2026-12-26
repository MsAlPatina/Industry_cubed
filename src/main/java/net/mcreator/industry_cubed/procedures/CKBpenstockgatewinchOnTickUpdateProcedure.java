package net.mcreator.industry_cubed.procedures;

import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.core.Direction;

import net.mcreator.industry_cubed.init.IndustryCubedModBlocks;

import javax.annotation.Nullable;

import com.xenrao.mcreate.custom.CustomDirectionalKineticBlock;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class CKBpenstockgatewinchOnTickUpdateProcedure {
	@SubscribeEvent
	public static void onEventTriggered(FMLCommonSetupEvent event) {
		execute(event);
	}

	public static void execute() {
		execute(null);
	}

	private static void execute(@Nullable Event event) {
		if (IndustryCubedModBlocks.CK_BPENSTOCKGATE.get() instanceof CustomDirectionalKineticBlock ckb)
			ckb.setShaft(Direction.NORTH, true);
		if (IndustryCubedModBlocks.CK_BPENSTOCKGATE.get() instanceof CustomDirectionalKineticBlock ckb)
			ckb.setShaft(Direction.SOUTH, true);
	}
}