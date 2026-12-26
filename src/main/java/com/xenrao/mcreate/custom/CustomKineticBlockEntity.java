package com.xenrao.mcreate.custom;

import net.neoforged.neoforge.common.NeoForge;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.util.Mth;
import net.minecraft.network.chat.Component;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.BlockPos;

import java.util.List;

import com.xenrao.mcreate.events.KineticTickEvent;
import com.xenrao.mcreate.events.GoggleTooltipEvent;

import com.simibubi.create.infrastructure.config.AllConfigs;
import com.simibubi.create.content.kinetics.base.GeneratingKineticBlockEntity;
import com.simibubi.create.content.kinetics.KineticNetwork;

public abstract class CustomKineticBlockEntity extends GeneratingKineticBlockEntity {
	protected double impactValue = 2.0;
	// ============== Generator (turbines, motors, etc.)
	// Signed RPM this block feeds into the network. 0 = acts as a plain consumer.
	protected float generatedSpeed = 0f;
	// Stress capacity in SU per RPM (total output = capacity * |RPM|).
	protected double stressCapacity = 0.0;
	// ============== Events
	protected boolean disableTickEvent = false;
	protected boolean disableLazyTickEvent = false;

	public CustomKineticBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
		super(type, pos, state);
	}

	// ============== Getters
	public double getImpactValue() {
		return impactValue;
	}

	public double getStressCapacity() {
		return stressCapacity;
	}

	// ============== Setters
	public void setImpactValue(double value) {
		if (impactValue == value)
			return;
		impactValue = value;
		if (level != null && !level.isClientSide) {
			if (hasNetwork()) {
				KineticNetwork network = getOrCreateNetwork();
				network.updateStressFor(this, calculateStressApplied());
				network.updateStress();
			}
		}
	}

	public void setTickEvent(boolean value) {
		disableTickEvent = value;
	}

	public void setLazyTickEvent(boolean value) {
		disableLazyTickEvent = value;
	}

	public void setGeneratedSpeed(double rpm) {
		// Server only. Create's config caps rotation speed, and anything above it destroys the block.
		if (level != null && level.isClientSide)
			return;
		float max = AllConfigs.server().kinetics.maxRotationSpeed.get();
		float value = (float) Mth.clamp(rpm, -max, max);
		if (generatedSpeed == value)
			return;
		generatedSpeed = value;
		setChanged();
		if (level != null)
			updateGeneratedRotation();
	}

	public void setStressCapacity(double value) {
		value = Math.max(0, value);
		if (stressCapacity == value)
			return;
		stressCapacity = value;
		setChanged();
		if (level != null && !level.isClientSide && hasNetwork() && isSource())
			notifyStressCapacityChange(calculateAddedStressCapacity());
	}

	// ============== Others
	@Override
	public float getGeneratedSpeed() {
		return generatedSpeed;
	}

	@Override
	public float calculateAddedStressCapacity() {
		this.lastCapacityProvided = (float) stressCapacity;
		return lastCapacityProvided;
	}

	@Override
	public float calculateStressApplied() {
		this.lastStressApplied = (float) impactValue;
		return (float) impactValue;
	}

	@Override
	public void lazyTick() {
		super.lazyTick();
		if (!disableLazyTickEvent)
			NeoForge.EVENT_BUS.post(new KineticTickEvent(level, getBlockPos(), getBlockState(), true));
	}

	@Override
	public void tick() {
		super.tick();
		if (!disableTickEvent)
			NeoForge.EVENT_BUS.post(new KineticTickEvent(level, getBlockPos(), getBlockState(), false));
	}

	@Override
	public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
		super.addToGoggleTooltip(tooltip, isPlayerSneaking);
		GoggleTooltipEvent event = new GoggleTooltipEvent(level, getBlockPos(), getBlockState(), isPlayerSneaking);
		NeoForge.EVENT_BUS.post(event);
		// Event cancel
		if (event.isCanceled())
			return false;
		// clearGoggleTooltip
		if (event.shouldClearDefault())
			tooltip.clear();
		// write
		for (String line : event.getLines()) {
			if (!line.isEmpty())
				tooltip.add(Component.literal(line));
		}
		// Create's overlay removes the last tooltip line when this returns true,
		// so only report true if something is actually there (empty list would crash it).
		return !tooltip.isEmpty();
	}

	// ============== NBT
	@Override
	public void write(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket) {
		super.write(tag, registries, clientPacket);
		tag.putBoolean("disableTickEvent", disableTickEvent);
		tag.putBoolean("disableLazyTickEvent", disableLazyTickEvent);
		tag.putInt("LazyTickRate", lazyTickRate);
		tag.putDouble("ImpactValue", impactValue);
		tag.putFloat("GeneratedSpeed", generatedSpeed);
		tag.putDouble("StressCapacity", stressCapacity);
	}

	@Override
	protected void read(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket) {
		super.read(tag, registries, clientPacket);
		if (tag.contains("disableTickEvent"))
			disableTickEvent = tag.getBoolean("disableTickEvent");
		if (tag.contains("disableLazyTickEvent"))
			disableLazyTickEvent = tag.getBoolean("disableLazyTickEvent");
		if (tag.contains("LazyTickRate"))
			lazyTickRate = tag.getInt("LazyTickRate");
		if (tag.contains("ImpactValue"))
			impactValue = tag.getDouble("ImpactValue");
		if (tag.contains("GeneratedSpeed"))
			generatedSpeed = tag.getFloat("GeneratedSpeed");
		if (tag.contains("StressCapacity"))
			stressCapacity = tag.getDouble("StressCapacity");
	}
}