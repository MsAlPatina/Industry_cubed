package net.mcreator.industry_cubed.item;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BucketItem;

import net.mcreator.industry_cubed.init.IndustryCubedModFluids;

public class LiquidplaidItem extends BucketItem {
	public LiquidplaidItem() {
		super(IndustryCubedModFluids.LIQUIDPLAID.get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)

		);
	}
}