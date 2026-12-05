package cc.cassian.pyrite.item;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.item.Item;

public class PyriteBoatItem extends BoatItem {
	public PyriteBoatItem(EntityType<? extends AbstractBoat> boatEntityType, Properties properties) {
		super(
				//? if >=26.4 {
				/*properties.spawns(boatEntityType)
				*///?} else {
				boatEntityType, properties
				//?}
		);
	}
}
