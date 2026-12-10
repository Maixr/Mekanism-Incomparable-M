package com.takenokoshi.mekin.recipe.building;

import java.util.function.Function;

import com.takenokoshi.mekin.core.MekInConstants;
import com.takenokoshi.mekin.registries.MekInChemicals;
import com.takenokoshi.mekin.registries.MekInItems;

import com.takenokoshi.mekut.recipe.builder.ItemStackListFluidChemicalToItemRecipeBuilder;

import fixdol.mekanismelements.common.registries.MSItems;
import mekanism.api.datagen.recipe.builder.ItemStackChemicalToItemStackRecipeBuilder;
import mekanism.api.datagen.recipe.builder.ItemStackToItemStackRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.registries.MekanismItems;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;

/**
 * 2026-12-10 起为「新增但作者未给配方」的物品补配方。
 *
 * 已写：
 *   - 锭/粉：electrine_dust → electrine_ingot、scarlet_silver_dust → scarlet_silver_ingot（熔炉 + 高炉）
 *   - 3 种星光：沿用 StarlightRecipes 的「由既有星光合成」
 *   - 2 种合金：冶金灌注机（metallurgicInfusing）
 *   - 2 种富集材料：富集仓（enriching）
 *   - 3 个零件：小数字装配机（smallDigitalAssembler）
 *   - 中子素锭：9 个中子星碎片压实（把碎片链接进产线，若不想要可删）
 *
 * 处理器族（5 + 5 + dimensional 及印刷版）按作者安排：之后由单独的机器产出，此处不写。
 *
 * 所有数值都是**首版草案**，与既有配方风格保持一致，作者可随时调。
 */
public class AddedItemRecipes {

