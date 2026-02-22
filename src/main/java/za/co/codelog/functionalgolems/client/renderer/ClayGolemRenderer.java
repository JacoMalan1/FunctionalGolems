package za.co.codelog.functionalgolems.client.renderer;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;
import za.co.codelog.functionalgolems.FunctionalGolems;
import za.co.codelog.functionalgolems.data.model.ClayGolemModel;
import za.co.codelog.functionalgolems.entity.ClayGolemEntity;

public class ClayGolemRenderer extends MobRenderer<ClayGolemEntity, ClayGolemModel> {
	public ClayGolemRenderer(EntityRendererProvider.Context context) {
		super(context, new ClayGolemModel(context.bakeLayer(ClayGolemModel.LAYER_LOCATION)), 0.5f);
	}

	public ClayGolemRenderer(Context context, ClayGolemModel model, float shadowRadius) {
		super(context, model, shadowRadius);
	}

	@Override
	public ResourceLocation getTextureLocation(ClayGolemEntity entity) {
		return ResourceLocation.fromNamespaceAndPath(FunctionalGolems.MODID, "textures/entity/clay_golem.png");
	}
}
