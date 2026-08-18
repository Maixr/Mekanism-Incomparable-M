package com.takenokoshi.mekin.mixin.minecraft;

import java.util.LinkedHashMap;
import java.util.Map;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import com.google.gson.JsonElement;
import com.takenokoshi.mekin.config.MekInConfig;
import com.takenokoshi.mekin.core.MekInConstants;
import com.takenokoshi.mekut.core.MekUtConstants;

import mekanism.common.Mekanism;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeManager;

@Mixin(value = { RecipeManager.class }, remap = true)
public class RecipeManagerMixin {
    @ModifyVariable(method = "apply", at = @At("HEAD"), argsOnly = true)
    private Map<ResourceLocation, JsonElement> mekanism_incomparable$removeRecipeById(
            Map<ResourceLocation, JsonElement> original) {
        LinkedHashMap<ResourceLocation, JsonElement> result = new LinkedHashMap<>(original);
        if (MekInConfig.recipe.controlCircuitAndAlloy.getAsBoolean()) {
            // remove default alloy recipe.
            result.remove(Mekanism.rl("metallurgic_infusing/alloy/infused"));
            result.remove(Mekanism.rl("metallurgic_infusing/alloy/reinforced"));
            result.remove(Mekanism.rl("metallurgic_infusing/alloy/atomic"));
            result.remove(MekUtConstants.rl("metallurgic_infusing/elastic_alloy"));
            result.remove(MekUtConstants.rl("metallurgic_infusing/convergent_alloy"));
            result.remove(MekUtConstants.rl("metallurgic_infusing/composite_alloy"));
            // remove default control circuit recipe.
            result.remove(Mekanism.rl("control_circuit/basic"));
            result.remove(Mekanism.rl("control_circuit/advanced"));
            result.remove(Mekanism.rl("control_circuit/elite"));
            result.remove(Mekanism.rl("control_circuit/ultimate"));
            result.remove(Mekanism.rl("control_circuit/infused_advanced"));
            result.remove(Mekanism.rl("control_circuit/infused_elite"));
            result.remove(Mekanism.rl("control_circuit/infused_ultimate"));
            result.remove(MekUtConstants.rl("crafting/digital_control_circuit"));
            result.remove(MekUtConstants.rl("crafting/standard_control_circuit"));
            result.remove(MekUtConstants.rl("crafting/augment_control_circuit"));
            result.remove(ResourceLocation.fromNamespaceAndPath("emextras", "alloying/circuit/advanced"));
            result.remove(ResourceLocation.fromNamespaceAndPath("emextras", "alloying/circuit/elite"));
            result.remove(ResourceLocation.fromNamespaceAndPath("emextras", "alloying/circuit/ultimate"));
        } else {
            result.remove(MekInConstants.rl("alloy/infused"));
            result.remove(MekInConstants.rl("alloy/infused_easy"));
            result.remove(MekInConstants.rl("alloy/reinforced"));
            result.remove(MekInConstants.rl("alloy/reinforced_easy"));
            result.remove(MekInConstants.rl("alloy/atomic"));
            result.remove(MekInConstants.rl("alloy/atomic_easy"));
            result.remove(MekInConstants.rl("alloy/elastic"));
            result.remove(MekInConstants.rl("alloy/elastic_easy"));
            result.remove(MekInConstants.rl("alloy/convergent"));
            result.remove(MekInConstants.rl("alloy/composite"));
        }

        if (MekInConfig.recipe.processing.getAsBoolean()) {
            // remove processing recipes
            for (String name : new String[] { "gold", "iron", "osmium", "copper", "tin", "uranium", "lead" }) {
                result.remove(Mekanism.rl("processing/" + name + "/clump/from_ore"));
                result.remove(Mekanism.rl("processing/" + name + "/clump/from_raw_block"));
                result.remove(Mekanism.rl("processing/" + name + "/clump/from_raw_ore"));
                result.remove(Mekanism.rl("processing/" + name + "/clump/from_shard"));
                result.remove(Mekanism.rl("processing/" + name + "/dust/from_ore"));
                result.remove(Mekanism.rl("processing/" + name + "/dust/from_raw_block"));
                result.remove(Mekanism.rl("processing/" + name + "/dust/from_raw_ore"));
                result.remove(Mekanism.rl("processing/" + name + "/shard/from_ore"));
                result.remove(Mekanism.rl("processing/" + name + "/shard/from_raw_block"));
                result.remove(Mekanism.rl("processing/" + name + "/shard/from_raw_ore"));
                result.remove(Mekanism.rl("processing/" + name + "/slurry/clean"));
                result.remove(Mekanism.rl("processing/" + name + "/slurry/dirty/from_ore"));
                result.remove(Mekanism.rl("processing/" + name + "/slurry/dirty/from_raw_block"));
                result.remove(Mekanism.rl("processing/" + name + "/slurry/dirty/from_raw_ore"));
            }
            for (String name : new String[] { "amethyst", "coal", "diamond", "emerald",
                    "fluorite", "lapis_lazuli", "quartz", "redstone", "netherite", }) {
                result.remove(MekUtConstants.rl("processing/" + name + "/clump/from_raw"));
                result.remove(MekUtConstants.rl("processing/" + name + "/clump/from_raw_block"));
                result.remove(MekUtConstants.rl("processing/" + name + "/clump/from_shard"));
                result.remove(MekUtConstants.rl("processing/" + name + "/slurry/clean"));
                result.remove(MekUtConstants.rl("processing/" + name + "/slurry/dirty/from_raw"));
                result.remove(MekUtConstants.rl("processing/" + name + "/slurry/dirty/from_raw_block"));
                result.remove(MekUtConstants.rl("processing/" + name + "/final/from_raw"));
                result.remove(MekUtConstants.rl("processing/" + name + "/final/from_raw_block"));
                result.remove(MekUtConstants.rl("processing/" + name + "/dust/from_raw"));
                result.remove(MekUtConstants.rl("processing/" + name + "/dust/from_raw_block"));
                result.remove(MekUtConstants.rl("processing/" + name + "/shard/from_raw"));
                result.remove(MekUtConstants.rl("processing/" + name + "/shard/from_raw_block"));
            }
            result.remove(ResourceLocation.fromNamespaceAndPath("mekanism_extras",
                    "processing/" + "naquadah" + "/clump/from_ore"));
            result.remove(ResourceLocation.fromNamespaceAndPath("mekanism_extras",
                    "processing/" + "naquadah" + "/clump/from_raw_block"));
            result.remove(ResourceLocation.fromNamespaceAndPath("mekanism_extras",
                    "processing/" + "naquadah" + "/clump/from_raw_ore"));
            result.remove(ResourceLocation.fromNamespaceAndPath("mekanism_extras",
                    "processing/" + "naquadah" + "/clump/from_shard"));
            result.remove(ResourceLocation.fromNamespaceAndPath("mekanism_extras",
                    "processing/" + "naquadah" + "/dust/from_ore"));
            result.remove(ResourceLocation.fromNamespaceAndPath("mekanism_extras",
                    "processing/" + "naquadah" + "/dust/from_raw_block"));
            result.remove(ResourceLocation.fromNamespaceAndPath("mekanism_extras",
                    "processing/" + "naquadah" + "/dust/from_raw_ore"));
            result.remove(ResourceLocation.fromNamespaceAndPath("mekanism_extras",
                    "processing/" + "naquadah" + "/shard/from_ore"));
            result.remove(ResourceLocation.fromNamespaceAndPath("mekanism_extras",
                    "processing/" + "naquadah" + "/shard/from_raw_block"));
            result.remove(ResourceLocation.fromNamespaceAndPath("mekanism_extras",
                    "processing/" + "naquadah" + "/shard/from_raw_ore"));
            result.remove(
                    ResourceLocation.fromNamespaceAndPath("mekanism_extras",
                            "processing/" + "naquadah" + "/slurry/clean"));
            result.remove(ResourceLocation.fromNamespaceAndPath("mekanism_extras",
                    "processing/" + "naquadah" + "/slurry/dirty/from_ore"));
            result.remove(ResourceLocation.fromNamespaceAndPath("mekanism_extras",
                    "processing/" + "naquadah" + "/slurry/dirty/from_raw_block"));
            result.remove(ResourceLocation.fromNamespaceAndPath("mekanism_extras",
                    "processing/" + "naquadah" + "/slurry/dirty/from_raw_ore"));
        } else {
            for (String name : new String[] { "amethyst", "coal", "copper", "diamond", "emerald", "fluorite", "gold",
                    "iron", "lapis_lazuli", "lead", "naquadah", "netherite", "osmium", "quartz", "redstone", "tin",
                    "uranium", }) {
                result.remove(MekInConstants.rl("processing/" + name + "/dirty_slurry/from_raw"));
                result.remove(MekInConstants.rl("processing/" + name + "/clean_slurry/washing"));
                result.remove(MekInConstants.rl("processing/" + name + "/shard/from_raw"));
                result.remove(MekInConstants.rl("processing/" + name + "/clump/from_shard"));
                result.remove(MekInConstants.rl("processing/" + name + "/clump/from_raw"));
                result.remove(MekInConstants.rl("processing/" + name + "/dust/from_raw"));
                result.remove(MekInConstants.rl("processing/" + name + "/gem/from_raw"));
            }
        }
        // This should always be removed.
        result.remove(Mekanism.rl("processing/netherite/dust_to_ancient_debris"));

        return result;
    }
}
