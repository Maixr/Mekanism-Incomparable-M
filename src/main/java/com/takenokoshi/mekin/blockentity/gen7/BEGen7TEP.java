package com.takenokoshi.mekin.blockentity.gen7;

import com.takenokoshi.mekut.blockentity.abs.BEAbstractCompactThermalEvaporationPlant;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class BEGen7TEP extends BEAbstractCompactThermalEvaporationPlant {

    public BEGen7TEP(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state, 10_000_000_000.0d);
    }

    @Override
    protected int initFluidTankCapacity() {
        return 0x7fffffff;
    }
    
}
