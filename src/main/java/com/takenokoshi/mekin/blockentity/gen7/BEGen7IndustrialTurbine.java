package com.takenokoshi.mekin.blockentity.gen7;

import com.takenokoshi.mekut.blockentity.abs.BEAbstractCompactIndustrialTurbine;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class BEGen7IndustrialTurbine extends BEAbstractCompactIndustrialTurbine {

    public BEGen7IndustrialTurbine(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state, Long.MAX_VALUE, Long.MAX_VALUE);
    }

    @Override
    protected long initChemicalTankCapacity() {
        return Long.MAX_VALUE;
    }

    @Override
    protected long initEnergyContainerCapacity() {
        return Long.MAX_VALUE;
    }

    @Override
    protected int initFluidTankCapacity() {
        return 0x7fffffff;
    }

}
