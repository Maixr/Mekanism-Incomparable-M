package com.takenokoshi.mekin.recipe_viewer.jei;

import java.util.ArrayList;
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
import com.takenokoshi.mekin.registries.MekInTieredMachines;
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
import net.neoforged.fml.ModList;

@JeiPlugin
public class MekInJEIPlugin implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return MekInConstants.rl("jei_plugin");
    }

    /**
     * TPS / MeteorCollector 两个 JEI 分类直接 import 了 fr.iglee42.evolvedmekanism 的 GUI 组件与语言类，
     * 没装 Evolved Mekanism 时只要实例化就会 NoClassDefFoundError（整屏 JEI 挂掉）。
     * 所以它们以及它们的配方、催化剂一起按“装了才注册”处理，与 mods.toml 里 evolvedmekanism 是 optional 保持一致。
     */
    private static boolean evolvedMekanismLoaded() {
        return ModList.get().isLoaded("evolvedmekanism");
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
        List<IRecipeCategory<?>> categories = new ArrayList<>();
        categories.add(new ItemStackChemicalToChemicalRecipeCategory(guiHelper, MekInRecipeViewerRecipeType.AET));
        categories.add(new FluidChemicalToBiChemicalRecipeCategory(guiHelper, MekInRecipeViewerRecipeType.CHEMICAL_EXTRACTION));
        categories.add(new FluxCondenserRecipeCategory(guiHelper, MekInRecipeViewerRecipeType.FLUX_CONDENSER));
        categories.add(new ChemicalLeacherRecipeCategory(guiHelper, MekInRecipeViewerRecipeType.LEACHING));
        categories.add(new ItemStackChemicalToItemStackRecipeCategory(guiHelper, MekInRecipeViewerRecipeType.REFINING));
        if (evolvedMekanismLoaded()) {
            categories.add(new MeteorCollectorRecipeCategory(guiHelper, MekInRecipeViewerRecipeType.METEOR_COLLECTOR));
            categories.add(new TPSRecipeCategory(guiHelper, MekInRecipeViewerRecipeType.TEPS));
        }
        registry.addRecipeCategories(categories.toArray(new IRecipeCategory[0]));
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
        if (evolvedMekanismLoaded()) {
            RecipeRegistryHelper.register(registration, MekInRecipeViewerRecipeType.METEOR_COLLECTOR,
                    MekInRecipeTypes.METEOR_COLLECTOR.getRecipes(Minecraft.getInstance().level)
                            .stream().map(MeteorCollectorRVRecipe::createRVRecipes).flatMap(List::stream).toList());
        }
        MekALRecipeRegistryHelper.register(registration, MekInRecipeViewerRecipeType.REFINING,
                MekInRecipeTypes.REFINING);
        if (evolvedMekanismLoaded()) {
            MekALRecipeRegistryHelper.register(registration, MekInRecipeViewerRecipeType.TEPS, MekInRecipeTypes.TEPS);
        }
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        if (!shouldLoad()) {
            return;
        }
        List<IRecipeViewerRecipeType<?>> ourRecipeTypes = new ArrayList<>(List.of(
                MekInRecipeViewerRecipeType.AET,
                MekInRecipeViewerRecipeType.CHEMICAL_EXTRACTION,
                MekInRecipeViewerRecipeType.FLUX_CONDENSER,
                MekInRecipeViewerRecipeType.LEACHING,
                MekInRecipeViewerRecipeType.REFINING));
        if (evolvedMekanismLoaded()) {
            ourRecipeTypes.add(MekInRecipeViewerRecipeType.METEOR_COLLECTOR);
            ourRecipeTypes.add(MekInRecipeViewerRecipeType.TEPS);
        }
        CatalystRegistryHelper.register(registration, ourRecipeTypes.toArray(new IRecipeViewerRecipeType<?>[0]));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.BOILER),
                List.of(MekInTieredMachines.POTENT_BOILER, MekInGen7Machines.GENERATION_7_BOILER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.CRYSTALLIZING),
                List.of(MekInTieredMachines.APEX_CHEMICAL_CRYSTALLIZER,
                        MekInGen7Machines.GENERATION_7_CHEMICAL_CRYSTALLIZER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(MekUtRecipeViewerRecipeType.CHEMICAL_CUT),
                List.of(MekInTieredMachines.PRIME_CHEMICAL_CUTTER, MekInGen7Machines.GENERATION_7_CHEMICAL_CUTTER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.DISSOLUTION),
                List.of(MekInTieredMachines.APEX_CHEMICAL_DISSOLUTION_CHAMBER,
                        MekInGen7Machines.GENERATION_7_CHEMICAL_DISSOLUTION_CHAMBER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.CHEMICAL_INFUSING),
                List.of(MekInTieredMachines.ENHANCED_CHEMICAL_INFUSER, MekInGen7Machines.GENERATION_7_CHEMICAL_INFUSER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.INJECTING),
                List.of(MekInTieredMachines.PRIME_CHEMICAL_INJECTION_CHAMBER,
                        MekInGen7Machines.GENERATION_7_CHEMICAL_INJECTION_CHAMBER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.WASHING),
                List.of(MekInTieredMachines.APEX_CHEMICAL_WASHER, MekInGen7Machines.GENERATION_7_CHEMICAL_WASHER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.CRUSHING),
                List.of(MekInTieredMachines.ENHANCED_CRUSHER, MekInGen7Machines.GENERATION_7_CRUSHER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.SEPARATING),
                List.of(MekInTieredMachines.POTENT_ELECTROLYTIC_SEPARATOR,
                        MekInGen7Machines.GENERATION_7_ELECTROLYTIC_SEPARATOR));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(MekUtRecipeViewerRecipeType.TWEAKED_SMELLTING),
                List.of(MekInTieredMachines.ENHANCED_ENERGIZED_SMELTER, MekInGen7Machines.GENERATION_7_ENERGIZED_SMELTER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.ENRICHING),
                List.of(MekInTieredMachines.ENHANCED_ENRICHMENT_CHAMBER,
                        MekInGen7Machines.GENERATION_7_ENRICHMENT_CHAMBER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(GeneratorsRVRecipeType.FISSION),
                List.of(MekInTieredMachines.PRIME_FISSION_REACTOR, MekInGen7Machines.GENERATION_7_FISSION_REACTOR));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(MekUtRecipeViewerRecipeType.FISSION_REACTOR),
                List.of(MekInTieredMachines.PRIME_FISSION_REACTOR, MekInGen7Machines.GENERATION_7_FISSION_REACTOR));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(MekUtRecipeViewerRecipeType.ICE_MAKING),
                List.of(MekInTieredMachines.POTENT_ICE_MAKER, MekInGen7Machines.GENERATION_7_ICE_MAKER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(MekUtRecipeViewerRecipeType.LAZER_COMPRESS),
                List.of(MekInTieredMachines.APEX_LAZER_COMPRESS_NUCLEO_SYNTHESIZER,
                        MekInGen7Machines.GENERATION_7_LAZER_COMPRESS_NUCLEO_SYNTHESIZER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.COMPRESSING),
                List.of(MekInTieredMachines.POTENT_OSMIUM_COMPRESSOR, MekInGen7Machines.GENERATION_7_OSMIUM_COMPRESSOR));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.PAINTING),
                List.of(MekInTieredMachines.POTENT_PAINTING_MACHINE, MekInGen7Machines.GENERATION_7_PAINTING_MACHINE));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.SAWING),
                List.of(MekInTieredMachines.ENHANCED_PRECISION_SAWMILL, MekInGen7Machines.GENERATION_7_PRECISION_SAWMILL));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.PURIFYING),
                List.of(MekInTieredMachines.POTENT_PURIFICATION_CHAMBER,
                        MekInGen7Machines.GENERATION_7_PURIFICATION_CHAMBER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.CONDENSENTRATING),
                List.of(MekInTieredMachines.ENHANCED_ROTARY_CONDENSENTRATOR,
                        MekInGen7Machines.GENERATION_7_ROTARY_CONDENSENTRATOR));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.DECONDENSENTRATING),
                List.of(MekInTieredMachines.ENHANCED_ROTARY_CONDENSENTRATOR,
                        MekInGen7Machines.GENERATION_7_ROTARY_CONDENSENTRATOR));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(MekUtRecipeViewerRecipeType.SMALL_DIGITAL_ASSEMBLER),
                List.of(MekInTieredMachines.POTENT_SMALL_DIGITAL_ASSEMBLER,
                        MekInGen7Machines.GENERATION_7_SMALL_DIGITAL_ASSEMBLER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(MekUtRecipeViewerRecipeType.SMALL_DIGITAL_REACTION_CHAMBER),
                List.of(MekInTieredMachines.PRIME_SMALL_DIGITAL_REACTION_CHAMBER,
                        MekInGen7Machines.GENERATION_7_SMALL_DIGITAL_REACTION_CHAMBER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(MekUtRecipeViewerRecipeType.SPS),
                List.of(MekInTieredMachines.APEX_SUPERCRITICAL_PHASE_SHIFTER,
                        MekInGen7Machines.GENERATION_7_SUPERCRITICAL_PHASE_SHIFTER));
        CatalystRegistryHelper.register(registration,
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.EVAPORATING),
                List.of(MekInTieredMachines.POTENT_THERMAL_EVAPORATION_PLANT,
                        MekInGen7Machines.GENERATION_7_THERMAL_EVAPORATION_PLANT));
    }

}
