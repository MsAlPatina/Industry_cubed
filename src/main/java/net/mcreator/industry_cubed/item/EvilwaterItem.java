package net.mcreator.industry_cubed.item;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BucketItem;

import net.mcreator.industry_cubed.init.IndustryCubedModFluids;

public class EvilwaterItem extends BucketItem {
	public EvilwaterItem() {
		super(IndustryCubedModFluids.EVILWATER.get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)

		);
	}
}