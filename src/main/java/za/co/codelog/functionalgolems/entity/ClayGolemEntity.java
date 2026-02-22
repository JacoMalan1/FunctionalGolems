package za.co.codelog.functionalgolems.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;

public class ClayGolemEntity extends Mob {
	public ClayGolemEntity(EntityType<? extends ClayGolemEntity> entityType, Level level) {
		super(entityType, level);
	}
}
