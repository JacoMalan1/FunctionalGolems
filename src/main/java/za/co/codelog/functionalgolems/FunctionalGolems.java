package za.co.codelog.functionalgolems;

import org.slf4j.Logger;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import za.co.codelog.functionalgolems.block.FGBlocks;
import za.co.codelog.functionalgolems.entity.FGEntities;
import za.co.codelog.functionalgolems.item.FGItems;

@Mod(FunctionalGolems.MODID)
public class FunctionalGolems {
    public static final String MODID = "functionalgolems";
    public static final Logger LOGGER = LogUtils.getLogger();

    public FunctionalGolems(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        FGBlocks.BLOCKS.register(modEventBus);
        FGItems.ITEMS.register(modEventBus);
		FGEntities.ENTITY_TYPES.register(modEventBus);

        NeoForge.EVENT_BUS.register(this);

        modEventBus.addListener(this::addCreative);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }
}
