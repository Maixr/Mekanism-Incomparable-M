package com.takenokoshi.mekin.recipe.building;

import java.util.List;

import com.jerry.mekmm.common.registries.MoreMachineBlocks;
import com.takenokoshi.mekin.core.MekInConstants;
import com.takenokoshi.mekin.registries.MekInBlocks;
import com.takenokoshi.mekin.registries.MekInItems;
import com.takenokoshi.mekin.registries.MekMMRegistryModule;
import com.takenokoshi.mekin.registries.MekInMachines;
import com.takenokoshi.mekin.registries.MekInx20Machines;
import com.takenokoshi.mekut.recipe.builder.ItemStackListFluidChemicalToItemRecipeBuilder;
import com.takenokoshi.mekut.registries.MekUtChemicals;
import com.takenokoshi.mekut.registries.MekUtItems;
import com.takenokoshi.mekut.registries.MekUtMachines;

import mekanism.common.registries.MekanismBlocks;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.registries.MekanismFluids;
import mekanism.common.registries.MekanismItems;
import mekanism.common.tags.MekanismTags;
import mekanism.generators.common.registries.GeneratorsFluids;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;

public class SDARecipes {

    private static final List<MachineData> ENHANCED_MACHINES;
    private static final List<MachineData> POTENT_MACHINES;
    private static final List<MachineData> PRIME_MACHINES;
    private static final List<MachineData> APEX_MACHINES;

