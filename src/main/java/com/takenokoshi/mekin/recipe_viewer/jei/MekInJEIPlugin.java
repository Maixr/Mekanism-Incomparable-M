package com.takenokoshi.mekin.recipe_viewer.jei;

import java.util.List;

import com.takenokoshi.mekaddonlib.recipe_viewer.jei.MekALRecipeRegistryHelper;
import com.takenokoshi.mekin.core.MekInConstants;
import com.takenokoshi.mekin.recipe_viewer.jei.category.ChemicalLeacherRecipeCategory;
import com.takenokoshi.mekin.recipe_viewer.jei.category.FluidChemicalToBiChemicalRecipeCategory;
import com.takenokoshi.mekin.recipe_viewer.jei.category.FluxCondenserRecipeCategory;
import com.takenokoshi.mekin.recipe_viewer.jei.category.ItemStackChemicalToChemicalRecipeCategory;
import com.takenokoshi.mekin.recipe_viewer.jei.category.MeteorCollectorRecipeCategory;
import com.takenokoshi.mekin.recipe_viewer.jei.category.TPSRecipeCategory;
import com.takenokoshi.mekin.recipe_viewer.recipe.FluxCondenserRVRecipe;
import com.takenokoshi.mekin.recipe_viewer.recipe.MeteorCollectorRVRecipe;
import com.takenokoshi.mekin.recipe_viewer.type.MekInRecipeViewerRecipeType;
import com.takenokoshi.mekin.registries.MekInx20Machines;
import com.takenokoshi.mekin.registries.MekInBlocks;
import com.takenokoshi.mekin.registries.MekInGen7Machines;
import com.takenokoshi.mekin.registries.MekInItems;
import com.takenokoshi.mekin.registries.MekInMachines;
import com.takenokoshi.mekin.registries.MekInRecipeTypes;
import com.takenokoshi.mekut.recipe_viewer.type.MekUtRecipeViewerRecipeType;

import mekanism.client.recipe_viewer.jei.CatalystRegistryHelper;
import mekanism.client.recipe_viewer.jei.MekanismJEI;
import mekanism.client.recipe_viewer.jei.RecipeRegistryHelper;
import mekanism.client.recipe_viewer.jei.machine.ItemStackChemicalToItemStackRecipeCategory;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.client.recipe_viewer.type.RecipeViewerRecipeType;
import mekanism.generators.client.recipe_viewer.GeneratorsRVRecipeType;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.ISubtypeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;

