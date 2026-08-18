package com.takenokoshi.mekin.recipe.building;

import com.takenokoshi.mekin.core.MekInConstants;
import com.takenokoshi.mekin.registries.MekInItems;
import com.takenokoshi.mekut.recipe.builder.ItemStackListFluidChemicalToItemFluidChemicalRecipeBuilder;

import fixdol.mekanismelements.common.registries.MSGases;
import fixdol.mekanismelements.common.registries.MSItems;
import mekanism.api.chemical.ChemicalStack;
import net.minecraft.data.recipes.RecipeOutput;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.fluids.FluidStack;

public class SDRCRecipes {
    public static void buildRecipes(RecipeOutput output) {
        ItemStackListFluidChemicalToItemFluidChemicalRecipeBuilder
                .smallDigitalReactionChamber(MekInItems.NEUTROLIGHT_PELLET.asStack(1), FluidStack.EMPTY,
                        ChemicalStack.EMPTY)
                .addItemInput(MSItems.NEUTRON_SOURCE_PELLET, 65536)
                .addItemInput(Tags.Items.DUSTS_GLOWSTONE, 1024)
                .setFluidInput(Tags.Fluids.LAVA, 80000)
                .setChemicalInput(MSGases.CALIFORNIUM.asStack(2_000_000L))
                .build(output, MekInConstants.rl("small_digital_reaction_chamber/neutrolight_pellet"));
    }
}
