package com.takenokoshi.mekin.blockentity.gen7;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import com.takenokoshi.mekin.blockentity.abs.BEMekInItemStackChemicalToItemStackRecipeMachine;

import mekanism.api.recipes.ItemStackChemicalToItemStackRecipe;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.client.recipe_viewer.type.RecipeViewerRecipeType;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import mekanism.common.recipe.MekanismRecipeType;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.ItemChemical;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class BEGen7PaintingMachine extends BEMekInItemStackChemicalToItemStackRecipeMachine {

    public BEGen7PaintingMachine(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
    }

    @Override
    public @NotNull IMekanismRecipeTypeProvider<?, ItemStackChemicalToItemStackRecipe, ItemChemical<ItemStackChemicalToItemStackRecipe>> getRecipeType() {
        return MekanismRecipeType.PAINTING;
    }

    @Override
    public @Nullable IRecipeViewerRecipeType<ItemStackChemicalToItemStackRecipe> recipeViewerType() {
        return RecipeViewerRecipeType.PAINTING;
    }

    @Override
    protected int initChemicalSlotX() {
        return 6;
    }

    @Override
    protected int initChemicalSlotY() {
        return 56;
    }

    @Override
    protected int initInputSlotX() {
        return 45;
    }

    @Override
    protected int initInputSlotY() {
        return 35;
    }

    @Override
    protected int initOutputSlotX() {
        return 116;
    }

    @Override
    protected int initOutputSlotY() {
        return 35;
    }

    @Override
    protected int initEnergySlotX() {
        return 144;
    }

    @Override
    protected int initEnergySlotY() {
        return 35;
    }
    
}
