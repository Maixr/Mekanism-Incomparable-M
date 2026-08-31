package com.takenokoshi.mekin.blockentity.gen7;

import com.takenokoshi.mekut.blockentity.abs.BEAbstractCompactFissionReactor;

import mekanism.generators.common.config.MekanismGeneratorsConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class BEGen7FissionReactor extends BEAbstractCompactFissionReactor {

    public BEGen7FissionReactor(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state, 0x7fffffff, 0x1.0p128, 0x1.0p128);
    }

    @Override
    protected long initChemicalCoolantTankCapacity() {
        return 0x7fffffffffffffffL;
    }

    @Override
    protected int initFluidCoolantTankCapacity() {
        return 0x7fffffff;
    }

    @Override
    protected long initFuelTankCapacity() {
        return 0x7fffffff;
    }

    @Override
    protected double initHeatCapacity() {
        return 0x1.0p20 * MekanismGeneratorsConfig.generators.fissionCasingHeatCapacity.getAsDouble();
    }

    @Override
    protected long initHeatedCoolantTankCapacity() {
        return 0x7fffffffffffffffL;
    }

}
