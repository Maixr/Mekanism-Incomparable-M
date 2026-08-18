package com.takenokoshi.mekin.config;

import java.util.Map;

import mekanism.common.config.IMekanismConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.IConfigSpec;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;

public class MekInConfigHelper {

    public static void registerConfig(Map<IConfigSpec, IMekanismConfig> knownConfigs, ModContainer modContainer,
            IMekanismConfig config) {
        modContainer.registerConfig(config.getConfigType(), config.getConfigSpec(),
                "Mekanism-Incomparable" + "/" + config.getFileName() + ".toml");
        knownConfigs.put(config.getConfigSpec(), config);
    }

    public static void onConfigLoad(ModConfigEvent event, String modid,
            Map<IConfigSpec, IMekanismConfig> knownConfigs) {
        ModConfig config = event.getConfig();
        if (config.getModId().equals(modid)) {
            IMekanismConfig mekanismConfig = knownConfigs.get(config.getSpec());
            if (mekanismConfig != null) {
                mekanismConfig.clearCache(event instanceof ModConfigEvent.Unloading);
            }
        }
    }
}
