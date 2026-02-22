package za.co.codelog.functionalgolems.data;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import za.co.codelog.functionalgolems.FunctionalGolems;

@EventBusSubscriber(modid = FunctionalGolems.MODID, value = Dist.CLIENT)
public class FGDataGeneration {
	@SubscribeEvent
	public static void gatherData(GatherDataEvent event) {
	}
}
