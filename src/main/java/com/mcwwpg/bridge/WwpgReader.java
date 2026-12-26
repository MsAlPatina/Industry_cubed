package com.mcwwpg.bridge;

import org.cha0scollective.wwpg.api.neoforge.ElectricalMeasurements;
import org.cha0scollective.wwpg.api.VoltageMeasurement;
import org.cha0scollective.wwpg.api.MeasurementStatus;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

/**
 * Thin wrapper over WWPG's read-only measurement facade (extension API 1.0.0).
 * Server thread only. An unavailable reading is returned as NaN, never as 0.
 * Always check isValid(...) first if you need to tell "0 V" from "no reading".
 */
public final class WwpgReader {
	private WwpgReader() {
	}

	private static BlockPos pos(double x, double y, double z) {
		return BlockPos.containing(x, y, z);
	}

	private static double pick(VoltageMeasurement m, String mode) {
		if (m.status() != MeasurementStatus.VALID || m.voltage().isEmpty())
			return Double.NaN;
		var v = m.voltage().get();
		return switch (mode) {
			case "MEAN" -> v.meanVoltageVolts();
			case "RMS" -> v.rmsVoltageVolts();
			default -> v.lastVoltageVolts();
		};
	}

	/** Voltage at one terminal, relative to its circuit's reference. */
	public static double voltage(LevelAccessor world, double x, double y, double z, double terminalId, String mode) {
		if (!(world instanceof ServerLevel level) || terminalId < 0)
			return Double.NaN;
		try {
			return pick(ElectricalMeasurements.readTerminal(level, pos(x, y, z), (int) terminalId), mode);
		} catch (RuntimeException e) {
			return Double.NaN;
		}
	}

	/** Signed voltage at A minus B. */
	public static double voltageBetween(LevelAccessor world, double x1, double y1, double z1, double id1, double x2, double y2, double z2, double id2, String mode) {
		if (!(world instanceof ServerLevel level) || id1 < 0 || id2 < 0)
			return Double.NaN;
		try {
			return pick(ElectricalMeasurements.readVoltageBetween(level, pos(x1, y1, z1), (int) id1, pos(x2, y2, z2), (int) id2), mode);
		} catch (RuntimeException e) {
			return Double.NaN;
		}
	}

	/** True only when WWPG has an accepted reading for this terminal this tick. */
	public static boolean isValid(LevelAccessor world, double x, double y, double z, double terminalId) {
		if (!(world instanceof ServerLevel level) || terminalId < 0)
			return false;
		try {
			return ElectricalMeasurements.readTerminal(level, pos(x, y, z), (int) terminalId).status() == MeasurementStatus.VALID;
		} catch (RuntimeException e) {
			return false;
		}
	}

	/** Status name (VALID, NOT_READY, ISOLATED, SOLVE_FAILED) for debugging displays. */
	public static String status(LevelAccessor world, double x, double y, double z, double terminalId) {
		if (!(world instanceof ServerLevel level))
			return "NOT_SERVER";
		if (terminalId < 0)
			return "BAD_ID";
		try {
			return ElectricalMeasurements.readTerminal(level, pos(x, y, z), (int) terminalId).status().name();
		} catch (RuntimeException e) {
			return "ERROR";
		}
	}

	/**
	 * Debug aid: every 40 game ticks, broadcasts status and voltages for terminals 0-7
	 * of the block at (x, y + dy, z), plus the T0-T1 differential (RMS).
	 */
	public static void debugReadout(LevelAccessor world, double x, double y, double z, double dy) {
		if (!(world instanceof ServerLevel level) || level.getGameTime() % 40 != 0)
			return;
		double ty = y + dy;
		StringBuilder sb = new StringBuilder("WWPG read at " + (int) Math.floor(x) + " " + (int) Math.floor(ty) + " " + (int) Math.floor(z));
		for (int t = 0; t < 8; t++) {
			sb.append("\nT").append(t).append(" ").append(status(world, x, ty, z, t)).append("  last=").append(voltage(world, x, ty, z, t, "LAST")).append(" V  rms=").append(voltage(world, x, ty, z, t, "RMS")).append(" V");
		}
		sb.append("\nT0-T1 RMS = ").append(voltageBetween(world, x, ty, z, 0, x, ty, z, 1, "RMS")).append(" V");
		if (level.getServer() != null)
			level.getServer().getPlayerList().broadcastSystemMessage(net.minecraft.network.chat.Component.literal(sb.toString()), false);
	}
}