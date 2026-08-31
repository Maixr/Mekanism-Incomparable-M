package com.takenokoshi.mekin.blockentity.gen7;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import com.takenokoshi.mekaddonlib.blockentity.base.BlockEntityMekALRecipeMachine;
import com.takenokoshi.mekaddonlib.recipe.cached.ICachedRecipe;
import com.takenokoshi.mekaddonlib.recipe.lookup.IMekALRecipeTypedLookupHandler;
import com.takenokoshi.mekaddonlib.recipe.type.IMekALRecipeTypeProvider;
import com.takenokoshi.mekut.blockentity.abs.BEAbstractCompactSPS;
import com.takenokoshi.mekut.blockentity.interfaces.machine.IMekUtChemicalToChemicalMachine;
import com.takenokoshi.mekut.inventory.slot.ChemicalFillConvertOrSupplyingSlot;
import com.takenokoshi.mekut.recipe.input.AdvancedChemicalInputHandler;
import com.takenokoshi.mekut.recipe.inputcache.MUSingleInputRecipeCache;
import com.takenokoshi.mekut.recipe_viewer.type.MekUtRecipeViewerRecipeType;
import com.takenokoshi.mekut.registries.MekUtRecipeTypes;

import mekanism.api.AutomationType;
import mekanism.api.IContentsListener;
import mekanism.api.RelativeSide;
import mekanism.api.chemical.BasicChemicalTank;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.IChemicalTank;
import mekanism.api.chemical.attribute.ChemicalAttributeValidator;
import mekanism.api.math.MathUtils;
import mekanism.api.recipes.ChemicalToChemicalRecipe;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.api.recipes.cache.OneInputCachedRecipe;
import mekanism.api.recipes.outputs.IOutputHandler;
import mekanism.api.recipes.outputs.OutputHelper;
import mekanism.api.recipes.vanilla_input.SingleChemicalRecipeInput;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.capabilities.energy.FixedUsageEnergyContainer;
import mekanism.common.capabilities.energy.MachineEnergyContainer;
import mekanism.common.capabilities.holder.chemical.ChemicalTankHelper;
import mekanism.common.capabilities.holder.chemical.IChemicalTankHolder;
import mekanism.common.capabilities.holder.energy.EnergyContainerHelper;
import mekanism.common.capabilities.holder.energy.IEnergyContainerHolder;
import mekanism.common.capabilities.holder.slot.IInventorySlotHolder;
import mekanism.common.capabilities.holder.slot.InventorySlotHelper;
import mekanism.common.config.MekanismConfig;
import mekanism.common.inventory.container.slot.SlotOverlay;
import mekanism.common.inventory.slot.EnergyInventorySlot;
import mekanism.common.inventory.slot.chemical.ChemicalInventorySlot;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.tile.component.TileComponentEjector;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class BEGen7SPS extends BlockEntityMekALRecipeMachine<ChemicalToChemicalRecipe> implements IMekALRecipeTypedLookupHandler<ChemicalToChemicalRecipe, MUSingleInputRecipeCache.MUSingleChemical<ChemicalToChemicalRecipe>>,IMekUtChemicalToChemicalMachine {


    protected FixedUsageEnergyContainer<BEGen7SPS> energyContainer;
    protected IChemicalTank inputTank;
    protected IChemicalTank outputTank;

    protected ChemicalFillConvertOrSupplyingSlot inputSlot;
    protected ChemicalInventorySlot outputSlot;
    protected EnergyInventorySlot energySlot;

    protected final AdvancedChemicalInputHandler inputHandler;
    protected final IOutputHandler<ChemicalStack> outputHandler;

    protected long inputUsagePerProcess;

    public BEGen7SPS(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state, BEAbstractCompactSPS.TRACKED_ERROR_TYPES, 0x7fffffff);
        configComponent.setupItemIOConfig(inputSlot, outputSlot, energySlot);
        configComponent.setupIOConfig(TransmissionType.CHEMICAL, inputTank, outputTank, RelativeSide.RIGHT, false);
        configComponent.setupInputConfig(TransmissionType.ENERGY, energyContainer);
        ejectorComponent = new TileComponentEjector(this).setOutputData(configComponent, TransmissionType.CHEMICAL);
        this.inputHandler = AdvancedChemicalInputHandler.create(inputTank, RecipeError.NOT_ENOUGH_INPUT);
        this.outputHandler = OutputHelper.getOutputHandler(outputTank, RecipeError.NOT_ENOUGH_OUTPUT_SPACE);
        inputSlot.setSupplyingStackSetter(inputHandler::setSuppliedStack);
    }

    @NotNull
    @Override
    protected IEnergyContainerHolder getInitialEnergyContainers(IContentsListener listener,
            IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        EnergyContainerHelper builder = EnergyContainerHelper.forSideWithConfig(this);
        builder.addContainer(energyContainer = FixedUsageEnergyContainer.input(this, this::calculateEnergyUsase,
                recipeCacheUnpauseListener));
        return builder.build();
    }

    protected long calculateEnergyUsase(long def, BEGen7SPS tile) {
        return MathUtils.clampToLong(1.0d * inputUsagePerProcess * MekanismConfig.general.spsEnergyPerInput.get());
    }

    @NotNull
    @Override
    public IChemicalTankHolder getInitialChemicalTanks(IContentsListener listener,
            IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        ChemicalTankHelper builder = ChemicalTankHelper.forSideWithConfig(this);
        builder.addTank(inputTank = BasicChemicalTank.createModern(Long.MAX_VALUE,
                (stack, type) -> type == AutomationType.MANUAL,
                (stack, type) -> containsRecipe(stack),
                this::containsRecipe,
                ChemicalAttributeValidator.ALWAYS_ALLOW, recipeCacheListener));
        builder.addTank(outputTank = BasicChemicalTank.createModern(Long.MAX_VALUE,
                (stack, type) -> true,
                (stack, type) -> type == AutomationType.INTERNAL,
                (stack) -> true,
                ChemicalAttributeValidator.ALWAYS_ALLOW,
                recipeCacheUnpauseListener));
        return builder.build();
    }

    @Override
    protected @Nullable IInventorySlotHolder getInitialInventory(IContentsListener listener,
            IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        InventorySlotHelper builder = InventorySlotHelper.forSideWithConfig(this);
        builder.addSlot(inputSlot = ChemicalFillConvertOrSupplyingSlot
                .create(inputTank, this::getLevel, recipeCacheListener, 5, 56))
                .setSlotOverlay(SlotOverlay.MINUS);
        builder.addSlot(outputSlot = ChemicalInventorySlot
                .drain(inputTank, listener, 155, 56))
                .setSlotOverlay(SlotOverlay.PLUS);
        builder.addSlot(energySlot = EnergyInventorySlot
                .fillOrConvert(energyContainer, this::getLevel, listener, 155, 14));
        return builder.build();
    }

    protected boolean containsRecipe(ChemicalStack input) {
        return getRecipeType().getInputCache().containsInput(getLevel(), input);
    }

    protected @Nullable ChemicalToChemicalRecipe findfirstRecipe(ChemicalStack input) {
        return getRecipeType().getInputCache().findFirstRecipe(getLevel(), input);
    }

    @Override
    public @Nullable ChemicalToChemicalRecipe getRecipe(int cacheIndex) {
        return findfirstRecipe(inputHandler.getInput());
    }

    @Override
    public @NotNull ICachedRecipe<ChemicalToChemicalRecipe> createNewCachedRecipe(
            @NotNull ChemicalToChemicalRecipe recipe, int cacheIndex) {
        return ICachedRecipe.fromMekanism(
                OneInputCachedRecipe.chemicalToChemical(recipe, recheckAllRecipeErrors, inputHandler, outputHandler)
                        .setErrorsChanged(this::onErrorsChanged)
                        .setCanHolderFunction(this::canFunction)
                        .setActive(this::setActive)
                        .setEnergyRequirements(energyContainer::getEnergyPerTick, energyContainer)
                        .setOnFinish(this::markForSave)
                        .setBaselineMaxOperations(this::getOperationsPerTick));
    }

    @Override
    public void onCachedRecipeChanged(@Nullable ICachedRecipe<ChemicalToChemicalRecipe> cachedRecipe, int cacheIndex) {
        super.onCachedRecipeChanged(cachedRecipe, cacheIndex);
        if (cachedRecipe!=null) {
            inputUsagePerProcess = cachedRecipe.getRecipe().getInput().amount();
        }
    }

    @Override
    public @NotNull IMekALRecipeTypeProvider<SingleChemicalRecipeInput, ChemicalToChemicalRecipe, MUSingleInputRecipeCache.MUSingleChemical<ChemicalToChemicalRecipe>> getRecipeType() {
        return MekUtRecipeTypes.SPS;
    }

    protected boolean onUpdateServer() {
        boolean v = super.onUpdateServer();
        energySlot.fillContainerOrConvert();
        inputSlot.fillTankOrConvert();
        outputSlot.drainTank();
        clientEnergyUsed = recipeCacheLookupMonitor.updateAndProcess(energyContainer);
        return v;
    }

    @Override
    public MachineEnergyContainer<?> getEnergyContainer() {
        return energyContainer;
    }

    public IChemicalTank getInputTank() {
        return inputTank;
    }

    public IChemicalTank getOutputTank() {
        return outputTank;
    }

    @Override
    public @Nullable IRecipeViewerRecipeType<ChemicalToChemicalRecipe> recipeViewerType() {
        return MekUtRecipeViewerRecipeType.SPS;
    }

    
}