@JeiPlugin
public class MekInJEIPlugin implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return MekInConstants.rl("jei_plugin");
    }

    public static boolean shouldLoad() {
        // Skip handling if both EMI and JEI are loaded as otherwise some things behave
        // strangely
        // MekIn doesn't have emi integration now, so this method should return true.
        // return !Mekanism.hooks.emi.isLoaded();
        return true;
    }

    @Override
    public void registerItemSubtypes(ISubtypeRegistration registration) {
        if (shouldLoad()) {
            MekanismJEI.registerItemSubtypes(registration, MekInItems.ITEMS.getEntries());
            MekanismJEI.registerItemSubtypes(registration, MekInBlocks.BLOCKS.getSecondaryEntries());
            MekanismJEI.registerItemSubtypes(registration, MekInMachines.MACHINES.blockRegister.getSecondaryEntries());
        }
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registry) {
        if (!shouldLoad()) {
            return;
        }
        IGuiHelper guiHelper = registry.getJeiHelpers().getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] {
                new ItemStackChemicalToChemicalRecipeCategory(guiHelper, MekInRecipeViewerRecipeType.AET),
                new FluidChemicalToBiChemicalRecipeCategory(guiHelper, MekInRecipeViewerRecipeType.CHEMICAL_EXTRACTION),
                new FluxCondenserRecipeCategory(guiHelper, MekInRecipeViewerRecipeType.FLUX_CONDENSER),
                new ChemicalLeacherRecipeCategory(guiHelper, MekInRecipeViewerRecipeType.LEACHING),
                new MeteorCollectorRecipeCategory(guiHelper, MekInRecipeViewerRecipeType.METEOR_COLLECTOR),
                new ItemStackChemicalToItemStackRecipeCategory(guiHelper, MekInRecipeViewerRecipeType.REFINING),
                new TPSRecipeCategory(guiHelper, MekInRecipeViewerRecipeType.TEPS),
        });
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        if (!shouldLoad()) {
            return;
        }
        MekALRecipeRegistryHelper.register(registration, MekInRecipeViewerRecipeType.AET,
                MekInRecipeTypes.AET);
        MekALRecipeRegistryHelper.register(registration, MekInRecipeViewerRecipeType.CHEMICAL_EXTRACTION,
                MekInRecipeTypes.CHEMICAL_EXTRACTION);
        RecipeRegistryHelper.register(registration, MekInRecipeViewerRecipeType.FLUX_CONDENSER,
                FluxCondenserRVRecipe.getFluxCondenserRecipes());
        MekALRecipeRegistryHelper.register(registration, MekInRecipeViewerRecipeType.LEACHING,
                MekInRecipeTypes.LEACHING);
        RecipeRegistryHelper.register(registration, MekInRecipeViewerRecipeType.METEOR_COLLECTOR,
                MekInRecipeTypes.METEOR_COLLECTOR.getRecipes(Minecraft.getInstance().level)
                        .stream().map(MeteorCollectorRVRecipe::createRVRecipes).flatMap(List::stream).toList());
        MekALRecipeRegistryHelper.register(registration, MekInRecipeViewerRecipeType.REFINING,
                MekInRecipeTypes.REFINING);
        MekALRecipeRegistryHelper.register(registration, MekInRecipeViewerRecipeType.TEPS, MekInRecipeTypes.TEPS);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        if (!shouldLoad()) {
            return;
        }
        CatalystRegistryHelper.register(registration, new IRecipeViewerRecipeType[] {
                MekInRecipeViewerRecipeType.AET,
                MekInRecipeViewerRecipeType.CHEMICAL_EXTRACTION,
                MekInRecipeViewerRecipeType.FLUX_CONDENSER,
                MekInRecipeViewerRecipeType.LEACHING,
                MekInRecipeViewerRecipeType.METEOR_COLLECTOR,
                MekInRecipeViewerRecipeType.REFINING,
                MekInRecipeViewerRecipeType.TEPS,
        });
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.BOILER),
                List.of(MekInx20Machines.POTENT_BOILER, MekInGen7Machines.GENERATION_7_BOILER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.CRYSTALLIZING),
                List.of(MekInx20Machines.APEX_CHEMICAL_CRYSTALLIZER,
                        MekInGen7Machines.GENERATION_7_CHEMICAL_CRYSTALLIZER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(MekUtRecipeViewerRecipeType.CHEMICAL_CUT),
                List.of(MekInx20Machines.PRIME_CHEMICAL_CUTTER, MekInGen7Machines.GENERATION_7_CHEMICAL_CUTTER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.DISSOLUTION),
                List.of(MekInx20Machines.APEX_CHEMICAL_DISSOLUTION_CHAMBER,
                        MekInGen7Machines.GENERATION_7_CHEMICAL_DISSOLUTION_CHAMBER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.CHEMICAL_INFUSING),
                List.of(MekInx20Machines.ENHANCED_CHEMICAL_INFUSER, MekInGen7Machines.GENERATION_7_CHEMICAL_INFUSER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.INJECTING),
                List.of(MekInx20Machines.PRIME_CHEMICAL_INJECTION_CHAMBER,
                        MekInGen7Machines.GENERATION_7_CHEMICAL_INJECTION_CHAMBER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.WASHING),
                List.of(MekInx20Machines.APEX_CHEMICAL_WASHER, MekInGen7Machines.GENERATION_7_CHEMICAL_WASHER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.CRUSHING),
                List.of(MekInx20Machines.ENHANCED_CRUSHER, MekInGen7Machines.GENERATION_7_CRUSHER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.SEPARATING),
                List.of(MekInx20Machines.POTENT_ELECTROLYTIC_SEPARATOR,
                        MekInGen7Machines.GENERATION_7_ELECTROLYTIC_SEPARATOR));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(MekUtRecipeViewerRecipeType.TWEAKED_SMELLTING),
                List.of(MekInx20Machines.ENHANCED_ENERGIZED_SMELTER, MekInGen7Machines.GENERATION_7_ENERGIZED_SMELTER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.ENRICHING),
                List.of(MekInx20Machines.ENHANCED_ENRICHMENT_CHAMBER,
                        MekInGen7Machines.GENERATION_7_ENRICHMENT_CHAMBER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(GeneratorsRVRecipeType.FISSION),
                List.of(MekInx20Machines.PRIME_FISSION_REACTOR, MekInGen7Machines.GENERATION_7_FISSION_REACTOR));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(MekUtRecipeViewerRecipeType.FISSION_REACTOR),
                List.of(MekInx20Machines.PRIME_FISSION_REACTOR, MekInGen7Machines.GENERATION_7_FISSION_REACTOR));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(MekUtRecipeViewerRecipeType.ICE_MAKING),
                List.of(MekInx20Machines.POTENT_ICE_MAKER, MekInGen7Machines.GENERATION_7_ICE_MAKER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(MekUtRecipeViewerRecipeType.LAZER_COMPRESS),
                List.of(MekInx20Machines.APEX_LAZER_COMPRESS_NUCLEO_SYNTHESIZER,
                        MekInGen7Machines.GENERATION_7_LAZER_COMPRESS_NUCLEO_SYNTHESIZER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.COMPRESSING),
                List.of(MekInx20Machines.POTENT_OSMIUM_COMPRESSOR, MekInGen7Machines.GENERATION_7_OSMIUM_COMPRESSOR));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.PAINTING),
                List.of(MekInx20Machines.POTENT_PAINTING_MACHINE, MekInGen7Machines.GENERATION_7_PAINTING_MACHINE));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.SAWING),
                List.of(MekInx20Machines.ENHANCED_PRECISION_SAWMILL, MekInGen7Machines.GENERATION_7_PRECISION_SAWMILL));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.PURIFYING),
                List.of(MekInx20Machines.POTENT_PURIFICATION_CHAMBER,
                        MekInGen7Machines.GENERATION_7_PURIFICATION_CHAMBER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.CONDENSENTRATING),
                List.of(MekInx20Machines.ENHANCED_ROTARY_CONDENSENTRATOR,
                        MekInGen7Machines.GENERATION_7_ROTARY_CONDENSENTRATOR));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.DECONDENSENTRATING),
                List.of(MekInx20Machines.ENHANCED_ROTARY_CONDENSENTRATOR,
                        MekInGen7Machines.GENERATION_7_ROTARY_CONDENSENTRATOR));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(MekUtRecipeViewerRecipeType.SMALL_DIGITAL_ASSEMBLER),
                List.of(MekInx20Machines.POTENT_SMALL_DIGITAL_ASSEMBLER,
                        MekInGen7Machines.GENERATION_7_SMALL_DIGITAL_ASSEMBLER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(MekUtRecipeViewerRecipeType.SMALL_DIGITAL_REACTION_CHAMBER),
                List.of(MekInx20Machines.PRIME_SMALL_DIGITAL_REACTION_CHAMBER,
                        MekInGen7Machines.GENERATION_7_SMALL_DIGITAL_REACTION_CHAMBER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(MekUtRecipeViewerRecipeType.SPS),
                List.of(MekInx20Machines.APEX_SUPERCRITICAL_PHASE_SHIFTER,
                        MekInGen7Machines.GENERATION_7_SUPERCRITICAL_PHASE_SHIFTER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.EVAPORATING),
                List.of(MekInx20Machines.POTENT_THERMAL_EVAPORATION_PLANT,
                        MekInGen7Machines.GENERATION_7_THERMAL_EVAPORATION_PLANT));
    }

}
