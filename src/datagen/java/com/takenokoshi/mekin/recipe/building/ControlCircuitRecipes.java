package com.takenokoshi.mekin.recipe.building;

import java.util.function.Function;

import com.takenokoshi.mekin.core.MekInConstants;
import com.takenokoshi.mekin.registries.MekInBlocks;
import com.takenokoshi.mekin.registries.MekInItems;
import com.takenokoshi.mekut.recipe.builder.ItemStackListFluidChemicalToItemRecipeBuilder;
import com.takenokoshi.mekut.registries.MekUtItems;

import mekanism.common.registries.MekanismChemicals;
import mekanism.common.registries.MekanismFluids;
import mekanism.common.registries.MekanismItems;
import mekanism.common.resource.PrimaryResource;
import mekanism.common.resource.ResourceType;
import mekanism.common.tags.MekanismTags;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;

public class ControlCircuitRecipes {
    public static void buildRecipes(RecipeOutput output,
            Function<ItemLike, Criterion<InventoryChangeTrigger.TriggerInstance>> has) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, MekInItems.CONTROL_CIRCUIT_COMPONENT)
                .requires(MekanismTags.Items.PROCESSED_RESOURCES.get(ResourceType.INGOT, PrimaryResource.OSMIUM))
                .requires(Tags.Items.DUSTS_REDSTONE)
                .requires(MekanismTags.Items.PROCESSED_RESOURCES.get(ResourceType.INGOT, PrimaryResource.TIN))
                .unlockedBy("unlock", has.apply(Items.REDSTONE))
                .save(output, MekInConstants.rl("control_circuit/component"));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, MekInItems.CONTROL_CIRCUIT_CORE)
                .define('c', MekInItems.CONTROL_CIRCUIT_COMPONENT)
                .define('p', Tags.Items.INGOTS_COPPER)
                .define('r', Tags.Items.DUSTS_REDSTONE)
                .pattern("rcr")
                .pattern("cpc")
                .pattern("rcr")
                .unlockedBy("unlock", has.apply(MekInItems.CONTROL_CIRCUIT_COMPONENT))
                .save(output, MekInConstants.rl("control_circuit/core"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(MekInItems.CONTROL_CIRCUIT_CORE.asStack(4))
                .addItemInput(MekInItems.CONTROL_CIRCUIT_COMPONENT, 16)
                .addItemInput(Tags.Items.INGOTS_COPPER, 4)
                .setFluidInput(Tags.Fluids.WATER, 100)
                .setChemicalInput(MekanismChemicals.REDSTONE.asStack(160))
                .build(output, MekInConstants.rl("control_circuit/core_assembler"));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, MekanismItems.BASIC_CONTROL_CIRCUIT)
                .define('c', MekInItems.CONTROL_CIRCUIT_COMPONENT)
                .define('b', MekInItems.CONTROL_CIRCUIT_CORE)
                .define('a', Tags.Items.INGOTS_IRON)
                .pattern("aca")
                .pattern("cbc")
                .pattern("aca")
                .unlockedBy("unlock", has.apply(MekInItems.CONTROL_CIRCUIT_CORE))
                .save(output, MekInConstants.rl("control_circuit/basic"));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, MekanismItems.ADVANCED_CONTROL_CIRCUIT)
                .define('c', MekInItems.CONTROL_CIRCUIT_COMPONENT)
                .define('b', MekanismItems.BASIC_CONTROL_CIRCUIT)
                .define('a', MekanismItems.INFUSED_ALLOY)
                .pattern("aca")
                .pattern("cbc")
                .pattern("aca")
                .unlockedBy("unlock", has.apply(MekanismItems.BASIC_CONTROL_CIRCUIT))
                .save(output, MekInConstants.rl("control_circuit/advanced"));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, MekanismItems.ELITE_CONTROL_CIRCUIT)
                .define('c', MekInItems.CONTROL_CIRCUIT_COMPONENT)
                .define('b', MekanismItems.ADVANCED_CONTROL_CIRCUIT)
                .define('a', MekanismItems.REINFORCED_ALLOY)
                .pattern("aca")
                .pattern("cbc")
                .pattern("aca")
                .unlockedBy("unlock", has.apply(MekanismItems.ADVANCED_CONTROL_CIRCUIT))
                .save(output, MekInConstants.rl("control_circuit/elite"));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, MekanismItems.ULTIMATE_CONTROL_CIRCUIT)
                .define('c', MekInItems.CONTROL_CIRCUIT_COMPONENT)
                .define('b', MekanismItems.ELITE_CONTROL_CIRCUIT)
                .define('a', MekanismItems.ATOMIC_ALLOY)
                .pattern("aca")
                .pattern("cbc")
                .pattern("aca")
                .unlockedBy("unlock", has.apply(MekanismItems.ELITE_CONTROL_CIRCUIT))
                .save(output, MekInConstants.rl("control_circuit/ultimate"));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, MekUtItems.DIGITAL_CONTROL_CIRCUIT)
                .define('c', MekInItems.CONTROL_CIRCUIT_COMPONENT)
                .define('b', MekanismItems.BASIC_CONTROL_CIRCUIT)
                .define('a', MekUtItems.ELASTIC_ALLOY)
                .pattern("aca")
                .pattern("cbc")
                .pattern("aca")
                .unlockedBy("unlock", has.apply(MekanismItems.BASIC_CONTROL_CIRCUIT))
                .save(output, MekInConstants.rl("control_circuit/digital"));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, MekUtItems.STANDARD_CONTROL_CIRCUIT)
                .define('c', MekInItems.CONTROL_CIRCUIT_COMPONENT)
                .define('b', MekUtItems.DIGITAL_CONTROL_CIRCUIT)
                .define('a', MekUtItems.CONVERGENT_ALLOY)
                .pattern("aca")
                .pattern("cbc")
                .pattern("aca")
                .unlockedBy("unlock", has.apply(MekUtItems.DIGITAL_CONTROL_CIRCUIT))
                .save(output, MekInConstants.rl("control_circuit/standard"));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, MekUtItems.AUGMENT_CONTROL_CIRCUIT)
                .define('c', MekInItems.CONTROL_CIRCUIT_COMPONENT)
                .define('b', MekUtItems.STANDARD_CONTROL_CIRCUIT)
                .define('a', MekUtItems.COMPISITE_ALLOY)
                .pattern("aca")
                .pattern("cbc")
                .pattern("aca")
                .unlockedBy("unlock", has.apply(MekUtItems.STANDARD_CONTROL_CIRCUIT))
                .save(output, MekInConstants.rl("control_circuit/augment"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(MekInItems.ENHANCED_CONTROL_CIRCUIT.asStack(1))
                .addItemInput(MekUtItems.AUGMENT_CONTROL_CIRCUIT, 1)
                .addItemInput(MekanismItems.ULTIMATE_CONTROL_CIRCUIT, 1)
                .addItemInput(MekInBlocks.BASIC_CONTROL_MATRIX, 4)
                .addItemInput(MekInItems.PLUTONIUM_ALLOY, 4)
                .setFluidInput(MekanismFluids.HEAVY_WATER.asStack(1000))
                .setChemicalInput(MekanismChemicals.ETHENE.asStack(1000L))
                .build(output, MekInConstants.rl("control_circuit/enhanced"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(MekInItems.POTENT_CONTROL_CIRCUIT.asStack(1))
                .addItemInput(MekInItems.ENHANCED_CONTROL_CIRCUIT, 1)
                .addItemInput(MekInBlocks.ADVANCED_CONTROL_MATRIX, 2)
                .addItemInput(MekInBlocks.DIGITAL_CONTROL_MATRIX, 2)
                .addItemInput(MekInItems.POLONIUM_ALLOY, 4)
                .setFluidInput(MekanismFluids.HEAVY_WATER.asStack(1000))
                .setChemicalInput(MekanismChemicals.ETHENE.asStack(1000L))
                .build(output, MekInConstants.rl("control_circuit/potent"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(MekInItems.PRIME_CONTROL_CIRCUIT.asStack(1))
                .addItemInput(MekInItems.POTENT_CONTROL_CIRCUIT, 1)
                .addItemInput(MekInBlocks.ELITE_CONTROL_MATRIX, 2)
                .addItemInput(MekInBlocks.STANDARD_CONTROL_MATRIX, 2)
                .addItemInput(MekInItems.NEUTRON_ALLOY, 4)
                .setFluidInput(MekanismFluids.HEAVY_WATER.asStack(1000))
                .setChemicalInput(MekanismChemicals.ETHENE.asStack(1000L))
                .build(output, MekInConstants.rl("control_circuit/prime"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(MekInItems.APEX_CONTROL_CIRCUIT.asStack(1))
                .addItemInput(MekInItems.PRIME_CONTROL_CIRCUIT, 1)
                .addItemInput(MekInBlocks.ULTIMATE_CONTROL_MATRIX, 2)
                .addItemInput(MekInBlocks.AUGMENT_CONTROL_MATRIX, 2)
                .addItemInput(MekInItems.PHOTONIC_ALLOY, 4)
                .setFluidInput(MekanismFluids.HEAVY_WATER.asStack(1000))
                .setChemicalInput(MekanismChemicals.ETHENE.asStack(1000L))
                .build(output, MekInConstants.rl("control_circuit/apex"));
    }
}
