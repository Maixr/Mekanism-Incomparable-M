package com.takenokoshi.mekin.blockentity.gen7;

import com.takenokoshi.mekut.blockentity.abs.BEAbstractLazerCompressNucleoSynthesizer;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class BEGen7LCNS extends BEAbstractLazerCompressNucleoSynthesizer {

    public BEGen7LCNS(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state, 0x7fffffff);
    }

    @Override
    protected long initChemicalTankCapacity() {
        return Long.MAX_VALUE;
    }
    
}
