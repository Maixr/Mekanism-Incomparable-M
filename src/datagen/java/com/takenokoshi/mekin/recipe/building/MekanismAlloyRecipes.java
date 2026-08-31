package com.takenokoshi.mekin.recipe.building;

import com.takenokoshi.mekin.core.MekInConstants;
import com.takenokoshi.mekin.registries.MekInChemicals;
import com.takenokoshi.mekin.registries.MekInItems;
import com.takenokoshi.mekut.recipe.builder.ItemStackListFluidChemicalToItemFluidChemicalRecipeBuilder;
import com.takenokoshi.mekut.registries.MekUtChemicals;
import com.takenokoshi.mekut.registries.MekUtItems;

import fixdol.mekanismelements.common.registries.MSGases;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.datagen.recipe.builder.ItemStackChemicalToItemStackRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.registries.MekanismItems;
import mekanism.common.resource.PrimaryResource;
import mekanism.common.resource.ResourceType;
import mekanism.common.tags.MekanismTags;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.fluids.FluidStack;

public class MekanismAlloyRecipes {
    public static void buildRecipes(RecipeOutput output) {
        // mekanism alloy
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(Tags.Items.INGOTS_COPPER, 8),
                        IngredientCreatorAccess.chemicalStack().from(MekanismChemicals.REDSTONE.asStack(80)),
                        MekanismItems.INFUSED_ALLOY.asStack(1),
                        false)
                .build(output, MekInConstants.rl("alloy/infused"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(
                                MekanismItems.PROCESSED_RESOURCES.get(ResourceType.CRYSTAL, PrimaryResource.COPPER), 1),
                        IngredientCreatorAccess.chemicalStack().from(MekanismChemicals.REDSTONE.asStack(160)),
                        MekanismItems.INFUSED_ALLOY.asStack(32),
                        false)
                .build(output, MekInConstants.rl("alloy/infused_easy"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(MekanismItems.INFUSED_ALLOY.asStack(8)),
                        IngredientCreatorAccess.chemicalStack().from(MekanismChemicals.DIAMOND.asStack(160)),
                        MekanismItems.REINFORCED_ALLOY.asStack(1),
                        false)
                .build(output, MekInConstants.rl("alloy/reinforced"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(
                                MekanismItems.PROCESSED_RESOURCES.get(ResourceType.CRYSTAL, PrimaryResource.GOLD), 4),
                        IngredientCreatorAccess.chemicalStack().from(MekanismChemicals.DIAMOND.asStack(320)),
                        MekanismItems.REINFORCED_ALLOY.asStack(16),
                        false)
                .build(output, MekInConstants.rl("alloy/reinforced_easy"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(MekanismItems.REINFORCED_ALLOY.asStack(8)),
                        IngredientCreatorAccess.chemicalStack().from(MekanismChemicals.REFINED_OBSIDIAN.asStack(320)),
                        MekanismItems.ATOMIC_ALLOY.asStack(1),
                        false)
                .build(output, MekInConstants.rl("alloy/atomic"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(
                                MekanismItems.PROCESSED_RESOURCES.get(ResourceType.CRYSTAL, PrimaryResource.OSMIUM),
                                16),
                        IngredientCreatorAccess.chemicalStack().from(MekanismChemicals.REFINED_OBSIDIAN.asStack(640)),
                        MekanismItems.ATOMIC_ALLOY.asStack(8),
                        false)
                .build(output, MekInConstants.rl("alloy/atomic_easy"));
        // mekut alloy
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item()
                                .from(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "ingots/tin")), 8),
                        IngredientCreatorAccess.chemicalStack().from(MekUtChemicals.AMETHYST.asStack(80)),
                        MekUtItems.ELASTIC_ALLOY.asStack(1),
                        false)
                .build(output, MekInConstants.rl("alloy/elastic"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(
                                MekanismItems.PROCESSED_RESOURCES.get(ResourceType.CRYSTAL, PrimaryResource.TIN), 1),
                        IngredientCreatorAccess.chemicalStack().from(MekUtChemicals.AMETHYST.asStack(160)),
                        MekUtItems.ELASTIC_ALLOY.asStack(32),
                        false)
                .build(output, MekInConstants.rl("alloy/elastic_easy"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(MekUtItems.ELASTIC_ALLOY.asStack(8)),
                        IngredientCreatorAccess.chemicalStack().from(MekUtChemicals.REFINED_LAPIS_LAZULI.asStack(160)),
                        MekUtItems.CONVERGENT_ALLOY.asStack(1),
                        false)
                .build(output, MekInConstants.rl("alloy/convergent"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(MekUtItems.CONVERGENT_ALLOY.asStack(8)),
                        IngredientCreatorAccess.chemicalStack().from(MekUtChemicals.ENRICHED_XP.asStack(800)),
                        MekUtItems.COMPISITE_ALLOY.asStack(1),
                        false)
                .build(output, MekInConstants.rl("alloy/composite"));
        // mekin
        ItemStackListFluidChemicalToItemFluidChemicalRecipeBuilder
                .smallDigitalReactionChamber(MekInItems.PLUTONIUM_ALLOY.asStack(1),
                        FluidStack.EMPTY, ChemicalStack.EMPTY)
                .addItemInput(MekUtItems.COMPISITE_ALLOY, 4)
                .addItemInput(MekanismItems.ATOMIC_ALLOY, 4)
                .addItemInput(MekUtItems.IRIDIUM_INGOT, 1)
                .setFluidInput(Tags.Fluids.LAVA, 200)
                .setChemicalInput(MekanismChemicals.PLUTONIUM.asStack(1000L))
                .build(output, MekInConstants.rl("alloy/plutonium"));
        ItemStackListFluidChemicalToItemFluidChemicalRecipeBuilder
                .smallDigitalReactionChamber(MekInItems.POLONIUM_ALLOY.asStack(1), FluidStack.EMPTY,
                        ChemicalStack.EMPTY)
                .addItemInput(MekInItems.PLUTONIUM_ALLOY, 4)
                .addItemInput(MekanismTags.Items.PROCESSED_RESOURCES.get(ResourceType.INGOT, PrimaryResource.LEAD), 4)
                .setFluidInput(Tags.Fluids.LAVA, 1000)
                .setChemicalInput(MekanismChemicals.POLONIUM.asStack(4000L))
                .build(output, MekInConstants.rl("alloy/polonium"));
        ItemStackListFluidChemicalToItemFluidChemicalRecipeBuilder
                .smallDigitalReactionChamber(MekInItems.NEUTRON_ALLOY.asStack(1), FluidStack.EMPTY,
                        ChemicalStack.EMPTY)
                .addItemInput(MekInItems.POLONIUM_ALLOY, 4)
                .addItemInput(MekInItems.NEUTROLIGHT_PELLET, 4)
                .setFluidInput(Tags.Fluids.LAVA, 5000)
                .setChemicalInput(MekUtChemicals.NETHERITE.asStack(16000L))
                .build(output, MekInConstants.rl("alloy/neutron"));
        ItemStackListFluidChemicalToItemFluidChemicalRecipeBuilder
                .smallDigitalReactionChamber(MekInItems.PHOTONIC_ALLOY.asStack(1), FluidStack.EMPTY,
                        ChemicalStack.EMPTY)
                .addItemInput(MekInItems.NEUTRON_ALLOY, 4)
                .addItemInput(MekanismItems.ANTIMATTER_PELLET, 4)
                .setFluidInput(Tags.Fluids.LAVA, 20000)
                .setChemicalInput(MekInChemicals.SILVER.asStack(64000L))
                .build(output, MekInConstants.rl("alloy/photonic"));

        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(MekUtItems.STARDUST_ALLOY, 16),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.GLOWSTONE, 40_000L),
                        MekInItems.LUMINOUS_ALLOY.asStack(1),
                        false)
                .build(output, MekInConstants.rl("alloy/luminous"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(MekInItems.LUMINOUS_ALLOY, 16),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.HYDROGEN, 800_000_000L),
                        MekInItems.STELLER_ALLOY.asStack(1),
                        false)
                .build(output, MekInConstants.rl("alloy/steller"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(MekInItems.STELLER_ALLOY, 16),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MSGases.HELIUM, 800_000_000L),
                        MekInItems.COSMIC_ALLOY.asStack(1),
                        false)
                .build(output, MekInConstants.rl("alloy/cosmic"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(MekInItems.COSMIC_ALLOY, 16),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.ANTIMATTER, 100_000_000L),
                        MekInItems.ASTRAL_ALLOY.asStack(1),
                        false)
                .build(output, MekInConstants.rl("alloy/astral"));
    }
}
