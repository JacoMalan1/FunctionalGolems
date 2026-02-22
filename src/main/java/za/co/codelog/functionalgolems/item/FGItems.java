package za.co.codelog.functionalgolems.item;

import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import za.co.codelog.functionalgolems.FunctionalGolems;

public class FGItems {
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FunctionalGolems.MODID);
	public static final DeferredItem<GolemWrenchItem> GOLEM_WRENCH = ITEMS.registerItem("golem_wrench",
			props -> new GolemWrenchItem(props));
}
