package net.mcreator.industry_cubed.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.HumanoidModel;

import net.mcreator.industry_cubed.entity.OrangejuiceentityEntity;

public class OrangejuiceentityRenderer extends HumanoidMobRenderer<OrangejuiceentityEntity, HumanoidModel<OrangejuiceentityEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("industry_cubed:textures/entities/orange_juice.png");

	public OrangejuiceentityRenderer(EntityRendererProvider.Context context) {
		super(context, new HumanoidModel<OrangejuiceentityEntity>(context.bakeLayer(ModelLayers.PLAYER)), 0.5f);
		this.addLayer(new HumanoidArmorLayer(this, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)), new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), context.getModelManager()));
	}

	@Override
	public ResourceLocation getTextureLocation(OrangejuiceentityEntity entity) {
		return entityTexture;
	}
}