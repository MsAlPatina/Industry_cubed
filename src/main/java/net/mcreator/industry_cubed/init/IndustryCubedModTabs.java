/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.industry_cubed.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.industry_cubed.IndustryCubedMod;

@EventBusSubscriber
public class IndustryCubedModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, IndustryCubedMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> INDUSTRIAL = REGISTRY.register("industrial",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.industry_cubed.industrial")).icon(() -> new ItemStack(Items.IRON_DOOR)).displayItems((parameters, tabData) -> {
				tabData.accept(IndustryCubedModBlocks.IBM_4100_CONTROLLER.get().asItem());
				tabData.accept(IndustryCubedModBlocks.NSR_1501.get().asItem());
				tabData.accept(IndustryCubedModBlocks.NSR_CONSOLE.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CLEANROOM_FLOOR.get().asItem());
				tabData.accept(IndustryCubedModBlocks.LATERALGRATING.get().asItem());
				tabData.accept(IndustryCubedModBlocks.THRESHOLD.get().asItem());
				tabData.accept(IndustryCubedModBlocks.GATESHROUD.get().asItem());
				tabData.accept(IndustryCubedModBlocks.LIFTARM.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CATWALK_STAIR.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CATWALKSTAIR_2.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CATWALKSTAIR_3.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CATWALKSTAIR_4.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CATWALKSTAIR_5.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CATWALKSTAIR_6.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CATWALKSTAIR_7.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CATWALKSTAIR_8.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CATWALKSTAIR_9.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CATWALK.get().asItem());
				tabData.accept(IndustryCubedModBlocks.FORGOTTENSOLIDCATWALK.get().asItem());
				tabData.accept(IndustryCubedModBlocks.FORGOTTENGRATEDCATWALK.get().asItem());
				tabData.accept(IndustryCubedModBlocks.FRESHPLATING.get().asItem());
				tabData.accept(IndustryCubedModBlocks.WHITESOLIDCATWALK.get().asItem());
				tabData.accept(IndustryCubedModBlocks.YELLOWSOLIDCATWALK.get().asItem());
				tabData.accept(IndustryCubedModBlocks.RUSTEDWHITESOLIDCATWALK.get().asItem());
				tabData.accept(IndustryCubedModBlocks.GREENCATWALK.get().asItem());
				tabData.accept(IndustryCubedModBlocks.YELLOWRUSTEDSOLIDCATWALK.get().asItem());
				tabData.accept(IndustryCubedModBlocks.YELLOWWEATHEREDCATWALK.get().asItem());
				tabData.accept(IndustryCubedModBlocks.YELLOWRUSTEDCATWALK.get().asItem());
				tabData.accept(IndustryCubedModBlocks.WHITECATWALK.get().asItem());
				tabData.accept(IndustryCubedModBlocks.WHITEWEATHEREDCATWALK.get().asItem());
				tabData.accept(IndustryCubedModBlocks.WHITERUSTEDCATWALK.get().asItem());
				tabData.accept(IndustryCubedModBlocks.FRAMELESSGRATING.get().asItem());
				tabData.accept(IndustryCubedModBlocks.WEATHEREDFRAMELESSGRATING.get().asItem());
				tabData.accept(IndustryCubedModBlocks.RUSTEDFRAMELESSGRATING.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CONCRETECATWALK.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CONCRETEPLATFORM.get().asItem());
				tabData.accept(IndustryCubedModBlocks.DOORSWINGL.get().asItem());
				tabData.accept(IndustryCubedModBlocks.DOORSWINGR.get().asItem());
				tabData.accept(IndustryCubedModBlocks.DYNAMICCONCRETE.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CK_BHYDROELECTRICTURBINE.get().asItem());
				tabData.accept(IndustryCubedModBlocks.PIPE.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CONCRETESTAIR.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CONCRETEMARKEDSTAIR.get().asItem());
			}).build());
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> SAFETY_ELEMENTS = REGISTRY.register("safety_elements",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.industry_cubed.safety_elements")).icon(() -> new ItemStack(IndustryCubedModBlocks.REGHAZARDSAFETYRAIL.get())).displayItems((parameters, tabData) -> {
				tabData.accept(IndustryCubedModBlocks.LOWHAZARDSAFETYRAIL.get().asItem());
				tabData.accept(IndustryCubedModBlocks.LOWHAZARDSAFETYRAILSTAIR.get().asItem());
				tabData.accept(IndustryCubedModBlocks.LOWHAZARDSAFETYRAILCAP.get().asItem());
				tabData.accept(IndustryCubedModBlocks.REGHAZARDSAFETYRAIL.get().asItem());
				tabData.accept(IndustryCubedModBlocks.REGHAZARDSAFETYRAILSTAIR.get().asItem());
				tabData.accept(IndustryCubedModBlocks.REGHAZARDSAFETYRAILCAP.get().asItem());
				tabData.accept(IndustryCubedModBlocks.HIGHVISSAFTEYRAIL.get().asItem());
				tabData.accept(IndustryCubedModBlocks.HIGHVISSAFTEYRAILSTAIR.get().asItem());
				tabData.accept(IndustryCubedModBlocks.HIGHVISSAFTEYRAILCAP.get().asItem());
				tabData.accept(IndustryCubedModBlocks.STRUCTURALRAIL.get().asItem());
				tabData.accept(IndustryCubedModBlocks.STRUCTURALRAILSTAIR.get().asItem());
				tabData.accept(IndustryCubedModBlocks.STRUCTURALRAILCAP.get().asItem());
				tabData.accept(IndustryCubedModBlocks.PEDESTRIANSAFTEYRAIL.get().asItem());
				tabData.accept(IndustryCubedModBlocks.PEDESTRIANSAFTEYRAILSTAIR.get().asItem());
				tabData.accept(IndustryCubedModBlocks.PEDESTRIANSAFTEYRAILCAP.get().asItem());
				tabData.accept(IndustryCubedModBlocks.FALLPROTECTIONRAIL.get().asItem());
				tabData.accept(IndustryCubedModBlocks.FALLPROTECTIONRAILCAP.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CORROSIONRESISTANTRAILING.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CORROSIONRESISTANTRAILINGSTAIR.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CORROSIONRESISTANTRAILINGCAP.get().asItem());
				tabData.accept(IndustryCubedModBlocks.DECORATIVEBANISTER.get().asItem());
				tabData.accept(IndustryCubedModBlocks.DECORATIVEBANISTERSTAIR.get().asItem());
				tabData.accept(IndustryCubedModBlocks.RUSTEDRAIL.get().asItem());
				tabData.accept(IndustryCubedModBlocks.RUSTEDRAILCAP.get().asItem());
				tabData.accept(IndustryCubedModBlocks.RUSTEDRAILSTAIR.get().asItem());
				tabData.accept(IndustryCubedModBlocks.RUSTEDRAILDAMAGED.get().asItem());
				tabData.accept(IndustryCubedModBlocks.RUSTEDRAILDAMAGED_2.get().asItem());
				tabData.accept(IndustryCubedModBlocks.RUSTEDRAILLAYINGDOWN.get().asItem());
				tabData.accept(IndustryCubedModBlocks.SAFETYFENCEV_2I.get().asItem());
				tabData.accept(IndustryCubedModBlocks.SAFETYFENCEV_2J.get().asItem());
				tabData.accept(IndustryCubedModBlocks.SAFETYFENCEV_2B.get().asItem());
				tabData.accept(IndustryCubedModBlocks.SAFETYFENCEV_2_A.get().asItem());
				tabData.accept(IndustryCubedModBlocks.SAFETYFENCEV_2C.get().asItem());
				tabData.accept(IndustryCubedModBlocks.SAFETYFENCEV_2D.get().asItem());
				tabData.accept(IndustryCubedModBlocks.SAFETYFENCEV_2E.get().asItem());
				tabData.accept(IndustryCubedModBlocks.SAFETYFENCEV_2F.get().asItem());
				tabData.accept(IndustryCubedModBlocks.SAFETYFENCEV_2G.get().asItem());
				tabData.accept(IndustryCubedModBlocks.SAFETYFENCEV_2H.get().asItem());
				tabData.accept(IndustryCubedModBlocks.SAFETYFENCEV_2K.get().asItem());
				tabData.accept(IndustryCubedModBlocks.LEGACYFENCE1.get().asItem());
				tabData.accept(IndustryCubedModBlocks.LEGACYFENCE2.get().asItem());
				tabData.accept(IndustryCubedModBlocks.LEGACYFENCE3.get().asItem());
				tabData.accept(IndustryCubedModBlocks.LEGACYFENCE4.get().asItem());
				tabData.accept(IndustryCubedModBlocks.LEGACYFENCE5.get().asItem());
				tabData.accept(IndustryCubedModBlocks.LEGACYFENCE6.get().asItem());
				tabData.accept(IndustryCubedModBlocks.LEGACYFENCE7.get().asItem());
				tabData.accept(IndustryCubedModBlocks.LEGACYFENCE8.get().asItem());
				tabData.accept(IndustryCubedModBlocks.LEGACYFENCE9.get().asItem());
				tabData.accept(IndustryCubedModBlocks.SAFETYFENCEV_2KA.get().asItem());
				tabData.accept(IndustryCubedModBlocks.GREENRAIL.get().asItem());
				tabData.accept(IndustryCubedModBlocks.GREENRAIL_2.get().asItem());
				tabData.accept(IndustryCubedModBlocks.GREENRAIL_3.get().asItem());
				tabData.accept(IndustryCubedModBlocks.FORGOTTENRAILING.get().asItem());
				tabData.accept(IndustryCubedModBlocks.FORGOTTENRAILING_2.get().asItem());
				tabData.accept(IndustryCubedModBlocks.FORGOTTENRAILING_3.get().asItem());
				tabData.accept(IndustryCubedModBlocks.TURQUOISERAILING.get().asItem());
				tabData.accept(IndustryCubedModBlocks.TURQUOISERAILING_2.get().asItem());
				tabData.accept(IndustryCubedModBlocks.TURQUOISERAILING_3.get().asItem());
				tabData.accept(IndustryCubedModBlocks.GANTRYRAIL.get().asItem());
				tabData.accept(IndustryCubedModBlocks.FRAMELESSGANTRYRAIL.get().asItem());
				tabData.accept(IndustryCubedModBlocks.POST_3.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CEEPANELSHROUD.get().asItem());
				tabData.accept(IndustryCubedModBlocks.POST_2.get().asItem());
				tabData.accept(IndustryCubedModBlocks.BOARDSHROUD.get().asItem());
				tabData.accept(IndustryCubedModBlocks.RELAYBOX.get().asItem());
				tabData.accept(IndustryCubedModBlocks.BLANKSHROUD.get().asItem());
				tabData.accept(IndustryCubedModBlocks.ELECTRICALCABINETFRAME.get().asItem());
				tabData.accept(IndustryCubedModBlocks.BLANK_RACK_SHROUD.get().asItem());
				tabData.accept(IndustryCubedModBlocks.MONITORSHROUD.get().asItem());
				tabData.accept(IndustryCubedModBlocks.RUSTEDDIAMONDPLATING.get().asItem());
				tabData.accept(IndustryCubedModBlocks.BANISTER_1.get().asItem());
				tabData.accept(IndustryCubedModBlocks.PUBLICSAFETYRAIL.get().asItem());
				tabData.accept(IndustryCubedModBlocks.LOCKABLECASING.get().asItem());
				tabData.accept(IndustryCubedModBlocks.RAMPBASE.get().asItem());
				tabData.accept(IndustryCubedModBlocks.RAMPRAIL.get().asItem());
				tabData.accept(IndustryCubedModBlocks.CASINGEGE.get().asItem());
			}).withTabsBefore(INDUSTRIAL.getId()).build());
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> GOOFYAHHITEMS = REGISTRY.register("goofyahhitems",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.industry_cubed.goofyahhitems")).icon(() -> new ItemStack(IndustryCubedModBlocks.BLOCKOFPLAID.get())).displayItems((parameters, tabData) -> {
				tabData.accept(IndustryCubedModItems.EVILWATER_BUCKET.get());
				tabData.accept(IndustryCubedModBlocks.BLOCKOFPLAID.get().asItem());
				tabData.accept(IndustryCubedModItems.LIQUIDPLAID_BUCKET.get());
				tabData.accept(IndustryCubedModItems.ORANGEJUICE_BUCKET.get());
				tabData.accept(IndustryCubedModItems.ORANGEJUICEENTITY_SPAWN_EGG.get());
				tabData.accept(IndustryCubedModBlocks.BLOCKOFIMPENDINGDOOM.get().asItem());
			}).withTabsBefore(SAFETY_ELEMENTS.getId()).build());
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> PLUSHIES = REGISTRY.register("plushies",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.industry_cubed.plushies")).icon(() -> new ItemStack(IndustryCubedModBlocks.MARKETABLEPLUSHIEKMY.get())).displayItems((parameters, tabData) -> {
				tabData.accept(IndustryCubedModBlocks.MARKETABLEPLUSHIEKMY.get().asItem());
				tabData.accept(IndustryCubedModBlocks.MARKETABLEPLUSHIEVERID.get().asItem());
			}).withTabsBefore(GOOFYAHHITEMS.getId()).build());

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			tabData.accept(IndustryCubedModItems.WRENCHCHAN.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
			tabData.accept(IndustryCubedModBlocks.CABIN.get().asItem());
			tabData.accept(IndustryCubedModBlocks.CABINCORNER.get().asItem());
			tabData.accept(IndustryCubedModBlocks.STRUCTURALBASE.get().asItem());
			tabData.accept(IndustryCubedModBlocks.ARCHRAIL.get().asItem());
			tabData.accept(IndustryCubedModBlocks.ARCHRAIL_2.get().asItem());
			tabData.accept(IndustryCubedModBlocks.TESTINGBLOCK.get().asItem());
			tabData.accept(IndustryCubedModBlocks.FLUIDACTOR.get().asItem());
			tabData.accept(IndustryCubedModBlocks.DRAIN.get().asItem());
			tabData.accept(IndustryCubedModBlocks.SEED.get().asItem());
			tabData.accept(IndustryCubedModBlocks.PIPY.get().asItem());
			tabData.accept(IndustryCubedModBlocks.PENSTOCKGATE.get().asItem());
			tabData.accept(IndustryCubedModBlocks.PENSTOCKGATEWINCH.get().asItem());
			tabData.accept(IndustryCubedModBlocks.CK_BPENSTOCKGATEWINCH.get().asItem());
			tabData.accept(IndustryCubedModBlocks.CK_BPENSTOCKGATE.get().asItem());
		}
	}
}