    public static void buildRecipes(RecipeOutput output) {
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInBlocks.TITANIUM_CASING, 1))
                .addItemInput(MekInItems.TITANIUM_INGOT, 16)
                .addItemInput(MekanismBlocks.STEEL_CASING, 256)
                .setFluidInput(Tags.Fluids.WATER, 10000)
                .setChemicalInput(MekUtChemicals.IRIDIUM.asStack(4_000_000L))
                .build(output, MekInConstants.rl("small_digital_assembler/titanium_casing"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInMachines.ANTINEUTRONIC_EXISTENCE_TRANSMUTATOR, 1))
                .addItemInput(MekInItems.PRIME_CONTROL_CIRCUIT, 32)
                .addItemInput(MekInItems.NEUTRON_ALLOY, 64)
                .addItemInput(MekInBlocks.TITANIUM_CASING, 256)
                .addItemInput(MekanismBlocks.ANTIPROTONIC_NUCLEOSYNTHESIZER, 16)
                .setFluidInput(GeneratorsFluids.FUSION_FUEL.asStack(10000))
                .setChemicalInput(MekanismChemicals.ANTIMATTER.asStack(10000))
                .build(output, MekInConstants
                        .rl("small_digital_assembler/machine/normal/antineutronic_existence_transmutator"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInMachines.CHEMICAL_EXTRACTOR, 1))
                .addItemInput(MekInItems.POTENT_CONTROL_CIRCUIT, 2)
                .addItemInput(MekInItems.POLONIUM_ALLOY, 4)
                .addItemInput(MekUtItems.IRIDIUM_DUST, 8)
                .addItemInput(MekanismBlocks.CHEMICAL_WASHER, 1)
                .addItemInput(MekanismBlocks.ELECTROLYTIC_SEPARATOR, 1)
                .setFluidInput(MekanismFluids.ETHENE.asStack(1000))
                .setChemicalInput(MekanismChemicals.LITHIUM.asStack(1000))
                .build(output, MekInConstants.rl("small_digital_assembler/machine/normal/chamical_extractor"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInMachines.CHEMICAL_LEACHING_CHAMBER, 1))
                .addItemInput(MekInItems.ENHANCED_CONTROL_CIRCUIT, 2)
                .addItemInput(MekInItems.PLUTONIUM_ALLOY, 4)
                .addItemInput(MekanismBlocks.PRESSURIZED_REACTION_CHAMBER, 1)
                .addItemInput(MekanismTags.Items.INGOTS_BRONZE, 128)
                .setFluidInput(GeneratorsFluids.FUSION_FUEL.asStack(2000))
                .setChemicalInput(MekanismChemicals.OSMIUM.asStack(6400))
                .build(output, MekInConstants.rl("small_digital_assembler/machine/normal/chamical_leaching_chamber"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInMachines.CHEMICAL_REFINER, 1))
                .addItemInput(MekInItems.POTENT_CONTROL_CIRCUIT, 8)
                .addItemInput(MekInItems.POLONIUM_ALLOY, 16)
                .addItemInput(MekanismBlocks.CHEMICAL_INJECTION_CHAMBER, 1)
                .addItemInput(MekanismBlocks.PURIFICATION_CHAMBER, 1)
                .addItemInput(MekanismBlocks.CRUSHER, 1)
                .addItemInput(MekanismBlocks.ENRICHMENT_CHAMBER, 1)
                .addItemInput(MekanismBlocks.ENERGIZED_SMELTER, 1)
                .setFluidInput(Tags.Fluids.LAVA, 2000)
                .setChemicalInput(MekanismChemicals.LITHIUM.asStack(4000))
                .build(output, MekInConstants.rl("small_digital_assembler/machine/normal/chamical_refiner"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInMachines.METEOR_COLLECTOR, 1))
                .addItemInput(MekUtItems.COMET_CONTROL_CIRCUIT, 8)
                .addItemInput(MekUtItems.STARDUST_ALLOY, 16)
                .addItemInput(MekanismBlocks.LASER, 1)
                .addItemInput(MekanismBlocks.LASER_TRACTOR_BEAM, 1)
                .addItemInput(MekanismBlocks.STEEL_CASING, 64)
                .setFluidInput(Tags.Fluids.LAVA, 2000)
                .setChemicalInput(MekanismChemicals.LITHIUM.asStack(4000))
                .build(output, MekInConstants.rl("small_digital_assembler/machine/normal/meteor_collector"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInMachines.ADVANCED_METEOR_COLLECTOR, 1))
                .addItemInput(MekInItems.ASTRAL_CONTROL_CIRCUIT, 8)
                .addItemInput(MekInItems.ASTRAL_ALLOY, 16)
                .addItemInput(MekInMachines.METEOR_COLLECTOR, 1)
                .setFluidInput(Tags.Fluids.LAVA, 50000)
                .setChemicalInput(MekanismChemicals.OSMIUM.asStack(8_000L))
                .build(output, MekInConstants.rl("small_digital_assembler/machine/normal/advanced_meteor_collector"));
        ItemStackListFluidChemicalToItemRecipeBuilder
                .smallDigitalAssembler(new ItemStack(MekInMachines.FLUX_CONDENSER, 1))
                .addItemInput(MekInItems.PRIME_CONTROL_CIRCUIT, 4)
                .addItemInput(MekInItems.PHOTONIC_ALLOY, 8)
                .addItemInput(MekanismBlocks.ULTIMATE_INDUCTION_CELL, 64)
                .addItemInput(MekanismBlocks.DYNAMIC_TANK, 64)
                .addItemInput(MekanismBlocks.STEEL_BLOCK, 64)
                .setFluidInput(GeneratorsFluids.FUSION_FUEL.asStack(1000))
                .setChemicalInput(MekanismChemicals.GOLD.asStack(8_000_000L))
                .build(output, MekInConstants.rl("small_digital_assembler/machine/normal/flux_condenser"));

        ENHANCED_MACHINES.forEach(data -> {
            var builder = ItemStackListFluidChemicalToItemRecipeBuilder
                    .smallDigitalAssembler(new ItemStack(data.afterMachine, 1))
                    .addItemInput(MekInItems.ENHANCED_CONTROL_CIRCUIT, 8)
                    .addItemInput(MekInItems.PLUTONIUM_ALLOY, 16)
                    .addItemInput(MekanismItems.HDPE_SHEET, 16)
                    .addItemInput(data.beforeMachine, 1)
                    .setFluidInput(MekanismFluids.HEAVY_WATER.asStack(1000))
                    .setChemicalInput(MekanismChemicals.LITHIUM.asStack(1000));
            for (String requiredMod : data.requiredMods) {
                builder.addCondition(new ModLoadedCondition(requiredMod));
            }
            builder.build(output, MekInConstants.rl("small_digital_assembler/machine/enhanced/" + data.name));
        });
        POTENT_MACHINES.forEach(data -> {
            var builder = ItemStackListFluidChemicalToItemRecipeBuilder
                    .smallDigitalAssembler(new ItemStack(data.afterMachine, 1))
                    .addItemInput(MekInItems.POTENT_CONTROL_CIRCUIT, 8)
                    .addItemInput(MekInItems.POLONIUM_ALLOY, 16)
                    .addItemInput(MekanismItems.HDPE_SHEET, 16)
                    .addItemInput(data.beforeMachine, 1)
                    .setFluidInput(MekanismFluids.HEAVY_WATER.asStack(1000))
                    .setChemicalInput(MekanismChemicals.LITHIUM.asStack(1000));
            for (String requiredMod : data.requiredMods) {
                builder.addCondition(new ModLoadedCondition(requiredMod));
            }
            builder.build(output, MekInConstants.rl("small_digital_assembler/machine/potent/" + data.name));
        });
        PRIME_MACHINES.forEach(data -> {
            var builder = ItemStackListFluidChemicalToItemRecipeBuilder
                    .smallDigitalAssembler(new ItemStack(data.afterMachine, 1))
                    .addItemInput(MekInItems.PRIME_CONTROL_CIRCUIT, 8)
                    .addItemInput(MekInItems.NEUTRON_ALLOY, 16)
                    .addItemInput(MekanismItems.HDPE_SHEET, 16)
                    .addItemInput(data.beforeMachine, 1)
                    .setFluidInput(MekanismFluids.HEAVY_WATER.asStack(1000))
                    .setChemicalInput(MekanismChemicals.LITHIUM.asStack(1000));
            for (String requiredMod : data.requiredMods) {
                builder.addCondition(new ModLoadedCondition(requiredMod));
            }
            builder.build(output, MekInConstants.rl("small_digital_assembler/machine/prime/" + data.name));
        });
        APEX_MACHINES.forEach(data -> {
            var builder = ItemStackListFluidChemicalToItemRecipeBuilder
                    .smallDigitalAssembler(new ItemStack(data.afterMachine, 1))
                    .addItemInput(MekInItems.APEX_CONTROL_CIRCUIT, 8)
                    .addItemInput(MekInItems.PHOTONIC_ALLOY, 16)
                    .addItemInput(MekanismItems.HDPE_SHEET, 16)
                    .addItemInput(data.beforeMachine, 1)
                    .setFluidInput(MekanismFluids.HEAVY_WATER.asStack(1000))
                    .setChemicalInput(MekanismChemicals.LITHIUM.asStack(1000));
            for (String requiredMod : data.requiredMods) {
                builder.addCondition(new ModLoadedCondition(requiredMod));
            }
            builder.build(output, MekInConstants.rl("small_digital_assembler/machine/apex/" + data.name));
        });
    }

    protected static record MachineData(ItemLike beforeMachine, ItemLike afterMachine, String name,
            String[] requiredMods) {
        public MachineData(ItemLike beforeMachine, ItemLike afterMachine, String name) {
            this(beforeMachine, afterMachine, name, new String[] {});
        }
    }

    static {
        ENHANCED_MACHINES = List.of(new MachineData[] {
                new MachineData(
                        MekanismBlocks.CHEMICAL_INFUSER,
                        MekInx20Machines.ENHANCED_CHEMICAL_INFUSER,
                        "chemical_infuser"),
                new MachineData(
                        MekanismBlocks.CRUSHER,
                        MekInx20Machines.ENHANCED_CRUSHER,
                        "crusher"),
                new MachineData(
                        MekUtMachines.TWEAKED_ENERGIZED_SMELTER,
                        MekInx20Machines.ENHANCED_ENERGIZED_SMELTER,
                        "energized_smelter"),
                new MachineData(
                        MekanismBlocks.ENRICHMENT_CHAMBER,
                        MekInx20Machines.ENHANCED_ENRICHMENT_CHAMBER,
                        "enrichment_chamber"),
                new MachineData(
                        MekanismBlocks.PRECISION_SAWMILL,
                        MekInx20Machines.ENHANCED_PRECISION_SAWMILL,
                        "precision_sawmill"),
                new MachineData(
                        MekanismBlocks.ROTARY_CONDENSENTRATOR,
                        MekInx20Machines.ENHANCED_ROTARY_CONDENSENTRATOR,
                        "rotary_condensentrator"),
        });
        POTENT_MACHINES = List.of(new MachineData[] {
                new MachineData(
                        MekUtMachines.COMPACT_BOILER,
                        MekInx20Machines.POTENT_BOILER,
                        "boiler"),
                new MachineData(
                        MekanismBlocks.ELECTROLYTIC_SEPARATOR,
                        MekInx20Machines.POTENT_ELECTROLYTIC_SEPARATOR,
                        "electrolytic_separator"),
                new MachineData(
                        MekUtMachines.ICE_MAKER,
                        MekInx20Machines.POTENT_ICE_MAKER,
                        "ice_maker"),
                new MachineData(
                        MekUtMachines.COMPACT_INDUSTRIAL_TURBINE,
                        MekInx20Machines.POTENT_INDUSTRIAL_TURBINE,
                        "industrial_turbine"),
                new MachineData(
                        MekanismBlocks.OSMIUM_COMPRESSOR,
                        MekInx20Machines.POTENT_OSMIUM_COMPRESSOR,
                        "osmium_compressor"),
                new MachineData(
                        MekanismBlocks.PAINTING_MACHINE,
                        MekInx20Machines.POTENT_PAINTING_MACHINE,
                        "painting_machine"),
                new MachineData(
                        MekanismBlocks.PURIFICATION_CHAMBER,
                        MekInx20Machines.POTENT_PURIFICATION_CHAMBER,
                        "purification_chamber"),
                new MachineData(
                        MekUtMachines.SMALL_DIGITAL_ASSEMBLER,
                        MekInx20Machines.POTENT_SMALL_DIGITAL_ASSEMBLER,
                        "small_digital_assembler"),
                new MachineData(
                        MekUtMachines.COMPACT_THERMAL_EVAPOLATION_PLANT,
                        MekInx20Machines.POTENT_THERMAL_EVAPORATION_PLANT,
                        "thermal_evaporation_plant"),
                new MachineData(
                        MoreMachineBlocks.RECYCLER,
                        MekMMRegistryModule.POTENT_RECYCLER,
                        "recycler",
                        new String[] { "mekmm" }),
        });
        PRIME_MACHINES = List.of(new MachineData[] {
                new MachineData(
                        MekUtMachines.CHEMICAL_CUTTER,
                        MekInx20Machines.PRIME_CHEMICAL_CUTTER,
                        "chemical_cutter"),
                new MachineData(
                        MekanismBlocks.CHEMICAL_INJECTION_CHAMBER,
                        MekInx20Machines.PRIME_CHEMICAL_INJECTION_CHAMBER,
                        "chemical_injection_chamber"),
                new MachineData(
                        MekUtMachines.COMPACT_FISSION_REACTOR,
                        MekInx20Machines.PRIME_FISSION_REACTOR,
                        "fission_reactor"),
                new MachineData(
                        MekUtMachines.SMALL_DIGITAL_REACTION_CHAMBER,
                        MekInx20Machines.PRIME_SMALL_DIGITAL_REACTION_CHAMBER,
                        "small_digital_reaction_chamber"),
        });
        APEX_MACHINES = List.of(new MachineData[] {
                new MachineData(
                        MekanismBlocks.CHEMICAL_CRYSTALLIZER,
                        MekInx20Machines.APEX_CHEMICAL_CRYSTALLIZER,
                        "chemical_crystallizer"),
                new MachineData(
                        MekanismBlocks.CHEMICAL_DISSOLUTION_CHAMBER,
                        MekInx20Machines.APEX_CHEMICAL_DISSOLUTION_CHAMBER,
                        "chemical_dissolution_chamber"),
                new MachineData(
                        MekanismBlocks.CHEMICAL_WASHER,
                        MekInx20Machines.APEX_CHEMICAL_WASHER,
                        "chemical_washer"),
                new MachineData(
                        MekUtMachines.LAZER_COMPRESS_NUCLEO_SYNTHESIZER,
                        MekInx20Machines.APEX_LAZER_COMPRESS_NUCLEO_SYNTHESIZER,
                        "lazer_compress_nucleo_synthesizer"),
                new MachineData(
                        MekUtMachines.COMPACT_SUPERCRITICAL_PHASE_SHIFTER,
                        MekInx20Machines.APEX_SUPERCRITICAL_PHASE_SHIFTER,
                        "supercritical_phase_shifter"),
        });
    }
}
