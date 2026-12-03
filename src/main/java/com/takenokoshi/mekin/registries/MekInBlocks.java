package com.takenokoshi.mekin.registries;

import com.takenokoshi.mekin.core.MekInConstants;

import mekanism.common.registration.impl.BlockDeferredRegister;
import mekanism.common.registration.impl.BlockRegistryObject;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class MekInBlocks {
    public static final BlockDeferredRegister BLOCKS = new BlockDeferredRegister(MekInConstants.MODID);

    public static final BlockRegistryObject<Block, BlockItem> BASIC_CONTROL_MATRIX = BLOCKS
            .register("basic_control_matrix", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GREEN));

    public static final BlockRegistryObject<Block, BlockItem> ADVANCED_CONTROL_MATRIX = BLOCKS
            .register("advanced_control_matrix", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED));

    public static final BlockRegistryObject<Block, BlockItem> ELITE_CONTROL_MATRIX = BLOCKS
            .register("elite_control_matrix", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE));

    public static final BlockRegistryObject<Block, BlockItem> ULTIMATE_CONTROL_MATRIX = BLOCKS
            .register("ultimate_control_matrix", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE));

    public static final BlockRegistryObject<Block, BlockItem> DIGITAL_CONTROL_MATRIX = BLOCKS
            .register("digital_control_matrix", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_MAGENTA));

    public static final BlockRegistryObject<Block, BlockItem> STANDARD_CONTROL_MATRIX = BLOCKS
            .register("standard_control_matrix", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLUE));

    public static final BlockRegistryObject<Block, BlockItem> AUGMENT_CONTROL_MATRIX = BLOCKS
            .register("augment_control_matrix", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN));

    public static final BlockRegistryObject<Block, BlockItem> ENHANCED_CONTROL_MATRIX = BLOCKS
            .register("enhanced_control_matrix", BlockBehaviour.Properties.of());

    public static final BlockRegistryObject<Block, BlockItem> POTENT_CONTROL_MATRIX = BLOCKS
            .register("potent_control_matrix", BlockBehaviour.Properties.of());

    public static final BlockRegistryObject<Block, BlockItem> PRIME_CONTROL_MATRIX = BLOCKS
            .register("prime_control_matrix", BlockBehaviour.Properties.of());

    public static final BlockRegistryObject<Block, BlockItem> APEX_CONTROL_MATRIX = BLOCKS
            .register("apex_control_matrix", BlockBehaviour.Properties.of());

    public static final BlockRegistryObject<Block, BlockItem> COMET_CONTROL_MATRIX = BLOCKS
            .register("comet_control_matrix", BlockBehaviour.Properties.of().mapColor(MapColor.SAND));


    // 8 个控制矩阵：ja_jp 里有名字、但方块与贴图都不存在（2026-12-03 恢复注册，
    // 贴图是占位复制自已有控制矩阵，见 textures/block/control_matrix）
    public static final BlockRegistryObject<Block, BlockItem> ABSOLUTE_CONTROL_MATRIX = BLOCKS
            .register("absolute_control_matrix", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE));

    public static final BlockRegistryObject<Block, BlockItem> SUPREME_CONTROL_MATRIX = BLOCKS
            .register("supreme_control_matrix", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW));

    public static final BlockRegistryObject<Block, BlockItem> COSMIC_CONTROL_MATRIX = BLOCKS
            .register("cosmic_control_matrix", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK));

    public static final BlockRegistryObject<Block, BlockItem> INFINITE_CONTROL_MATRIX = BLOCKS
            .register("infinite_control_matrix", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY));

    public static final BlockRegistryObject<Block, BlockItem> OVERCLOCKED_CONTROL_MATRIX = BLOCKS
            .register("overclocked_control_matrix", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED));

    public static final BlockRegistryObject<Block, BlockItem> QUANTUM_CONTROL_MATRIX = BLOCKS
            .register("quantum_control_matrix", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN));

    public static final BlockRegistryObject<Block, BlockItem> DENSE_CONTROL_MATRIX = BLOCKS
            .register("dense_control_matrix", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY));

    public static final BlockRegistryObject<Block, BlockItem> MULTIVERSAL_CONTROL_MATRIX = BLOCKS
            .register("multiversal_control_matrix", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK));

    public static final BlockRegistryObject<Block, BlockItem> TITANIUM_CASING = BLOCKS
            .register("titanium_casing", BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE));

}
