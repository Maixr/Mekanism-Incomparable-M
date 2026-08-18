package com.takenokoshi.mekin.recipe.building;

import com.takenokoshi.mekin.core.MekInConstants;
import com.takenokoshi.mekin.recipe.MekInMaterial;
import com.takenokoshi.mekin.recipe.builder.FluidChemicalToBiChemicalRecipeBuilder;
import com.takenokoshi.mekin.recipe.builder.ItemStackChemicalToChemicalRecipeBuilder;
import com.takenokoshi.mekin.recipe.builder.ItemStackFluidChemicalToItemStackRecipeBuilder;
import com.takenokoshi.mekin.recipe.builder.MekInItemStackChemicalToItemStackRecipeBuilder;
import com.takenokoshi.mekin.registries.MekInChemicals;

import fixdol.mekanismelements.common.registries.MSGases;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.datagen.recipe.builder.ChemicalDissolutionRecipeBuilder;
import mekanism.api.datagen.recipe.builder.FluidChemicalToChemicalRecipeBuilder;
import mekanism.api.datagen.recipe.builder.ItemStackChemicalToItemStackRecipeBuilder;
import mekanism.api.datagen.recipe.builder.ItemStackToItemStackRecipeBuilder;
import mekanism.api.datagen.recipe.builder.NucleosynthesizingRecipeBuilder;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.tags.MekanismTags;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;

