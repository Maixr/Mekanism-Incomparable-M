package com.takenokoshi.mekin.recipe.building;

import fixdol.mekanismelements.common.registries.MSGases;
import fixdol.mekanismelements.common.registries.MSItems;
import com.takenokoshi.mekin.core.MekInConstants;
import com.takenokoshi.mekin.registries.MekInBlocks;
import com.takenokoshi.mekin.registries.MekInItems;
import com.takenokoshi.mekut.recipe.builder.ItemStackListFluidChemicalToItemRecipeBuilder;
import com.takenokoshi.mekut.registries.MekUtChemicals;
import com.takenokoshi.mekut.registries.MekUtItems;

import mekanism.common.registries.MekanismChemicals;
import mekanism.common.registries.MekanismFluids;
import mekanism.common.registries.MekanismItems;
import mekanism.common.tags.MekanismTags;
import mekanism.generators.common.registries.GeneratorsChemicals;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.Tags;

public class ControlMatrixRecipes {

    public static void buildRecipes(RecipeOutput output) {
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInBlocks.BASIC_CONTROL_MATRIX.asItem(), 1))
                .addItemInput(MekanismItems.BASIC_CONTROL_CIRCUIT.asStack(4))
                .addItemInput(MekanismTags.Items.DUSTS_LITHIUM, 4)
                .addItemInput(MSItems.DUST_CALCIUM_OXIDE.asStack(4))
                .setFluidInput(Tags.Fluids.WATER, 200)
                .setChemicalInput(MekanismChemicals.REDSTONE.asStack(1280))
                .build(output, MekInConstants.rl("control_matrix/basic"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInBlocks.ADVANCED_CONTROL_MATRIX.asItem(), 1))
                .addItemInput(MekanismItems.ADVANCED_CONTROL_CIRCUIT.asStack(4))
                .addItemInput(MekInBlocks.BASIC_CONTROL_MATRIX, 4)
                .addItemInput(MekanismItems.HDPE_SHEET, 16)
                .setFluidInput(Tags.Fluids.WATER, 200)
                .setChemicalInput(MekanismChemicals.GOLD.asStack(1280))
                .build(output, MekInConstants.rl("control_matrix/advanced"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInBlocks.ELITE_CONTROL_MATRIX.asItem(), 1))
                .addItemInput(MekanismItems.ELITE_CONTROL_CIRCUIT.asStack(4))
                .addItemInput(MekInBlocks.ADVANCED_CONTROL_MATRIX, 4)
                .addItemInput(MSItems.NEUTRON_SOURCE_PELLET, 16)
                .setFluidInput(MekanismFluids.HEAVY_WATER.asStack(400))
                .setChemicalInput(MekanismChemicals.OSMIUM.asStack(1280))
                .build(output, MekInConstants.rl("control_matrix/elite"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInBlocks.ULTIMATE_CONTROL_MATRIX.asItem(), 1))
                .addItemInput(MekanismItems.ULTIMATE_CONTROL_CIRCUIT.asStack(4))
                .addItemInput(MekInBlocks.ELITE_CONTROL_MATRIX, 4)
                .addItemInput(MekUtItems.IRIDIUM_DUST, 4)
                .setFluidInput(MekanismFluids.HEAVY_WATER.asStack(1600))
                .setChemicalInput(MekanismChemicals.ANTIMATTER.asStack(10))
                .build(output, MekInConstants.rl("control_matrix/ultimate"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInBlocks.DIGITAL_CONTROL_MATRIX.asItem(), 1))
                .addItemInput(MekUtItems.DIGITAL_CONTROL_CIRCUIT.asStack(4))
                .addItemInput(MekInBlocks.BASIC_CONTROL_MATRIX, 4)
                .addItemInput(MekUtItems.AMETHYST_DUST, 16)
                .setFluidInput(Tags.Fluids.WATER, 200)
                .setChemicalInput(MekanismChemicals.TIN.asStack(1280))
                .build(output, MekInConstants.rl("control_matrix/digital"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInBlocks.STANDARD_CONTROL_MATRIX.asItem(), 1))
                .addItemInput(MekUtItems.STANDARD_CONTROL_CIRCUIT.asStack(4))
                .addItemInput(MekInBlocks.DIGITAL_CONTROL_MATRIX, 4)
                .addItemInput(MekanismItems.PLUTONIUM_PELLET, 16)
                .setFluidInput(MekanismFluids.HEAVY_WATER.asStack(400))
                .setChemicalInput(MekanismChemicals.DIAMOND.asStack(2560))
                .build(output, MekInConstants.rl("control_matrix/standard"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInBlocks.AUGMENT_CONTROL_MATRIX.asItem(), 1))
                .addItemInput(MekUtItems.AUGMENT_CONTROL_CIRCUIT.asStack(4))
                .addItemInput(MekInBlocks.STANDARD_CONTROL_MATRIX, 4)
                .addItemInput(MekanismItems.POLONIUM_PELLET, 4)
                .setFluidInput(MekanismFluids.HEAVY_WATER.asStack(1600))
                .setChemicalInput(MSGases.HYDROGEN_CYANIDE.asStack(2000))
                .build(output, MekInConstants.rl("control_matrix/augment"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInBlocks.ENHANCED_CONTROL_MATRIX.asItem(), 1))
                .addItemInput(MekInItems.ENHANCED_CONTROL_CIRCUIT, 4)
                .addItemInput(MekInBlocks.ULTIMATE_CONTROL_MATRIX, 2)
                .addItemInput(MekInBlocks.AUGMENT_CONTROL_MATRIX, 2)
                .setFluidInput(MekanismFluids.LITHIUM.asStack(1000))
                .setChemicalInput(GeneratorsChemicals.FUSION_FUEL.asStack(4000))
                .build(output, MekInConstants.rl("control_matrix/enhanced"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInBlocks.POTENT_CONTROL_MATRIX.asItem(), 1))
                .addItemInput(MekInItems.POTENT_CONTROL_CIRCUIT, 4)
                .addItemInput(MekInBlocks.ENHANCED_CONTROL_MATRIX, 4)
                .setFluidInput(MekanismFluids.LITHIUM.asStack(1000))
                .setChemicalInput(GeneratorsChemicals.FUSION_FUEL.asStack(4000))
                .build(output, MekInConstants.rl("control_matrix/potent"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInBlocks.PRIME_CONTROL_MATRIX.asItem(), 1))
                .addItemInput(MekInItems.PRIME_CONTROL_CIRCUIT, 4)
                .addItemInput(MekInBlocks.POTENT_CONTROL_MATRIX, 4)
                .setFluidInput(MekanismFluids.LITHIUM.asStack(1000))
                .setChemicalInput(GeneratorsChemicals.FUSION_FUEL.asStack(4000))
                .build(output, MekInConstants.rl("control_matrix/prime"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInBlocks.APEX_CONTROL_MATRIX.asItem(), 1))
                .addItemInput(MekInItems.APEX_CONTROL_CIRCUIT, 4)
                .addItemInput(MekInBlocks.PRIME_CONTROL_MATRIX, 4)
                .setFluidInput(MekanismFluids.LITHIUM.asStack(1000))
                .setChemicalInput(GeneratorsChemicals.FUSION_FUEL.asStack(4000))
                .build(output, MekInConstants.rl("control_matrix/apex"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInBlocks.COMET_CONTROL_MATRIX.asItem(), 1))
                .addItemInput(MekUtItems.COMET_CONTROL_CIRCUIT, 64)
                .addItemInput(MekInBlocks.ULTIMATE_CONTROL_MATRIX, 16)
                .addItemInput(MekInBlocks.AUGMENT_CONTROL_MATRIX, 16)
                .addItemInput(MekUtItems.ARTIFICIAL_STAR, 64)
                .setFluidInput(Tags.Fluids.LAVA, 50000)
                .setChemicalInput(MekUtChemicals.ASTRAL_ETHER.asStack(80000L))
                .build(output, MekInConstants.rl("control_matrix/comet"));
    }
}
