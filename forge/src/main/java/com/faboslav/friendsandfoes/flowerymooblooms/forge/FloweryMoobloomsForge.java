package com.faboslav.friendsandfoes.flowerymooblooms.forge;

import com.faboslav.friendsandfoes.flowerymooblooms.FloweryMooblooms;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(FloweryMooblooms.MOD_ID)
@SuppressWarnings({"all", "deprecated", "removal"})
public final class FloweryMoobloomsForge
{
	public FloweryMoobloomsForge() {
		IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

		modEventBus.addListener(FloweryMoobloomsForge::init);
	}

	private static void init(final FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
		});
	}
}
