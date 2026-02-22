package za.co.codelog.functionalgolems.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import za.co.codelog.functionalgolems.FunctionalGolems;
import za.co.codelog.functionalgolems.client.renderer.ClayGolemRenderer;
import za.co.codelog.functionalgolems.data.model.ClayGolemModel;
import za.co.codelog.functionalgolems.entity.FGEntities;

@Mod(value = FunctionalGolems.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = FunctionalGolems.MODID, value = Dist.CLIENT)
public class FunctionalGolemsClient {
    public FunctionalGolemsClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
    }

	@SubscribeEvent
	public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(FGEntities.CLAY_GOLEM_ENTITY.get(), ClayGolemRenderer::new);
	}

	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(ClayGolemModel.LAYER_LOCATION, ClayGolemModel::createBodyLayer);
	}

	@SubscribeEvent
	public static void createDefaultAttributes(EntityAttributeCreationEvent event) {
		FGEntities.registerAttributes(event);
	}
}
