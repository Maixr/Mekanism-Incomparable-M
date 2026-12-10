package com.takenokoshi.mekin.recipe.building;

import java.util.function.Function;

import com.takenokoshi.mekin.core.MekInConstants;
import com.takenokoshi.mekin.registries.MekInItems;

import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

/**
 * 2026-12-10 新增物品的配方（第一批：只写能机械推导的、与仓库既有写法完全同构的部分）。
 *
 * 已写：
 *   - 锭/粉互转：electrine_dust → electrine_ingot、scarlet_silver_dust → scarlet_silver_ingot
 *     （熔炉 + 高炉双配方，与 Mekanism 本体对粉/锭的处理一致）
 *   - 3 种星光：沿用 StarlightRecipes 的「由既有星光合成」写法
 *
 * 尚未写（需要作者给出产线意图，避免瞎编数值）：
 *   5 个处理器 + 5 个印刷处理器、dimensional_processor/印刷版、
 *   semiconductive_alloy_ingot、metastable_alloy_ingot、enriched_scarlet_silver、enriched_electrine、
 *   semiconductive_alloy_circuit_board、neutron_star_fragment、nexus_storage_component
 */
public class AddedItemRecipes {

    public static void buildRecipes(RecipeOutput output,
            Function<ItemLike, Criterion<InventoryChangeTrigger.TriggerInstance>> has) {
        // ---- 粉 → 锭 ----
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

        // ---- 3 种星光（沿用现有 17 种星光的合成思路：全部由已有星光拼出）----
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MekInItems.CERTUS_QUARTZ_STARLIGHT)
                .define('a', MekInItems.QUARTZ_STARLIGHT)
                .define('b', MekInItems.SILICON_STARLIGHT)
                .define('c', MekInItems.AMETHYST_STARLIGHT)
                .pattern("aba")
                .pattern("bcb")
                .pattern("aba")
                .unlockedBy("unlock", has.apply(MekInItems.QUARTZ_STARLIGHT))
                .save(output, MekInConstants.rl("starlight/certus_quartz"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MekInItems.ENTRO_STARLIGHT)
                .define('a', MekInItems.QUARTZ_STARLIGHT)
                .define('b', MekInItems.NETHERITE_STARLIGHT)
                .define('c', MekInItems.FLUORITE_STARLIGHT)
                .pattern("aba")
                .pattern("bcb")
                .pattern("aba")
                .unlockedBy("unlock", has.apply(MekInItems.QUARTZ_STARLIGHT))
                .save(output, MekInConstants.rl("starlight/entro"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MekInItems.OVERLOAD_STARLIGHT)
                .define('a', MekInItems.URANIUM_STARLIGHT)
                .define('b', MekInItems.NETHERITE_STARLIGHT)
                .define('c', MekInItems.IRIDIUM_STARLIGHT)
                .pattern("aba")
                .pattern("bcb")
                .pattern("aba")
                .unlockedBy("unlock", has.apply(MekInItems.URANIUM_STARLIGHT))
                .save(output, MekInConstants.rl("starlight/overload"));
    }
}
