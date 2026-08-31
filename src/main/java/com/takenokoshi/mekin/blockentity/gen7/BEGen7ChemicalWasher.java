package com.takenokoshi.mekin.blockentity.gen7;

import com.takenokoshi.mekin.blockentity.abs.BEMekInChemicalWasher;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class BEGen7ChemicalWasher extends BEMekInChemicalWasher {

    public BEGen7ChemicalWasher(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state, 0x7fffffff);
    }

    @Override
    protected long initChemicalTankCapacity() {
        return Long.MAX_VALUE;
    }

    @Override
    protected int initFluidTankCapacity() {
        return 0x7fffffff;
    }

}
