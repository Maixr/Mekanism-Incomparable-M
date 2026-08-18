package com.takenokoshi.mekin.config;

import mekanism.common.config.BaseMekanismConfig;
import mekanism.common.config.value.CachedBooleanValue;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.config.ModConfig.Type;
import net.neoforged.neoforge.common.ModConfigSpec;

public class MekInRecipeConfig extends BaseMekanismConfig {

    private final ModConfigSpec configSpec;

    public final CachedBooleanValue controlCircuitAndAlloy;
    public final CachedBooleanValue processing;

    MekInRecipeConfig() {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        controlCircuitAndAlloy = CachedBooleanValue.wrap(this, MekInConfigTranslation.RECIPE_CONTROL_CIRCUIT_AND_ALLOY
                .applyToBuilder(builder).define("modify control circuit & alloy recipes", true));
        processing = CachedBooleanValue.wrap(this, MekInConfigTranslation.RECIPE_PROCESSING
                .applyToBuilder(builder).define("modify processing recipes", true));
        configSpec = builder.build();
    }

    @Override
    public ModConfigSpec getConfigSpec() {
        return configSpec;
    }

    @Override
    public Type getConfigType() {
        return ModConfig.Type.STARTUP;
    }

    @Override
    public String getFileName() {
        return "recipe";
    }

    @Override
    public String getTranslation() {
        return "Recipe Config";
    }

}
