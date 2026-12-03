package com.takenokoshi.mekin.model;

import com.jerry.mekmm.Mekmm;
import com.takenokoshi.mekaddonlib.registration.MachineRegistryObject;
import com.takenokoshi.mekin.core.MekInConstants;
import com.takenokoshi.mekin.registries.MekInTieredMachines;
import com.takenokoshi.mekin.registries.MekInBlocks;
import com.takenokoshi.mekin.registries.MekInGen7Machines;
import com.takenokoshi.mekin.registries.MekMMRegistryModule;
import com.takenokoshi.mekin.registries.MekInMachines;
import com.takenokoshi.mekut.core.MekUtConstants;

import mekanism.common.Mekanism;
import mekanism.common.block.attribute.AttributeStateActive;
import mekanism.common.block.attribute.Attributes;
import mekanism.common.registration.impl.BlockRegistryObject;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.ModelFile.UncheckedModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class MekInBlockModelProvider extends BlockStateProvider {

    public static final ExistingFileHelper.ResourceType TEXTURE = new ExistingFileHelper.ResourceType(
            PackType.CLIENT_RESOURCES, ".png", "textures");
    protected static final ExistingFileHelper.ResourceType MODEL = new ExistingFileHelper.ResourceType(
            PackType.CLIENT_RESOURCES, ".json", "models");

    protected final ExistingFileHelper exFileHelper;

    public MekInBlockModelProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, MekInConstants.MODID, exFileHelper);
        this.exFileHelper = exFileHelper;
    }

    @Override
    protected void registerStatesAndModels() {
        simpleBlockWithItem(MekInBlocks.BASIC_CONTROL_MATRIX.get(),
                models().cubeAll("block/control_matrix/basic", MekInConstants.rl("block/control_matrix/basic")));
        simpleBlockWithItem(MekInBlocks.ADVANCED_CONTROL_MATRIX.get(),
                models().cubeAll("block/control_matrix/advanced", MekInConstants.rl("block/control_matrix/advanced")));
        simpleBlockWithItem(MekInBlocks.ELITE_CONTROL_MATRIX.get(),
                models().cubeAll("block/control_matrix/elite", MekInConstants.rl("block/control_matrix/elite")));
        simpleBlockWithItem(MekInBlocks.ULTIMATE_CONTROL_MATRIX.get(),
                models().cubeAll("block/control_matrix/ultimate", MekInConstants.rl("block/control_matrix/ultimate")));
        simpleBlockWithItem(MekInBlocks.DIGITAL_CONTROL_MATRIX.get(),
                models().cubeAll("block/control_matrix/digital", MekInConstants.rl("block/control_matrix/digital")));
        simpleBlockWithItem(MekInBlocks.AUGMENT_CONTROL_MATRIX.get(),
                models().cubeAll("block/control_matrix/knowledge", MekInConstants.rl("block/control_matrix/augment")));
        simpleBlockWithItem(MekInBlocks.STANDARD_CONTROL_MATRIX.get(),
                models().cubeAll("block/control_matrix/standard", MekInConstants.rl("block/control_matrix/standard")));
        simpleBlockWithItem(MekInBlocks.ENHANCED_CONTROL_MATRIX.get(),
                models().cubeAll("block/control_matrix/enhanced", MekInConstants.rl("block/control_matrix/enhanced")));
        simpleBlockWithItem(MekInBlocks.POTENT_CONTROL_MATRIX.get(),
                models().cubeAll("block/control_matrix/potemt", MekInConstants.rl("block/control_matrix/potent")));
        simpleBlockWithItem(MekInBlocks.PRIME_CONTROL_MATRIX.get(),
                models().cubeAll("block/control_matrix/prime", MekInConstants.rl("block/control_matrix/prime")));
        simpleBlockWithItem(MekInBlocks.APEX_CONTROL_MATRIX.get(),
                models().cubeAll("block/control_matrix/apex", MekInConstants.rl("block/control_matrix/apex")));
        simpleBlockWithItem(MekInBlocks.COMET_CONTROL_MATRIX.get(),
                models().cubeAll("block/control_matrix/comet", MekInConstants.rl("block/control_matrix/comet")));
        simpleBlockWithItem(MekInBlocks.TITANIUM_CASING.get(),
                models().cubeAll("block/casing/titanium", MekInConstants.rl("block/casing/titanium")));

        simpleMachine(
                MekInMachines.ANTINEUTRONIC_EXISTENCE_TRANSMUTATOR, true,
                "block/machine/aet",
                MekInConstants.rl("block/tier_decoration/prime"),
                MekInConstants.rl("block/machine_front/aet"),
                MekInConstants.rl("block/machine_front_active/aet"));
        simpleMachine(
                MekInMachines.CHEMICAL_EXTRACTOR, true,
                "block/machine/chemical_extractor",
                MekInConstants.rl("block/tier_decoration/potent"),
                MekInConstants.rl("block/machine_front/chemical_extractor"),
                MekInConstants.rl("block/machine_front_active/chemical_extractor"));
        simpleMachine(
                MekInMachines.CHEMICAL_LEACHING_CHAMBER, true,
                "block/machine/chemical_leaching_chamber",
                MekInConstants.rl("block/tier_decoration/enhanced"),
                MekInConstants.rl("block/machine_front/chemical_leaching_chamber"),
                MekInConstants.rl("block/machine_front_active/chemical_leaching_chamber"));
        simpleMachine(
                MekInMachines.CHEMICAL_REFINER, true,
                "block/machine/chemical_refiner",
                MekInConstants.rl("block/tier_decoration/potent"),
                MekInConstants.rl("block/machine_front/chemical_refiner"),
                MekInConstants.rl("block/machine_front_active/chemical_refiner"));
        simpleMachine(
                MekInMachines.FLUX_CONDENSER, true,
                "block/machine/flux_condenser",
                MekInConstants.rl("block/tier_decoration/apex"),
                MekInConstants.rl("block/machine_front/flux_condenser"),
                MekInConstants.rl("block/machine_front_active/flux_condenser"));
        simpleMachine(
                MekInMachines.METEOR_COLLECTOR, true,
                "block/machine/meteor_collector",
                MekUtConstants.rl("block/tier_decoration/comet"),
                MekInConstants.rl("block/machine_front/meteor_collector"),
                MekInConstants.rl("block/machine_front_active/meteor_collector"));
        simpleMachine(
                MekInMachines.ADVANCED_METEOR_COLLECTOR, true,
                "block/machine/advanced_meteor_collector",
                MekInConstants.rl("block/tier_decoration/astral"),
                MekInConstants.rl("block/machine_front/meteor_collector"),
                MekInConstants.rl("block/machine_front_active/meteor_collector"));

        simpleMachine(
                MekInTieredMachines.ENHANCED_CHEMICAL_INFUSER, true,
                "block/machine/enhanced/chemical_infuser",
                MekInConstants.rl("block/tier_decoration/enhanced"),
                MekInConstants.rl("block/machine_front/chemical_infuser"),
                MekInConstants.rl("block/machine_front_active/chemical_infuser"));
        simpleMachine(
                MekInTieredMachines.ENHANCED_CRUSHER, true,
                "block/machine/enhanced/crusher",
                MekInConstants.rl("block/tier_decoration/enhanced"),
                Mekanism.rl("block/crusher/front"),
                Mekanism.rl("block/crusher/front_active"));
        simpleMachine(
                MekInTieredMachines.ENHANCED_ENERGIZED_SMELTER, true,
                "block/machine/enhanced/energized_smelter",
                MekInConstants.rl("block/tier_decoration/enhanced"),
                Mekanism.rl("block/energized_smelter/front"),
                Mekanism.rl("block/energized_smelter/front_active"));
        simpleMachine(
                MekInTieredMachines.ENHANCED_ENRICHMENT_CHAMBER, true,
                "block/machine/enhanced/enrichment_chamber",
                MekInConstants.rl("block/tier_decoration/enhanced"),
                Mekanism.rl("block/enrichment_chamber/front"),
                Mekanism.rl("block/enrichment_chamber/front_active"));
        simpleMachine(
                MekInTieredMachines.ENHANCED_PRECISION_SAWMILL, true,
                "block/machine/enhanced/precision_sawmill",
                MekInConstants.rl("block/tier_decoration/enhanced"),
                Mekanism.rl("block/precision_sawmill/front"),
                Mekanism.rl("block/precision_sawmill/front_active"));
        simpleMachine(
                MekInTieredMachines.ENHANCED_ROTARY_CONDENSENTRATOR, true,
                "block/machine/enhanced/rotary_condensentrator",
                MekInConstants.rl("block/tier_decoration/enhanced"),
                MekInConstants.rl("block/machine_front/rotary_condensentrator"),
                MekInConstants.rl("block/machine_front_active/rotary_condensentrator"));

        simpleMachine(
                MekInTieredMachines.POTENT_BOILER, false,
                "block/machine/potent/boiler",
                MekInConstants.rl("block/tier_decoration/potent"),
                MekUtConstants.rl("block/machine_front/boiler"),
                MekUtConstants.rl("block/machine_front_active/boiler"));
        simpleMachine(
                MekInTieredMachines.POTENT_ELECTROLYTIC_SEPARATOR, true,
                "block/machine/potent/electrolytic_separator",
                MekInConstants.rl("block/tier_decoration/potent"),
                MekInConstants.rl("block/machine_front/electrolytic_separator"),
                MekInConstants.rl("block/machine_front_active/electrolytic_separator"));
        simpleMachine(
                MekInTieredMachines.POTENT_ICE_MAKER, true,
                "block/machine/potent/ice_maker",
                MekInConstants.rl("block/tier_decoration/potent"),
                MekUtConstants.rl("block/machine_front/ice_maker"),
                MekUtConstants.rl("block/machine_front_active/ice_maker"));
        simpleMachine(
                MekInTieredMachines.POTENT_INDUSTRIAL_TURBINE, true,
                "block/machine/potent/industrial_turbine",
                MekInConstants.rl("block/tier_decoration/potent"),
                MekUtConstants.rl("block/machine_front/industrial_turbine"),
                MekUtConstants.rl("block/machine_front_active/industrial_turbine"));
        simpleMachine(
                MekInTieredMachines.POTENT_OSMIUM_COMPRESSOR, true,
                "block/machine/potent/osmium_compressor",
                MekInConstants.rl("block/tier_decoration/potent"),
                Mekanism.rl("block/osmium_compressor/front"),
                Mekanism.rl("block/osmium_compressor/front_active"));
        simpleMachine(
                MekInTieredMachines.POTENT_PAINTING_MACHINE, true,
                "block/machine/potent/painting_machine",
                MekInConstants.rl("block/tier_decoration/potent"),
                Mekanism.rl("block/painting_machine/front"),
                Mekanism.rl("block/painting_machine/front_active"));
        simpleMachine(
                MekInTieredMachines.POTENT_PURIFICATION_CHAMBER, true,
                "block/machine/potent/purification_chamber",
                MekInConstants.rl("block/tier_decoration/potent"),
                Mekanism.rl("block/purification_chamber/front"),
                Mekanism.rl("block/purification_chamber/front_active"));

        simpleMachine(
                MekInTieredMachines.POTENT_SMALL_DIGITAL_ASSEMBLER, true,
                "block/machine/potent/small_digital_assembler",
                MekInConstants.rl("block/tier_decoration/potent"),
                MekUtConstants.rl("block/machine_front/small_digital_assembler"),
                MekUtConstants.rl("block/machine_front_active/small_digital_assembler"));
        simpleMachine(
                MekInTieredMachines.POTENT_THERMAL_EVAPORATION_PLANT, false,
                "block/machine/potent/tep",
                MekInConstants.rl("block/tier_decoration/potent"),
                MekUtConstants.rl("block/machine_front/tep"),
                MekUtConstants.rl("block/machine_front_active/tep"));

        simpleMachine(
                MekInTieredMachines.PRIME_CHEMICAL_CUTTER, true,
                "block/machine/prime/chemical_cutter",
                MekInConstants.rl("block/tier_decoration/prime"),
                MekUtConstants.rl("block/machine_front/chemical_cutter"),
                MekUtConstants.rl("block/machine_front_active/chemical_cutter"));
        simpleMachine(
                MekInTieredMachines.PRIME_CHEMICAL_INJECTION_CHAMBER, true,
                "block/machine/prime/chemical_injection_chamber",
                MekInConstants.rl("block/tier_decoration/prime"),
                Mekanism.rl("block/chemical_injection_chamber/front"),
                Mekanism.rl("block/chemical_injection_chamber/front_active"));
        simpleMachine(
                MekInTieredMachines.PRIME_FISSION_REACTOR, false,
                "block/machine/prime/fission_reactor",
                MekInConstants.rl("block/tier_decoration/prime"),
                MekUtConstants.rl("block/machine_front/fission_reactor"),
                MekUtConstants.rl("block/machine_front_active/fission_reactor"));
        simpleMachine(
                MekInTieredMachines.PRIME_SMALL_DIGITAL_REACTION_CHAMBER, true,
                "block/machine/prime/small_digital_reaction_chamber",
                MekInConstants.rl("block/tier_decoration/prime"),
                MekUtConstants.rl("block/machine_front/small_digital_reaction_chamber"),
                MekUtConstants.rl("block/machine_front_active/small_digital_reaction_chamber"));

        simpleMachine(
                MekInTieredMachines.APEX_CHEMICAL_CRYSTALLIZER, true,
                "block/machine/apex/chemical_crystallizer",
                MekInConstants.rl("block/tier_decoration/apex"),
                MekInConstants.rl("block/machine_front/chemical_crystallizer"),
                MekInConstants.rl("block/machine_front_active/chemical_crystallizer"));
        simpleMachine(
                MekInTieredMachines.APEX_CHEMICAL_DISSOLUTION_CHAMBER, true,
                "block/machine/apex/chemical_dissolution_chamber",
                MekInConstants.rl("block/tier_decoration/apex"),
                MekInConstants.rl("block/machine_front/chemical_dissolution_chamber"),
                MekInConstants.rl("block/machine_front_active/chemical_dissolution_chamber"));
        simpleMachine(
                MekInTieredMachines.APEX_CHEMICAL_WASHER, true,
                "block/machine/apex/chemical_washer",
                MekInConstants.rl("block/tier_decoration/apex"),
                MekInConstants.rl("block/machine_front/chemical_washer"),
                MekInConstants.rl("block/machine_front_active/chemical_washer"));
        simpleMachine(
                MekInTieredMachines.APEX_LAZER_COMPRESS_NUCLEO_SYNTHESIZER, true,
                "block/machine/apex/lazer_compress_nucleo_synthesizer",
                MekInConstants.rl("block/tier_decoration/apex"),
                MekUtConstants.rl("block/machine_front/lazer_compress_nucleo_synthesizer"),
                MekUtConstants.rl("block/machine_front_active/lazer_compress_nucleo_synthesizer"));
        simpleMachine(
                MekInTieredMachines.APEX_SUPERCRITICAL_PHASE_SHIFTER, true,
                "block/machine/apex/sps",
                MekInConstants.rl("block/tier_decoration/apex"),
                MekUtConstants.rl("block/machine_front/sps"),
                MekUtConstants.rl("block/machine_front_active/sps"));

        simpleMachine(
                MekInGen7Machines.GENERATION_7_CHEMICAL_INFUSER, true,
                "block/machine/gen7/chemical_infuser",
                MekInConstants.rl("block/tier_decoration/gen7"),
                MekInConstants.rl("block/machine_front/chemical_infuser"),
                MekInConstants.rl("block/machine_front_active/chemical_infuser"));
        simpleMachine(
                MekInGen7Machines.GENERATION_7_CRUSHER, true,
                "block/machine/gen7/crusher",
                MekInConstants.rl("block/tier_decoration/gen7"),
                Mekanism.rl("block/crusher/front"),
                Mekanism.rl("block/crusher/front_active"));
        simpleMachine(
                MekInGen7Machines.GENERATION_7_ENERGIZED_SMELTER, true,
                "block/machine/gen7/energized_smelter",
                MekInConstants.rl("block/tier_decoration/gen7"),
                Mekanism.rl("block/energized_smelter/front"),
                Mekanism.rl("block/energized_smelter/front_active"));
        simpleMachine(
                MekInGen7Machines.GENERATION_7_ENRICHMENT_CHAMBER, true,
                "block/machine/gen7/enrichment_chamber",
                MekInConstants.rl("block/tier_decoration/gen7"),
                Mekanism.rl("block/enrichment_chamber/front"),
                Mekanism.rl("block/enrichment_chamber/front_active"));
        simpleMachine(
                MekInGen7Machines.GENERATION_7_PRECISION_SAWMILL, true,
                "block/machine/gen7/precision_sawmill",
                MekInConstants.rl("block/tier_decoration/gen7"),
                Mekanism.rl("block/precision_sawmill/front"),
                Mekanism.rl("block/precision_sawmill/front_active"));
        simpleMachine(
                MekInGen7Machines.GENERATION_7_ROTARY_CONDENSENTRATOR, true,
                "block/machine/gen7/rotary_condensentrator",
                MekInConstants.rl("block/tier_decoration/gen7"),
                MekInConstants.rl("block/machine_front/rotary_condensentrator"),
                MekInConstants.rl("block/machine_front_active/rotary_condensentrator"));

        simpleMachine(
                MekInGen7Machines.GENERATION_7_BOILER, false,
                "block/machine/gen7/boiler",
                MekInConstants.rl("block/tier_decoration/gen7"),
                MekUtConstants.rl("block/machine_front/boiler"),
                MekUtConstants.rl("block/machine_front_active/boiler"));
        simpleMachine(
                MekInGen7Machines.GENERATION_7_ELECTROLYTIC_SEPARATOR, true,
                "block/machine/gen7/electrolytic_separator",
                MekInConstants.rl("block/tier_decoration/gen7"),
                MekInConstants.rl("block/machine_front/electrolytic_separator"),
                MekInConstants.rl("block/machine_front_active/electrolytic_separator"));
        simpleMachine(
                MekInGen7Machines.GENERATION_7_ICE_MAKER, true,
                "block/machine/gen7/ice_maker",
                MekInConstants.rl("block/tier_decoration/gen7"),
                MekUtConstants.rl("block/machine_front/ice_maker"),
                MekUtConstants.rl("block/machine_front_active/ice_maker"));
        simpleMachine(
                MekInGen7Machines.GENERATION_7_INDUSTRIAL_TURBINE, true,
                "block/machine/gen7/industrial_turbine",
                MekInConstants.rl("block/tier_decoration/gen7"),
                MekUtConstants.rl("block/machine_front/industrial_turbine"),
                MekUtConstants.rl("block/machine_front_active/industrial_turbine"));
        simpleMachine(
                MekInGen7Machines.GENERATION_7_OSMIUM_COMPRESSOR, true,
                "block/machine/gen7/osmium_compressor",
                MekInConstants.rl("block/tier_decoration/gen7"),
                Mekanism.rl("block/osmium_compressor/front"),
                Mekanism.rl("block/osmium_compressor/front_active"));
        simpleMachine(
                MekInGen7Machines.GENERATION_7_PAINTING_MACHINE, true,
                "block/machine/gen7/painting_machine",
                MekInConstants.rl("block/tier_decoration/gen7"),
                Mekanism.rl("block/painting_machine/front"),
                Mekanism.rl("block/painting_machine/front_active"));
        simpleMachine(
                MekInGen7Machines.GENERATION_7_PURIFICATION_CHAMBER, true,
                "block/machine/gen7/purification_chamber",
                MekInConstants.rl("block/tier_decoration/gen7"),
                Mekanism.rl("block/purification_chamber/front"),
                Mekanism.rl("block/purification_chamber/front_active"));

        simpleMachine(
                MekInGen7Machines.GENERATION_7_SMALL_DIGITAL_ASSEMBLER, true,
                "block/machine/gen7/small_digital_assembler",
                MekInConstants.rl("block/tier_decoration/gen7"),
                MekUtConstants.rl("block/machine_front/small_digital_assembler"),
                MekUtConstants.rl("block/machine_front_active/small_digital_assembler"));
        simpleMachine(
                MekInGen7Machines.GENERATION_7_THERMAL_EVAPORATION_PLANT, false,
                "block/machine/gen7/tep",
                MekInConstants.rl("block/tier_decoration/gen7"),
                MekUtConstants.rl("block/machine_front/tep"),
                MekUtConstants.rl("block/machine_front_active/tep"));

        simpleMachine(
                MekInGen7Machines.GENERATION_7_CHEMICAL_CUTTER, true,
                "block/machine/gen7/chemical_cutter",
                MekInConstants.rl("block/tier_decoration/gen7"),
                MekUtConstants.rl("block/machine_front/chemical_cutter"),
                MekUtConstants.rl("block/machine_front_active/chemical_cutter"));
        simpleMachine(
                MekInGen7Machines.GENERATION_7_CHEMICAL_INJECTION_CHAMBER, true,
                "block/machine/gen7/chemical_injection_chamber",
                MekInConstants.rl("block/tier_decoration/gen7"),
                Mekanism.rl("block/chemical_injection_chamber/front"),
                Mekanism.rl("block/chemical_injection_chamber/front_active"));
        simpleMachine(
                MekInGen7Machines.GENERATION_7_FISSION_REACTOR, false,
                "block/machine/gen7/fission_reactor",
                MekInConstants.rl("block/tier_decoration/gen7"),
                MekUtConstants.rl("block/machine_front/fission_reactor"),
                MekUtConstants.rl("block/machine_front_active/fission_reactor"));
        simpleMachine(
                MekInGen7Machines.GENERATION_7_SMALL_DIGITAL_REACTION_CHAMBER, true,
                "block/machine/gen7/small_digital_reaction_chamber",
                MekInConstants.rl("block/tier_decoration/gen7"),
                MekUtConstants.rl("block/machine_front/small_digital_reaction_chamber"),
                MekUtConstants.rl("block/machine_front_active/small_digital_reaction_chamber"));

        simpleMachine(
                MekInGen7Machines.GENERATION_7_CHEMICAL_CRYSTALLIZER, true,
                "block/machine/gen7/chemical_crystallizer",
                MekInConstants.rl("block/tier_decoration/gen7"),
                MekInConstants.rl("block/machine_front/chemical_crystallizer"),
                MekInConstants.rl("block/machine_front_active/chemical_crystallizer"));
        simpleMachine(
                MekInGen7Machines.GENERATION_7_CHEMICAL_DISSOLUTION_CHAMBER, true,
                "block/machine/gen7/chemical_dissolution_chamber",
                MekInConstants.rl("block/tier_decoration/gen7"),
                MekInConstants.rl("block/machine_front/chemical_dissolution_chamber"),
                MekInConstants.rl("block/machine_front_active/chemical_dissolution_chamber"));
        simpleMachine(
                MekInGen7Machines.GENERATION_7_CHEMICAL_WASHER, true,
                "block/machine/gen7/chemical_washer",
                MekInConstants.rl("block/tier_decoration/gen7"),
                MekInConstants.rl("block/machine_front/chemical_washer"),
                MekInConstants.rl("block/machine_front_active/chemical_washer"));
        simpleMachine(
                MekInGen7Machines.GENERATION_7_LAZER_COMPRESS_NUCLEO_SYNTHESIZER, true,
                "block/machine/gen7/lazer_compress_nucleo_synthesizer",
                MekInConstants.rl("block/tier_decoration/gen7"),
                MekUtConstants.rl("block/machine_front/lazer_compress_nucleo_synthesizer"),
                MekUtConstants.rl("block/machine_front_active/lazer_compress_nucleo_synthesizer"));
        simpleMachine(
                MekInGen7Machines.GENERATION_7_SUPERCRITICAL_PHASE_SHIFTER, true,
                "block/machine/gen7/sps",
                MekInConstants.rl("block/tier_decoration/gen7"),
                MekUtConstants.rl("block/machine_front/sps"),
                MekUtConstants.rl("block/machine_front_active/sps"));

        simpleMachine(MekMMRegistryModule.POTENT_RECYCLER, true,
                "block/machine/potent/recycler",
                MekInConstants.rl("block/tier_decoration/potent"),
                Mekmm.rl("block/recycler/front"),
                Mekmm.rl("block/recycler/front_active"));
        simpleMachine(MekMMRegistryModule.GENERATION_7_RECYCLER, true,
                "block/machine/gen7/recycler",
                MekInConstants.rl("block/tier_decoration/gen7"),
                Mekmm.rl("block/recycler/front"),
                Mekmm.rl("block/recycler/front_active"));
    }

    protected void simpleMachine(MachineRegistryObject<?, ?, ?, ?> registryObject,
            boolean energy,
            String modelLocBase,
            ResourceLocation decorationLoc,
            ResourceLocation frontLoc,
            ResourceLocation activeFrontLoc) {
        simpleMachine(registryObject.getBlock(), energy, modelLocBase, decorationLoc, frontLoc, activeFrontLoc);
    }

    protected void simpleMachine(
            BlockRegistryObject<?, ?> registryObject,
            boolean energy,
            String modelLocBase,
            ResourceLocation decorationLoc,
            ResourceLocation frontLoc,
            ResourceLocation activeFrontLoc) {

        exFileHelper.trackGenerated(activeFrontLoc, TEXTURE);
        exFileHelper.trackGenerated(frontLoc, TEXTURE);
        exFileHelper.trackGenerated(decorationLoc, TEXTURE);

        ModelFile base = new UncheckedModelFile(MekUtConstants.rl(energy
                ? "block/base/machine_base_energy"
                : "block/base/machine_base"));

        ModelFile inactive = models().getBuilder(modelLocBase).parent(base)
                .texture("front", frontLoc)
                .texture("decoration", decorationLoc);

        ModelFile active = models().getBuilder(modelLocBase + "_active").parent(base)
                .texture("front", activeFrontLoc)
                .texture("decoration", decorationLoc);

        getVariantBuilder(registryObject.get())
                .forAllStates(state -> {
                    Direction facing = state.getValue(
                            BlockStateProperties.HORIZONTAL_FACING);

                    boolean lit = ((AttributeStateActive) (Attributes.ACTIVE_LIGHT)).isActive(state);

                    return ConfiguredModel.builder()
                            .modelFile(lit ? active : inactive)
                            .rotationY(((int) facing.toYRot() + 180) % 360)
                            .build();
                });

        simpleBlockItem(
                registryObject.get(),
                inactive);

    }

}
