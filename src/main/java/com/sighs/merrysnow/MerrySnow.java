package com.sighs.merrysnow;

import com.sighs.merrysnow.event.handler.MerrySnowEventHandler;
import com.sighs.merrysnow.init.MerryCommands;
import fuzs.forgeconfigapiport.fabric.api.v6.ConfigRegistry;
import fuzs.forgeconfigapiport.fabric.fml.config.ModConfig;
import net.fabricmc.api.ModInitializer;

public class MerrySnow implements ModInitializer {
    public static final String MODID = "merrysnow";

    @Override
    public void onInitialize() {
        // LOCAL replaces COMMON in v6. Keep the filename used by existing installations.
        ConfigRegistry.INSTANCE.register(MODID, ModConfig.Type.LOCAL, Config.SPEC, MODID + "-common.toml");
        MerryCommands.init();
        MerrySnowEventHandler.init();
    }
}
