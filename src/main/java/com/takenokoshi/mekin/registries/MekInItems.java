package com.takenokoshi.mekin.registries;

import com.takenokoshi.mekin.core.MekInConstants;
import com.takenokoshi.mekut.item.MekUtBasicItem;

import mekanism.api.text.EnumColor;
import mekanism.common.registration.impl.ItemDeferredRegister;
import mekanism.common.registration.impl.ItemRegistryObject;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class MekInItems {
    public static final ItemDeferredRegister ITEMS = new ItemDeferredRegister(MekInConstants.MODID);

    // alloy
    public static final ItemRegistryObject<MekUtBasicItem> PLUTONIUM_ALLOY = registerBasic(
            "plutonium_alloy", 0x1F919C, false);
    public static final ItemRegistryObject<MekUtBasicItem> POLONIUM_ALLOY = registerBasic(
            "polonium_alloy", 0x1B9E7B, false);
    public static final ItemRegistryObject<MekUtBasicItem> NEUTRON_ALLOY = registerBasic(
            "neutron_alloy", 0xFFFFFF, false);
    public static final ItemRegistryObject<MekUtBasicItem> PHOTONIC_ALLOY = registerBasic(
            "photonic_alloy", 0xFFDAB5, false);
    public static final ItemRegistryObject<MekUtBasicItem> ALPHA_ALLOY = registerBasic(
            "alpha_alloy", 0x2A2121, false);
    public static final ItemRegistryObject<MekUtBasicItem> BETA_ALLOY = registerBasic(
            "beta_alloy", 0x39405A, false);
    public static final ItemRegistryObject<MekUtBasicItem> GAMMA_ALLOY = registerBasic(
            "gamma_alloy", 0xF1ED97, false);
    public static final ItemRegistryObject<MekUtBasicItem> DELTA_ALLOY = registerBasic(
            "delta_alloy", 0x6FAFE6, false);

    public static final ItemRegistryObject<MekUtBasicItem> LUMINOUS_ALLOY = registerBasic(
            "luminous_alloy", 0xFFBC5E, true);
    public static final ItemRegistryObject<MekUtBasicItem> STELLER_ALLOY = registerBasic(
            "steller_alloy", 0xFDFFA8, true);
    public static final ItemRegistryObject<MekUtBasicItem> COSMIC_ALLOY = registerBasic(
            "cosmic_alloy", 0xDAE2E2, true);
    public static final ItemRegistryObject<MekUtBasicItem> ASTRAL_ALLOY = registerBasic(
            "astral_alloy", 0x1B263B, true);

    // control circuit
    public static final ItemRegistryObject<Item> CONTROL_CIRCUIT_COMPONENT = ITEMS
            .register("control_circuit_component");
    public static final ItemRegistryObject<Item> CONTROL_CIRCUIT_CORE = ITEMS
            .register("control_circuit_core");

    public static final ItemRegistryObject<MekUtBasicItem> ENHANCED_CONTROL_CIRCUIT = registerBasic(
            "enhanced_control_circuit", 0x1F919C, false);
    public static final ItemRegistryObject<MekUtBasicItem> POTENT_CONTROL_CIRCUIT = registerBasic(
            "potent_control_circuit", 0x1B9E7B, false);
    public static final ItemRegistryObject<MekUtBasicItem> PRIME_CONTROL_CIRCUIT = registerBasic(
            "prime_control_circuit", 0xFFFFFF, false);
    public static final ItemRegistryObject<MekUtBasicItem> APEX_CONTROL_CIRCUIT = registerBasic(
            "apex_control_circuit", 0xFFDAB5, false);
    public static final ItemRegistryObject<MekUtBasicItem> GENERATION_2_CONTROL_CIRCUIT = registerBasic(
            "generation_2_control_circuit", 0x39405A, false);
    public static final ItemRegistryObject<MekUtBasicItem> GENERATION_3_CONTROL_CIRCUIT = registerBasic(
            "generation_3_control_circuit", 0xA4B1E4, false);
    public static final ItemRegistryObject<MekUtBasicItem> GENERATION_5_CONTROL_CIRCUIT = registerBasic(
            "generation_5_control_circuit", 0xF1ED97, false);
    public static final ItemRegistryObject<MekUtBasicItem> GENERATION_7_CONTROL_CIRCUIT = registerBasic(
            "generation_7_control_circuit", 0x6FAFE6, false);

    public static final ItemRegistryObject<MekUtBasicItem> NEBULAR_CONTROL_CIRCUIT = registerBasic(
            "nebular_control_circuit", 0xFFBC5E, true);
    public static final ItemRegistryObject<MekUtBasicItem> GALACTIC_CONTROL_CIRCUIT = registerBasic(
            "galactic_control_circuit", 0xFDFFA8, true);
    public static final ItemRegistryObject<MekUtBasicItem> INTERSTELLER_CONTROL_CIRCUIT = registerBasic(
            "intersteller_control_circuit", 0xDAE2E2, true);
    public static final ItemRegistryObject<MekUtBasicItem> ASTRAL_CONTROL_CIRCUIT = registerBasic(
            "astral_control_circuit", 0x1B263B, true);

    // pellet
    public static final ItemRegistryObject<Item> NEUTROLIGHT_PELLET = ITEMS
            .register("neutrolight_pellet");
    // ingot
    public static final ItemRegistryObject<Item> SILVER_INGOT = ITEMS
            .register("silver_ingot");
    public static final ItemRegistryObject<Item> TITANIUM_INGOT = ITEMS
            .register("titanium_ingot");

    // dust
    public static final ItemRegistryObject<Item> SILVER_DUST = ITEMS
            .register("silver_dust");
    public static final ItemRegistryObject<Item> TITANIUM_DUST = ITEMS
            .register("titanium_dust");

    // dirty crystal
    public static final ItemRegistryObject<Item> DIRTY_AMETHYST_CRYSTAL = ITEMS.register("dirty_amethyst_crystal");
    public static final ItemRegistryObject<Item> DIRTY_COAL_CRYSTAL = ITEMS.register("dirty_coal_crystal");
    public static final ItemRegistryObject<Item> DIRTY_COPPER_CRYSTAL = ITEMS.register("dirty_copper_crystal");
    public static final ItemRegistryObject<Item> DIRTY_DIAMOND_CRYSTAL = ITEMS.register("dirty_diamond_crystal");
    public static final ItemRegistryObject<Item> DIRTY_EMERALD_CRYSTAL = ITEMS.register("dirty_emerald_crystal");
    public static final ItemRegistryObject<Item> DIRTY_FLUORITE_CRYSTAL = ITEMS.register("dirty_fluorite_crystal");
    public static final ItemRegistryObject<Item> DIRTY_GOLD_CRYSTAL = ITEMS.register("dirty_gold_crystal");
    public static final ItemRegistryObject<Item> DIRTY_IRON_CRYSTAL = ITEMS.register("dirty_iron_crystal");
    public static final ItemRegistryObject<Item> DIRTY_LAPIS_LAZULI_CRYSTAL = ITEMS
            .register("dirty_lapis_lazuli_crystal");
    public static final ItemRegistryObject<Item> DIRTY_LEAD_CRYSTAL = ITEMS.register("dirty_lead_crystal");
    public static final ItemRegistryObject<Item> DIRTY_NAQUADAH_CRYSTAL = ITEMS.register("dirty_naquadah_crystal");
    public static final ItemRegistryObject<Item> DIRTY_NETHERITE_CRYSTAL = ITEMS.register("dirty_netherite_crystal");
    public static final ItemRegistryObject<Item> DIRTY_OSMIUM_CRYSTAL = ITEMS.register("dirty_osmium_crystal");
    public static final ItemRegistryObject<Item> DIRTY_QUARTZ_CRYSTAL = ITEMS.register("dirty_quartz_crystal");
    public static final ItemRegistryObject<Item> DIRTY_REDSTONE_CRYSTAL = ITEMS.register("dirty_redstone_crystal");
    public static final ItemRegistryObject<Item> DIRTY_SILICON_CRYSTAL = ITEMS.register("dirty_silicon_crystal");
    public static final ItemRegistryObject<Item> DIRTY_TIN_CRYSTAL = ITEMS.register("dirty_tin_crystal");
    public static final ItemRegistryObject<Item> DIRTY_URANIUM_CRYSTAL = ITEMS.register("dirty_uranium_crystal");

    // charged shard
    public static final ItemRegistryObject<Item> CHARGED_AMETHYST_SHARD = ITEMS.register("charged_amethyst_shard");
    public static final ItemRegistryObject<Item> CHARGED_COAL_SHARD = ITEMS.register("charged_coal_shard");
    public static final ItemRegistryObject<Item> CHARGED_COPPER_SHARD = ITEMS.register("charged_copper_shard");
    public static final ItemRegistryObject<Item> CHARGED_DIAMOND_SHARD = ITEMS.register("charged_diamond_shard");
    public static final ItemRegistryObject<Item> CHARGED_EMERALD_SHARD = ITEMS.register("charged_emerald_shard");
    public static final ItemRegistryObject<Item> CHARGED_FLUORITE_SHARD = ITEMS.register("charged_fluorite_shard");
    public static final ItemRegistryObject<Item> CHARGED_GOLD_SHARD = ITEMS.register("charged_gold_shard");
    public static final ItemRegistryObject<Item> CHARGED_IRON_SHARD = ITEMS.register("charged_iron_shard");
    public static final ItemRegistryObject<Item> CHARGED_LAPIS_LAZULI_SHARD = ITEMS
            .register("charged_lapis_lazuli_shard");
    public static final ItemRegistryObject<Item> CHARGED_LEAD_SHARD = ITEMS.register("charged_lead_shard");
    public static final ItemRegistryObject<Item> CHARGED_NAQUADAH_SHARD = ITEMS.register("charged_naquadah_shard");
    public static final ItemRegistryObject<Item> CHARGED_NETHERITE_SHARD = ITEMS.register("charged_netherite_shard");
    public static final ItemRegistryObject<Item> CHARGED_OSMIUM_SHARD = ITEMS.register("charged_osmium_shard");
    public static final ItemRegistryObject<Item> CHARGED_QUARTZ_SHARD = ITEMS.register("charged_quartz_shard");
    public static final ItemRegistryObject<Item> CHARGED_REDSTONE_SHARD = ITEMS.register("charged_redstone_shard");
    public static final ItemRegistryObject<Item> CHARGED_SILICON_SHARD = ITEMS.register("charged_silicon_shard");
    public static final ItemRegistryObject<Item> CHARGED_TIN_SHARD = ITEMS.register("charged_tin_shard");
    public static final ItemRegistryObject<Item> CHARGED_URANIUM_SHARD = ITEMS.register("charged_uranium_shard");

    // starlight
    public static final ItemRegistryObject<Item> AMETHYST_STARLIGHT = registerFoiling("amethyst_starlight");
    public static final ItemRegistryObject<Item> COAL_STARLIGHT = registerFoiling("coal_starlight");
    public static final ItemRegistryObject<Item> COPPER_STARLIGHT = registerFoiling("copper_starlight");
    public static final ItemRegistryObject<Item> DIAMOND_STARLIGHT = registerFoiling("diamond_starlight");
    public static final ItemRegistryObject<Item> EMERALD_STARLIGHT = registerFoiling("emerald_starlight");
    public static final ItemRegistryObject<Item> FLUORITE_STARLIGHT = registerFoiling("fluorite_starlight");
    public static final ItemRegistryObject<Item> GOLD_STARLIGHT = registerFoiling("gold_starlight");
    public static final ItemRegistryObject<Item> IRON_STARLIGHT = registerFoiling("iron_starlight");
    public static final ItemRegistryObject<Item> LAPIS_LAZULI_STARLIGHT = registerFoiling("lapis_lazuli_starlight");
    public static final ItemRegistryObject<Item> LEAD_STARLIGHT = registerFoiling("lead_starlight");
    public static final ItemRegistryObject<Item> NAQUADAH_STARLIGHT = registerFoiling("naquadah_starlight");
    public static final ItemRegistryObject<Item> NETHERITE_STARLIGHT = registerFoiling("netherite_starlight");
    public static final ItemRegistryObject<Item> OSMIUM_STARLIGHT = registerFoiling("osmium_starlight");
    public static final ItemRegistryObject<Item> QUARTZ_STARLIGHT = registerFoiling("quartz_starlight");
    public static final ItemRegistryObject<Item> REDSTONE_STARLIGHT = registerFoiling("redstone_starlight");
    public static final ItemRegistryObject<Item> SILICON_STARLIGHT = registerFoiling("silicon_starlight");
    public static final ItemRegistryObject<Item> TIN_STARLIGHT = registerFoiling("tin_starlight");
    public static final ItemRegistryObject<Item> URANIUM_STARLIGHT = registerFoiling("uranium_starlight");

    public static final ItemRegistryObject<Item> TITANIUM_STARLIGHT = registerFoiling("titanium_starlight");
    public static final ItemRegistryObject<Item> SILVER_STARLIGHT = registerFoiling("silver_starlight");
    public static final ItemRegistryObject<Item> IRIDIUM_STARLIGHT = registerFoiling("iridium_starlight");

    public static final ItemRegistryObject<Item> SUPER_QUARTZ_STARLIGHT = registerFoiling("super_quartz_starlight");
    public static final ItemRegistryObject<Item> RADIOACTIVE_STARLIGHT = registerFoiling("radioactive_starlight");
    public static final ItemRegistryObject<Item> HEAVY_METAL_STARLIGHT = registerFoiling("heavy_metal_starlight");
    public static final ItemRegistryObject<Item> INDUSTRIAL_STARLIGHT = registerFoiling("industrial_starlight");
    public static final ItemRegistryObject<Item> ENERGITIC_STARLIGHT = registerFoiling("energitic_starlight");
    public static final ItemRegistryObject<Item> JEWELRY_STARLIGHT = registerFoiling("jewelry_starlight");

    public static final ItemRegistryObject<Item> ETERNAL_STARLIGHT = ITEMS
            .register("eternal_starlight", EnumColor.INDIGO);


    // ================================================================
    // 以下 27 项曾存在于 ja_jp 与贴图目录里，但注册代码被删掉了（2026-12-03 恢复注册）。
    // 贴图路径沿用仓库里已有的 textures/item/**；没有贴图的 8 项见 _placeholder 注释。
    // ================================================================
    // 锭 / 粉 / 浓缩
    public static final ItemRegistryObject<MekUtBasicItem> SCARLET_SILVER_INGOT = registerBasic(
            "scarlet_silver_ingot", 0x8E2C3A, false);
    public static final ItemRegistryObject<MekUtBasicItem> ASTRAL_GLOWSTONE_INGOT = registerBasic(
            "astral_glowstone_ingot", 0xFFD98A, false);
    public static final ItemRegistryObject<MekUtBasicItem> NEUTRONIUM_INGOT = registerBasic(
            "neutronium_ingot", 0xD9D9D9, false);
    public static final ItemRegistryObject<MekUtBasicItem> SEMICONDUCTIVE_ALLOY_INGOT = registerBasic(
            "semiconductive_alloy_ingot", 0x7A8CA0, false);
    public static final ItemRegistryObject<Item> SCARLET_SILVER_DUST = ITEMS
            .register("scarlet_silver_dust");
    public static final ItemRegistryObject<MekUtBasicItem> ENRICHED_SCARLET_SILVER = registerBasic(
            "enriched_scarlet_silver", 0xB33A4A, true);

    // 合金（exorefractive / trajectory / resonance / coodinate 四张贴图是占位，见 textures/item/alloy）
    public static final ItemRegistryObject<MekUtBasicItem> EXOREFRACTIVE_PRISMATIC_ALLOY = registerBasic(
            "exorefractive_prismatic_alloy", 0xC9A0FF, true);
    public static final ItemRegistryObject<MekUtBasicItem> TRAJECTORY_ALLOY = registerBasic(
            "trajectory_alloy", 0x6FAFE6, false);
    public static final ItemRegistryObject<MekUtBasicItem> RESONANCE_ALLOY = registerBasic(
            "resonance_alloy", 0x8BE0C0, false);
    public static final ItemRegistryObject<MekUtBasicItem> COORDINATE_ALLOY = registerBasic(
            "coordinate_alloy", 0xA0E0FF, false);

    // 控制电路（analysis / memory / relativity / timespace 四走占位贴图）
    public static final ItemRegistryObject<MekUtBasicItem> ANALYSIS_CONTROL_CIRCUIT = registerBasic(
            "analysis_control_circuit", 0x5BC8E8, false);
    public static final ItemRegistryObject<MekUtBasicItem> MEMORY_CONTROL_CIRCUIT = registerBasic(
            "memory_control_circuit", 0x8E6BE8, false);
    public static final ItemRegistryObject<MekUtBasicItem> RELATIVITY_CONTROL_CIRCUIT = registerBasic(
            "relativity_control_circuit", 0xE8A34A, false);
    public static final ItemRegistryObject<MekUtBasicItem> TIMESPACE_CONTROL_CIRCUIT = registerBasic(
            "timespace_control_circuit", 0xE85BC8, false);

    // 处理器（贴图 + 印刷版贴图此前都已存在，但一个都没注册）
    public static final ItemRegistryObject<Item> PHOTON_PROCESSOR = ITEMS
            .register("photon_processor");
    public static final ItemRegistryObject<Item> GRAVITON_PROCESSOR = ITEMS
            .register("graviton_processor");
    public static final ItemRegistryObject<Item> OBSERVATION_PROCESSOR = ITEMS
            .register("observation_processor");
    public static final ItemRegistryObject<Item> TRANSMISSION_PROCESSOR = ITEMS
            .register("transmission_processor");
    public static final ItemRegistryObject<Item> RANDOM_PROCESSOR = ITEMS
            .register("random_processor");
    public static final ItemRegistryObject<Item> CLOCK_PROCESSOR = ITEMS
            .register("clock_processor");
    public static final ItemRegistryObject<Item> PRINTED_PHOTON_PROCESSOR = ITEMS
            .register("printed_photon_processor");
    public static final ItemRegistryObject<Item> PRINTED_GRAVITON_PROCESSOR = ITEMS
            .register("printed_graviton_processor");
    public static final ItemRegistryObject<Item> PRINTED_OBSERVATION_PROCESSOR = ITEMS
            .register("printed_observation_processor");
    public static final ItemRegistryObject<Item> PRINTED_TRANSMISSION_PROCESSOR = ITEMS
            .register("printed_transmission_processor");
    public static final ItemRegistryObject<Item> PRINTED_RANDOM_PROCESSOR = ITEMS
            .register("printed_random_processor");
    public static final ItemRegistryObject<Item> PRINTED_CLOCK_PROCESSOR = ITEMS
            .register("printed_clock_processor");
    public static final ItemRegistryObject<Item> SEMICONDUCTIVE_ALLOY_CIRCUIT_BOARD = ITEMS
            .register("semiconductive_alloy_circuit_board");


    // ================================================================
    // 第二批孤儿贴图恢复（2026-12-03）：electrine / metastable / dimentional / overload
    // 同样属于「贴图还在、注册被删」。
    // ================================================================
    // electrine（电素）——无社区译名先例，中文暂定"电素"
    public static final ItemRegistryObject<MekUtBasicItem> ELECTRINE_INGOT = registerBasic(
            "electrine_ingot", 0x7FD4C1, false);
    public static final ItemRegistryObject<Item> ELECTRINE_DUST = ITEMS
            .register("electrine_dust");
    public static final ItemRegistryObject<MekUtBasicItem> ENRICHED_ELECTRINE = registerBasic(
            "enriched_electrine", 0xB4F0E6, true);
    // metastable（亚稳态金属，名字由作者指定）
    public static final ItemRegistryObject<MekUtBasicItem> METASTABLE_ALLOY_INGOT = registerBasic(
            "metastable_alloy_ingot", 0x9AA7B8, false);
    // dimentional -> 已纠正为 dimensional
    public static final ItemRegistryObject<Item> DIMENSIONAL_PROCESSOR = ITEMS
            .register("dimensional_processor");
    public static final ItemRegistryObject<Item> PRINTED_DIMENSIONAL_PROCESSOR = ITEMS
            .register("printed_dimensional_processor");
    // overload（过载，译名沿用 mekanism_utilities 官方 zh_cn）
    public static final ItemRegistryObject<Item> RAW_OVERLOAD = ITEMS
            .register("raw_overload");
    public static final ItemRegistryObject<Item> OVERLOAD_CLUMP = ITEMS
            .register("overload_clump");
    public static final ItemRegistryObject<Item> OVERLOAD_CRYSTAL = ITEMS
            .register("overload_crystal");
    public static final ItemRegistryObject<Item> OVERLOAD_SHARD = ITEMS
            .register("overload_shard");


    // ================================================================
    // 第三批：最后 5 组孤儿贴图（2026-12-03，按作者要求全注册）
    // flagment 是原文拼写错误，已纠正为 fragment
    // ================================================================
    public static final ItemRegistryObject<Item> NEUTRON_STAR_FRAGMENT = ITEMS
            .register("neutron_star_fragment");
    // 星光的 3 个缺项：用与现有 17 种星光一致的附魔光效
    public static final ItemRegistryObject<Item> CERTUS_QUARTZ_STARLIGHT = registerFoiling("certus_quartz_starlight");
    public static final ItemRegistryObject<Item> ENTRO_STARLIGHT = registerFoiling("entro_starlight");
    public static final ItemRegistryObject<Item> OVERLOAD_STARLIGHT = registerFoiling("overload_starlight");
    public static final ItemRegistryObject<Item> NEXUS_STORAGE_COMPONENT = ITEMS
            .register("nexus_storage_component");

    private static ItemRegistryObject<Item> registerFoiling(String name) {
        return ITEMS.registerItem(name, props -> new Item(props) {
            public boolean isFoil(ItemStack stack) {
                return true;
            };
        });
    }

    private static ItemRegistryObject<MekUtBasicItem> registerBasic(String name, int color, boolean isFoil) {
        return ITEMS.registerItem(name, props -> new MekUtBasicItem(props, color, isFoil));
    }
}
