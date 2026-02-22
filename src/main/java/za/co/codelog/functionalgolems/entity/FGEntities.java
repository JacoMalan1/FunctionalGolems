package za.co.codelog.functionalgolems.entity;

import java.util.function.Supplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import za.co.codelog.functionalgolems.FunctionalGolems;

public class FGEntities {
	public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE,
			FunctionalGolems.MODID);

	public static final Supplier<EntityType<ClayGolemEntity>> CLAY_GOLEM_ENTITY = ENTITY_TYPES.register("clay_golem",
			() -> EntityType.Builder.of(
					ClayGolemEntity::new, MobCategory.MISC)
					.sized(0.6f, 1.8f)
					.build(ResourceKey.create(Registries.ENTITY_TYPE,
							ResourceLocation.fromNamespaceAndPath(FunctionalGolems.MODID, "clay_golem")).toString()));

	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(CLAY_GOLEM_ENTITY.get(), ClayGolemEntity.createMobAttributes().build());
	}
}
