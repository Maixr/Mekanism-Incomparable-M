package com.takenokoshi.mekin.config;

import org.jetbrains.annotations.Nullable;

import com.takenokoshi.mekin.core.MekInConstants;

import mekanism.common.config.IConfigTranslation;
import mekanism.common.config.TranslationPreset;
import net.minecraft.Util;

public enum MekInConfigTranslation implements IConfigTranslation {

    RECIPE_CONTROL_CIRCUIT_AND_ALLOY(
            "recipe.control_circuit_and_alloy",
            "Will modify recipes of control circuit & alloy",
            "true or false"),
    RECIPE_PROCESSING(
            "recipe.processing",
            "Will modify processing recipes",
            "true or false"),
    ;

    private final String key;
    private final String title;
    private final String tooltip;
    @Nullable
    private final String button;

    MekInConfigTranslation(TranslationPreset preset, String type) {
        this(preset.path(type), preset.title(type), preset.tooltip(type));
    }

    MekInConfigTranslation(TranslationPreset preset, String type, String tooltipSuffix) {
        this(preset.path(type), preset.title(type), preset.tooltip(type) + tooltipSuffix);
    }

    MekInConfigTranslation(String path, String title, String tooltip) {
        this(path, title, tooltip, false);
    }

    MekInConfigTranslation(String path, String title, String tooltip, boolean isSection) {
        this(path, title, tooltip, IConfigTranslation.getSectionTitle(title, isSection));
    }

    MekInConfigTranslation(String path, String title, String tooltip, @Nullable String button) {
        this.key = Util.makeDescriptionId("configuration", MekInConstants.rl(path));
        this.title = title;
        this.tooltip = tooltip;
        this.button = button;
    }

    @Override
    public String getTranslationKey() {
        return key;
    }

    @Override
    public String title() {
        return title;
    }

    @Override
    public String tooltip() {
        return tooltip;
    }

    @Override
    public @Nullable String button() {
        return button;
    }
}