public class ProcessingRecipes {
    public static void buildRecipes(RecipeOutput output) {
        MekInMaterial.MATERIALS.forEach(material -> {
            ItemStackIngredient raw = IngredientCreatorAccess.item().from(material.rawTag());
            ItemStackChemicalToChemicalRecipeBuilder rawPlazma = ItemStackChemicalToChemicalRecipeBuilder
                    .aet(
                            raw,
                            IngredientCreatorAccess.chemicalStack().from(MekanismChemicals.ANTIMATTER.asStack(2)),
                            new ChemicalStack(material.plasma(), 600L));
            NucleosynthesizingRecipeBuilder plazmaCharged = NucleosynthesizingRecipeBuilder
                    .nucleosynthesizing(
                            IngredientCreatorAccess.item().from(MekanismTags.Items.DUSTS_OBSIDIAN, 1),
                            IngredientCreatorAccess.chemicalStack().fromHolder(material.plasma(), 100),
                            new ItemStack(material.chargedShard(), 5),
                            1, false);
            ItemStackFluidChemicalToItemStackRecipeBuilder chargedDirty = ItemStackFluidChemicalToItemStackRecipeBuilder
                    .leaching(
                            IngredientCreatorAccess.item().from(material.chargedShard(), 1),
                            IngredientCreatorAccess.fluid().from(Tags.Fluids.LAVA, 100),
                            IngredientCreatorAccess.chemicalStack().fromHolder(MSGases.AQUA_REGIA, 100),
                            new ItemStack(material.dirtyCrystal(), 5));
            ItemStackFluidChemicalToItemStackRecipeBuilder rawDirty = ItemStackFluidChemicalToItemStackRecipeBuilder
                    .leaching(
                            IngredientCreatorAccess.item().from(material.rawTag(), 1),
                            IngredientCreatorAccess.fluid().from(Tags.Fluids.LAVA, 100),
                            IngredientCreatorAccess.chemicalStack().fromHolder(MSGases.AQUA_REGIA, 100),
                            new ItemStack(material.dirtyCrystal(), 15));
            ChemicalDissolutionRecipeBuilder dirtyDissolution = ChemicalDissolutionRecipeBuilder
                    .dissolution(
                            IngredientCreatorAccess.item().from(material.dirtyCrystal()),
                            IngredientCreatorAccess.chemicalStack().from(MekanismChemicals.SULFURIC_ACID.asStack(1)),
                            new ChemicalStack(material.dirtySlurry(), 3840),
                            true);
            ChemicalDissolutionRecipeBuilder rawDissolution = ChemicalDissolutionRecipeBuilder
                    .dissolution(
                            IngredientCreatorAccess.item().from(material.rawTag()),
                            IngredientCreatorAccess.chemicalStack().from(MekanismChemicals.SULFURIC_ACID.asStack(1)),
                            new ChemicalStack(material.dirtySlurry(), 7680),
                            true);
            FluidChemicalToChemicalRecipeBuilder washing = FluidChemicalToChemicalRecipeBuilder
                    .washing(
                            IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1),
                            IngredientCreatorAccess.chemicalStack().fromHolder(material.dirtySlurry(), 1),
                            new ChemicalStack(material.cleanSlurry(), 10));
            FluidChemicalToBiChemicalRecipeBuilder extraction = FluidChemicalToBiChemicalRecipeBuilder
                    .chemicalExtraction(
                            IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1),
                            IngredientCreatorAccess.chemicalStack().fromHolder(material.dirtySlurry(), 2),
                            new ChemicalStack(material.cleanSlurry(), 20),
                            new ChemicalStack(material.secondaryChemical(), 1));
            ItemStackChemicalToItemStackRecipeBuilder rawShard = ItemStackChemicalToItemStackRecipeBuilder
                    .injecting(
                            IngredientCreatorAccess.item().from(material.rawTag(), 1),
                            IngredientCreatorAccess.chemicalStack()
                                    .from(MekanismChemicals.HYDROGEN_CHLORIDE.asStack(1)),
                            new ItemStack(material.shard(), 48),
                            true);
            ItemStackChemicalToItemStackRecipeBuilder shardClump = ItemStackChemicalToItemStackRecipeBuilder
                    .purifying(
                            IngredientCreatorAccess.item().from(material.shardTag(), 1),
                            IngredientCreatorAccess.chemicalStack()
                                    .from(MekanismChemicals.OXYGEN.asStack(1)),
                            new ItemStack(material.clump(), 2),
                            true);
            ItemStackChemicalToItemStackRecipeBuilder rawClump = ItemStackChemicalToItemStackRecipeBuilder
                    .purifying(
                            IngredientCreatorAccess.item().from(material.rawTag(), 1),
                            IngredientCreatorAccess.chemicalStack()
                                    .from(MekanismChemicals.OXYGEN.asStack(1)),
                            new ItemStack(material.clump(), 24),
                            true);
            ItemStackToItemStackRecipeBuilder enrichment = ItemStackToItemStackRecipeBuilder
                    .enriching(raw, new ItemStack(material.enrichment(), 6));
            MekInItemStackChemicalToItemStackRecipeBuilder refining = MekInItemStackChemicalToItemStackRecipeBuilder
                    .refining(
                            IngredientCreatorAccess.item().from(material.crystalTag(), 16),
                            IngredientCreatorAccess.chemicalStack().fromHolder(MekInChemicals.POTASSIUM_CHLORATE, 1),
                            new ItemStack(material.finalItem(), 32), true);
            for (String requiredMod : material.requiredMods()) {
                ICondition condition = new ModLoadedCondition(requiredMod);
                rawPlazma.addCondition(condition);
                plazmaCharged.addCondition(condition);
                chargedDirty.addCondition(condition);
                rawDirty.addCondition(condition);
                dirtyDissolution.addCondition(condition);
                rawDissolution.addCondition(condition);
                washing.addCondition(condition);
                extraction.addCondition(condition);
                rawShard.addCondition(condition);
                shardClump.addCondition(condition);
                rawClump.addCondition(condition);
                enrichment.addCondition(condition);
                refining.addCondition(condition);
            }
            rawPlazma.build(output, MekInConstants.rl("processing/" + material.name() + "/plasma/from_raw"));
            plazmaCharged.build(output,
                    MekInConstants.rl("processing/" + material.name() + "/charged_shard/from_plasma"));
            chargedDirty.build(output,
                    MekInConstants.rl("processing/" + material.name() + "/dirty_crystal/from_charged_shard"));
            rawDirty.build(output, MekInConstants.rl("processing/" + material.name() + "/dirty_crystal/from_raw"));
            dirtyDissolution.build(output,
                    MekInConstants.rl("processing/" + material.name() + "/dirty_slurry/from_dirty_crystal"));
            rawDissolution.build(output,
                    MekInConstants.rl("processing/" + material.name() + "/dirty_slurry/from_raw"));
            washing.build(output, MekInConstants.rl("processing/" + material.name() + "/clean_slurry/washing"));
            extraction.build(output, MekInConstants.rl("processing/" + material.name() + "/clean_slurry/extraction"));
            rawShard.build(output, MekInConstants.rl("processing/" + material.name() + "/shard/from_raw"));
            shardClump.build(output, MekInConstants.rl("processing/" + material.name() + "/clump/from_shard"));
            rawClump.build(output, MekInConstants.rl("processing/" + material.name() + "/clump/from_raw"));
            enrichment.build(output,
                    MekInConstants.rl("processing/" + material.name() + "/" + material.enrichdName() + "/from_raw"));
            refining.build(output,
                    MekInConstants.rl("processing/" + material.name() + "/" + material.finalName() + "/from_crystal"));
        });
    }
}