    public static void buildRecipes(RecipeOutput output,
            Function<ItemLike, Criterion<InventoryChangeTrigger.TriggerInstance>> has) {
        // ================= 锭 / 粉 =================
        SimpleCookingRecipeBuilder
                .smelting(Ingredient.of(MekInItems.ELECTRINE_DUST), RecipeCategory.MISC,
                        MekInItems.ELECTRINE_INGOT, 0.1F, 200)
                .unlockedBy("unlock", has.apply(MekInItems.ELECTRINE_DUST))
                .save(output, MekInConstants.rl("processing/electrine/ingot_from_smelting"));
        SimpleCookingRecipeBuilder
                .blasting(Ingredient.of(MekInItems.ELECTRINE_DUST), RecipeCategory.MISC,
                        MekInItems.ELECTRINE_INGOT, 0.1F, 100)
                .unlockedBy("unlock", has.apply(MekInItems.ELECTRINE_DUST))
                .save(output, MekInConstants.rl("processing/electrine/ingot_from_blasting"));
        SimpleCookingRecipeBuilder
                .smelting(Ingredient.of(MekInItems.SCARLET_SILVER_DUST), RecipeCategory.MISC,
                        MekInItems.SCARLET_SILVER_INGOT, 0.1F, 200)
                .unlockedBy("unlock", has.apply(MekInItems.SCARLET_SILVER_DUST))
                .save(output, MekInConstants.rl("processing/scarlet_silver/ingot_from_smelting"));
        SimpleCookingRecipeBuilder
                .blasting(Ingredient.of(MekInItems.SCARLET_SILVER_DUST), RecipeCategory.MISC,
                        MekInItems.SCARLET_SILVER_INGOT, 0.1F, 100)
                .unlockedBy("unlock", has.apply(MekInItems.SCARLET_SILVER_DUST))
                .save(output, MekInConstants.rl("processing/scarlet_silver/ingot_from_blasting"));

        // ================= 3 种星光 =================
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MekInItems.CERTUS_QUARTZ_STARLIGHT)
                .define('a', MekInItems.QUARTZ_STARLIGHT)
                .define('b', MekInItems.SILICON_STARLIGHT)
                .define('c', MekInItems.AMETHYST_STARLIGHT)
                .pattern("aba").pattern("bcb").pattern("aba")
                .unlockedBy("unlock", has.apply(MekInItems.QUARTZ_STARLIGHT))
                .save(output, MekInConstants.rl("starlight/certus_quartz"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MekInItems.ENTRO_STARLIGHT)
                .define('a', MekInItems.QUARTZ_STARLIGHT)
                .define('b', MekInItems.NETHERITE_STARLIGHT)
                .define('c', MekInItems.FLUORITE_STARLIGHT)
                .pattern("aba").pattern("bcb").pattern("aba")
                .unlockedBy("unlock", has.apply(MekInItems.QUARTZ_STARLIGHT))
                .save(output, MekInConstants.rl("starlight/entro"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MekInItems.OVERLOAD_STARLIGHT)
                .define('a', MekInItems.URANIUM_STARLIGHT)
                .define('b', MekInItems.NETHERITE_STARLIGHT)
                .define('c', MekInItems.IRIDIUM_STARLIGHT)
                .pattern("aba").pattern("bcb").pattern("aba")
                .unlockedBy("unlock", has.apply(MekInItems.URANIUM_STARLIGHT))
                .save(output, MekInConstants.rl("starlight/overload"));

        // ================= 2 种合金：冶金灌注机 =================
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(MekInItems.ELECTRINE_INGOT, 2),
                        IngredientCreatorAccess.chemicalStack()
                                .from(MekInChemicals.SILICON_PLASMA.asStack(80)),
                        MekInItems.SEMICONDUCTIVE_ALLOY_INGOT.asStack(1),
                        false)
                .build(output, MekInConstants.rl("alloy/semiconductive"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(MekInItems.SCARLET_SILVER_INGOT, 2),
                        IngredientCreatorAccess.chemicalStack()
                                .from(MekanismChemicals.REFINED_OBSIDIAN.asStack(160)),
                        MekInItems.METASTABLE_ALLOY_INGOT.asStack(1),
                        false)
                .build(output, MekInConstants.rl("alloy/metastable"));

        // ================= 2 种富集材料：富集仓 =================
        ItemStackToItemStackRecipeBuilder
                .enriching(IngredientCreatorAccess.item().from(MekInItems.ELECTRINE_DUST, 1),
                        MekInItems.ENRICHED_ELECTRINE.asStack(1))
                .build(output, MekInConstants.rl("processing/electrine/enriched"));
        ItemStackToItemStackRecipeBuilder
                .enriching(IngredientCreatorAccess.item().from(MekInItems.SCARLET_SILVER_DUST, 1),
                        MekInItems.ENRICHED_SCARLET_SILVER.asStack(1))
                .build(output, MekInConstants.rl("processing/scarlet_silver/enriched"));

        // ================= 3 个零件：小数字装配机 =================
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(MekInItems.SEMICONDUCTIVE_ALLOY_CIRCUIT_BOARD.asStack(1))
                .addItemInput(MekInItems.SEMICONDUCTIVE_ALLOY_INGOT, 1)
                .setFluidInput(Tags.Fluids.WATER, 200)
                .setChemicalInput(MekanismChemicals.REDSTONE.asStack(320))
                .build(output, MekInConstants.rl("component/semiconductive_alloy_circuit_board"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(MekInItems.NEXUS_STORAGE_COMPONENT.asStack(1))
                .addItemInput(MekInItems.SEMICONDUCTIVE_ALLOY_CIRCUIT_BOARD, 1)
                .addItemInput(MekanismItems.ADVANCED_CONTROL_CIRCUIT.asStack(1))
                .setFluidInput(Tags.Fluids.WATER, 200)
                .setChemicalInput(MekanismChemicals.GOLD.asStack(640))
                .build(output, MekInConstants.rl("component/nexus_storage_component"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(MekInItems.NEUTRON_STAR_FRAGMENT.asStack(1))
                .addItemInput(MSItems.NEUTRON_SOURCE_PELLET, 4)
                .setFluidInput(Tags.Fluids.WATER, 100)
                .setChemicalInput(MekInChemicals.SILICON_PLASMA.asStack(160))
                .build(output, MekInConstants.rl("component/neutron_star_fragment"));

        // ================= 中子素锭：碎片压实（把碎片链接进产线；不想要可删这一段） =================
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MekInItems.NEUTRONIUM_INGOT)
                .define('a', MekInItems.NEUTRON_STAR_FRAGMENT)
                .pattern("aaa").pattern("aaa").pattern("aaa")
                .unlockedBy("unlock", has.apply(MekInItems.NEUTRON_STAR_FRAGMENT))
                .save(output, MekInConstants.rl("processing/neutronium/ingot_from_fragments"));
    }
}
