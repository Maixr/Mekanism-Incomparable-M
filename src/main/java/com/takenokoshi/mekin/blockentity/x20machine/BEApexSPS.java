package com.takenokoshi.mekin.blockentity.x20machine;

import com.takenokoshi.mekut.blockentity.abs.BEAbstractCompactSPS;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class BEApexSPS extends BEAbstractCompactSPS {

    public BEApexSPS(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state, 40, 1.0d);
    }

    @Override
    protected long initTankCapacity() {
        return 800_000;
    }

}
