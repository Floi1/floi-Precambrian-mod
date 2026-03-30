/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.floisprecambrian.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.floisprecambrian.client.model.ModelAkrophyllas;

@EventBusSubscriber(Dist.CLIENT)
public class FloisPrecambrianModModels {
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(ModelAkrophyllas.LAYER_LOCATION, ModelAkrophyllas::createBodyLayer);
	}
}