package com.takenokoshi.mekin.registries;

import java.util.function.LongSupplier;

import com.takenokoshi.mekaddonlib.registration.GuiSizedMachineRegistryObject;
import com.takenokoshi.mekaddonlib.registration.MachineDeferredRegister;
import com.takenokoshi.mekaddonlib.registration.SimpleMachineRegistryObject;
import com.takenokoshi.mekin.blockentity.abs.BEAbstractAET;
import com.takenokoshi.mekin.blockentity.abs.BEMekInChemicalInfuser;
import com.takenokoshi.mekin.blockentity.abs.BEMekInChemicalWasher;
import com.takenokoshi.mekin.blockentity.abs.BEMekInElectrolyticSeparator;
import com.takenokoshi.mekin.blockentity.abs.BEMekInItemStackChemicalToItemStackProgressMachine;
import com.takenokoshi.mekin.blockentity.abs.BEMekInItemStackToItemStackProgressMachine;
import com.takenokoshi.mekin.blockentity.abs.BEMekInRotaryCondensentrator;
import com.takenokoshi.mekin.blockentity.gen7.*;
import com.takenokoshi.mekin.blockentity.x20machine.BEApexChemicalCrystallizer;
import com.takenokoshi.mekin.blockentity.x20machine.BEEnhancedPrecisionSawmill;
import com.takenokoshi.mekin.core.MekInConstants;
import com.takenokoshi.mekin.core.MekInMathUtils;
import com.takenokoshi.mekut.blockentity.abs.BEAbstractCompactBoiler;
import com.takenokoshi.mekut.blockentity.abs.BEAbstractCompactFissionReactor;
import com.takenokoshi.mekut.blockentity.abs.BEAbstractCompactIndustrialTurbine;
import com.takenokoshi.mekut.blockentity.abs.BEAbstractCompactSPS;
import com.takenokoshi.mekut.blockentity.abs.BEAbstractCompactThermalEvaporationPlant;
import com.takenokoshi.mekut.blockentity.abs.BEAbstractEnergizedSmelter;
import com.takenokoshi.mekut.blockentity.interfaces.machine.IBiChemicalToObjectRecipeMachine;
import com.takenokoshi.mekut.blockentity.interfaces.machine.IFluidToObjectMachine;
import com.takenokoshi.mekut.blockentity.interfaces.machine.IItemStackChemicalToItemStackMachine;
import com.takenokoshi.mekut.blockentity.interfaces.machine.IItemStackListFluidChemicalToItemFluidChemicalRecipeMachine;
import com.takenokoshi.mekut.blockentity.interfaces.machine.IItemStackListFluidChemicalToItemRecipeMachine;
import com.takenokoshi.mekut.core.MekUtMathUtils;
import com.takenokoshi.mekut.registries.MekUtMachines;

import mekanism.api.Upgrade;
import mekanism.api.math.MathUtils;
import mekanism.common.MekanismLang;
import mekanism.common.attachments.component.AttachedSideConfig;
import mekanism.common.config.MekanismConfig;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.registries.MekanismSounds;
import mekanism.common.util.ChemicalUtil;
import mekanism.generators.common.registries.GeneratorsSounds;

public class MekInGen7Machines {

    public static final MachineDeferredRegister MACHINES = new MachineDeferredRegister(MekInConstants.MODID);

    public static final LongSupplier ENERGY_STORAGE = () -> Long.MAX_VALUE;

    public static final GuiSizedMachineRegistryObject<BEGen7Boiler> GENERATION_7_BOILER = MACHINES
            .registerGuiSized("generation_7_boiler",
                    BEAbstractCompactBoiler.SIDE_CONFIG,
                    BEAbstractCompactBoiler.getContainerAdder(Long.MAX_VALUE, Long.MAX_VALUE, Long.MAX_VALUE,
                            0x7fffffff)::accept,
                    BEGen7Boiler::new,
                    BEGen7Boiler.class,
                    MekUtMachines.COMPACT_BOILER.descriptionEntry,
                    builder -> builder
                            .withSideConfig(TransmissionType.CHEMICAL, TransmissionType.FLUID, TransmissionType.HEAT)
                            .withSound(MekanismSounds.CHARGEPAD)
                            .withSupportedUpgrades(Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEGen7ChemicalCrystallizer> GENERATION_7_CHEMICAL_CRYSTALLIZER = MACHINES
            .registerSimple("generation_7_chemical_crystallizer",
                    AttachedSideConfig.CRYSTALLIZER,
                    BEApexChemicalCrystallizer.getContainerAdder(Long.MAX_VALUE)::accept,
                    BEGen7ChemicalCrystallizer::new,
                    BEGen7ChemicalCrystallizer.class,
                    MekanismLang.DESCRIPTION_CHEMICAL_CRYSTALLIZER,
                    builder -> builder
                            .withEnergyConfig(
                                    MekInMathUtils.multiplyClamped(MekanismConfig.usage.chemicalCrystallizer, 100),
                                    ENERGY_STORAGE)
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL,
                                    TransmissionType.ENERGY)
                            .withSound(MekanismSounds.CHEMICAL_WASHER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEGen7ChemicalCutter> GENERATION_7_CHEMICAL_CUTTER = MACHINES
            .registerSimple("generation_7_chemical_cutter",
                    AttachedSideConfig.EXTRA_MACHINE,
                    IItemStackChemicalToItemStackMachine.getContainerAdder(Long.MAX_VALUE)::accept,
                    BEGen7ChemicalCutter::new,
                    BEGen7ChemicalCutter.class,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
                            .withEnergyConfig(
                                    MekInMathUtils.multiplyClamped(MekanismConfig.usage.chemicalCrystallizer, 200),
                                    ENERGY_STORAGE)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.CHEMICAL));

    public static final SimpleMachineRegistryObject<BEGen7ChemicalDissolutionChamber> GENERATION_7_CHEMICAL_DISSOLUTION_CHAMBER = MACHINES
            .registerSimple("generation_7_chemical_dissolution_chamber",
                    AttachedSideConfig.DISSOLUTION,
                    BEAbstractAET.getContainerAdder(Long.MAX_VALUE)::accept,
                    BEGen7ChemicalDissolutionChamber::new,
                    BEGen7ChemicalDissolutionChamber.class,
                    MekanismLang.DESCRIPTION_CHEMICAL_DISSOLUTION_CHAMBER,
                    builder -> builder
                            .withEnergyConfig(
                                    MekInMathUtils.multiplyClamped(MekanismConfig.usage.chemicalDissolutionChamber,
                                            100),
                                    ENERGY_STORAGE)
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL,
                                    TransmissionType.ENERGY)
                            .withSound(MekanismSounds.CHEMICAL_DISSOLUTION_CHAMBER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.MUFFLING, Upgrade.CHEMICAL));

    public static final SimpleMachineRegistryObject<BEGen7ChemicalInfuser> GENERATION_7_CHEMICAL_INFUSER = MACHINES
            .registerSimple("generation_7_chemical_infuser",
                    AttachedSideConfig.CHEMICAL_INFUSING,
                    BEMekInChemicalInfuser.getContainerAdder(Long.MAX_VALUE)::accept,
                    BEGen7ChemicalInfuser::new,
                    BEGen7ChemicalInfuser.class,
                    MekanismLang.DESCRIPTION_CHEMICAL_INFUSER,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
                            .withEnergyConfig(
                                    MekanismConfig.usage.chemicalInfuser,
                                    ENERGY_STORAGE)
                            .withSound(MekanismSounds.CHEMICAL_INFUSER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEGen7ChemicalInjectionChamber> GENERATION_7_CHEMICAL_INJECTION_CHAMBER = MACHINES
            .registerSimple("generation_7_chemical_injection_chamber",
                    AttachedSideConfig.ADVANCED_MACHINE_INPUT_ONLY,
                    BEMekInItemStackChemicalToItemStackProgressMachine.getContainerAdder(Long.MAX_VALUE)::accept,
                    BEGen7ChemicalInjectionChamber::new,
                    BEGen7ChemicalInjectionChamber.class,
                    MekanismLang.DESCRIPTION_CHEMICAL_INJECTION_CHAMBER,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
                            .withEnergyConfig(
                                    MekInMathUtils.multiplyClamped(MekanismConfig.usage.chemicalInjectionChamber,
                                            200),
                                    ENERGY_STORAGE)
                            .withSound(MekanismSounds.CHEMICAL_INJECTION_CHAMBER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.CHEMICAL, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEGen7ChemicalWasher> GENERATION_7_CHEMICAL_WASHER = MACHINES
            .registerSimple("generation_7_chemical_washer",
                    AttachedSideConfig.WASHER,
                    BEMekInChemicalWasher.getContainerAdder(Long.MAX_VALUE, 0x7fffffff)::accept,
                    BEGen7ChemicalWasher::new,
                    BEGen7ChemicalWasher.class,
                    MekanismLang.DESCRIPTION_CHEMICAL_WASHER,
                    builder -> builder
                            .withEnergyConfig(
                                    MekanismConfig.usage.chemicalWasher,
                                    ENERGY_STORAGE)
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.CHEMICAL,
                                    TransmissionType.ENERGY)
                            .withSound(MekanismSounds.CHEMICAL_WASHER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEGen7Crusher> GENERATION_7_CRUSHER = MACHINES
            .registerSimple("generation_7_crusher",
                    AttachedSideConfig.ELECTRIC_MACHINE,
                    BEMekInItemStackToItemStackProgressMachine::addContainersToItem,
                    BEGen7Crusher::new,
                    BEGen7Crusher.class,
                    MekanismLang.DESCRIPTION_CRUSHER,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.ENERGY)
                            .withEnergyConfig(
                                    MekInMathUtils.multiplyClamped(MekanismConfig.usage.crusher, 200),
                                    ENERGY_STORAGE)
                            .withSound(MekanismSounds.CRUSHER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEGen7ElectrolyticSeparator> GENERATION_7_ELECTROLYTIC_SEPARATOR = MACHINES
            .registerSimple("generation_7_electrolytic_separator",
                    AttachedSideConfig.SEPARATOR,
                    BEMekInElectrolyticSeparator.getContainerAdder(0x7fffffff, Long.MAX_VALUE)::accept,
                    BEGen7ElectrolyticSeparator::new,
                    BEGen7ElectrolyticSeparator.class,
                    MekanismLang.DESCRIPTION_ELECTROLYTIC_SEPARATOR,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.CHEMICAL,
                                    TransmissionType.ENERGY)
                            .withEnergyConfig(
                                    () -> MathUtils.multiplyClamped(2, ChemicalUtil.hydrogenEnergyDensity()),
                                    ENERGY_STORAGE)
                            .withSound(MekanismSounds.ELECTROLYTIC_SEPARATOR)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEGen7EnergizedSmelter> GENERATION_7_ENERGIZED_SMELTER = MACHINES
            .registerSimple("generation_7_energized_smelter",
                    AttachedSideConfig.CHEMICAL_OUT_MACHINE,
                    BEAbstractEnergizedSmelter::addContainersToItem,
                    BEGen7EnergizedSmelter::new,
                    BEGen7EnergizedSmelter.class,
                    MekUtMachines.TWEAKED_ENERGIZED_SMELTER.descriptionEntry,
                    builder -> builder
                            .withEnergyConfig(
                                    MekInMathUtils.multiplyClamped(MekanismConfig.usage.energizedSmelter, 200),
                                    ENERGY_STORAGE)
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
                            .withSound(MekanismSounds.ENERGIZED_SMELTER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEGen7EnrichmentChamber> GENERATION_7_ENRICHMENT_CHAMBER = MACHINES
            .registerSimple("generation_7_enrichment_chamber",
                    AttachedSideConfig.ELECTRIC_MACHINE,
                    BEMekInItemStackToItemStackProgressMachine::addContainersToItem,
                    BEGen7EnrichmentChamber::new,
                    BEGen7EnrichmentChamber.class,
                    MekanismLang.DESCRIPTION_ENRICHMENT_CHAMBER,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.ENERGY)
                            .withEnergyConfig(
                                    MekInMathUtils.multiplyClamped(MekanismConfig.usage.enrichmentChamber, 200),
                                    ENERGY_STORAGE)
                            .withSound(MekanismSounds.ENRICHMENT_CHAMBER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.MUFFLING));

    public static final GuiSizedMachineRegistryObject<BEGen7FissionReactor> GENERATION_7_FISSION_REACTOR = MACHINES
            .registerGuiSized("generation_7_fission_reactor",
                    BEAbstractCompactFissionReactor.SIDE_CONFIG,
                    item -> BEAbstractCompactFissionReactor.addContainers(item,
                            Long.MAX_VALUE,
                            0x1.0p20 * 1000000.0d,
                            0x7fffffff,
                            Long.MAX_VALUE,
                            Long.MAX_VALUE),
                    BEGen7FissionReactor::new,
                    BEGen7FissionReactor.class,
                    MekUtMachines.COMPACT_FISSION_REACTOR.descriptionEntry,
                    builder -> builder
                            .withSideConfig(TransmissionType.CHEMICAL, TransmissionType.FLUID, TransmissionType.HEAT)
                            .withSound(GeneratorsSounds.FISSION_REACTOR)
                            .withSupportedUpgrades(Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEGen7IceMaker> GENERATION_7_ICE_MAKER = MACHINES
            .registerSimple("generation_7_ice_maker",
                    IFluidToObjectMachine.SIDE_CONFIG_TO_ITEM,
                    IFluidToObjectMachine.getToItemContainerAdder(0x7fffffff)::accept,
                    BEGen7IceMaker::new,
                    BEGen7IceMaker.class,
                    MekUtMachines.ICE_MAKER.descriptionEntry,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.ENERGY)
                            .withEnergyConfig(
                                    MekInMathUtils.multiplyClamped(MekanismConfig.usage.chemicalCrystallizer, 200),
                                    ENERGY_STORAGE)
                            .withSupportedUpgrades(Upgrade.ENERGY));

    public static final SimpleMachineRegistryObject<BEGen7IndustrialTurbine> GENERATION_7_INDUSTRIAL_TURBINE = MACHINES
            .registerSimple("generation_7_industrial_turbine",
                    BEAbstractCompactIndustrialTurbine.SIDE_CONFIG,
                    BEAbstractCompactIndustrialTurbine.getContainerAdder(Long.MAX_VALUE, 0x7fffffff)::accept,
                    BEGen7IndustrialTurbine::new,
                    BEGen7IndustrialTurbine.class,
                    MekUtMachines.COMPACT_INDUSTRIAL_TURBINE.descriptionEntry,
                    builder -> builder
                            .withSideConfig(TransmissionType.CHEMICAL, TransmissionType.ENERGY, TransmissionType.FLUID,
                                    TransmissionType.ITEM)
                            .withSupportedUpgrades(Upgrade.FILTER));

    public static final SimpleMachineRegistryObject<BEGen7LCNS> GENERATION_7_LAZER_COMPRESS_NUCLEO_SYNTHESIZER = MACHINES
            .registerSimple("generation_7_lazer_compress_nucleo_synthesizer",
                    AttachedSideConfig.CHEMICAL_INFUSING,
                    IBiChemicalToObjectRecipeMachine.getToChemicalContainerAdder(Long.MAX_VALUE)::accept,
                    BEGen7LCNS::new,
                    BEGen7LCNS.class,
                    MekUtMachines.LAZER_COMPRESS_NUCLEO_SYNTHESIZER.descriptionEntry,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
                            .withEnergyConfig(
                                    MekanismConfig.usage.antiprotonicNucleosynthesizer,
                                    ENERGY_STORAGE)
                            .withSound(MekanismSounds.ANTIPROTONIC_NUCLEOSYNTHESIZER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEGen7OsmiumCompressor> GENERATION_7_OSMIUM_COMPRESSOR = MACHINES
            .registerSimple("generation_7_osmium_compressor",
                    AttachedSideConfig.ADVANCED_MACHINE_INPUT_ONLY,
                    BEMekInItemStackChemicalToItemStackProgressMachine.getContainerAdder(Long.MAX_VALUE)::accept,
                    BEGen7OsmiumCompressor::new,
                    BEGen7OsmiumCompressor.class,
                    MekanismLang.DESCRIPTION_OSMIUM_COMPRESSOR,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
                            .withEnergyConfig(
                                    MekInMathUtils.multiplyClamped(MekanismConfig.usage.osmiumCompressor, 200),
                                    ENERGY_STORAGE)
                            .withSound(MekanismSounds.OSMIUM_COMPRESSOR)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEGen7PaintingMachine> GENERATION_7_PAINTING_MACHINE = MACHINES
            .registerSimple("generation_7_painting_machine",
                    AttachedSideConfig.ADVANCED_MACHINE_INPUT_ONLY,
                    BEMekInItemStackChemicalToItemStackProgressMachine.getContainerAdder(Long.MAX_VALUE)::accept,
                    BEGen7PaintingMachine::new,
                    BEGen7PaintingMachine.class,
                    MekanismLang.DESCRIPTION_PAINTING_MACHINE,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
                            .withEnergyConfig(
                                    MekInMathUtils.multiplyClamped(MekanismConfig.usage.paintingMachine, 200),
                                    ENERGY_STORAGE)
                            .withSound(MekanismSounds.PAINTING_MACHINE)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEGen7PrecisionSawmill> GENERATION_7_PRECISION_SAWMILL = MACHINES
            .registerSimple("generation_7_precision_sawmill",
                    AttachedSideConfig.ELECTRIC_MACHINE,
                    BEEnhancedPrecisionSawmill::addContainersToItem,
                    BEGen7PrecisionSawmill::new,
                    BEGen7PrecisionSawmill.class,
                    MekanismLang.DESCRIPTION_PRECISION_SAWMILL,
                    builder -> builder
                            .withSound(MekanismSounds.PRECISION_SAWMILL)
                            .withEnergyConfig(
                                    MekInMathUtils.multiplyClamped(MekanismConfig.usage.precisionSawmill, 200),
                                    ENERGY_STORAGE)
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.ENERGY)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEGen7PurificationChamber> GENERATION_7_PURIFICATION_CHAMBER = MACHINES
            .registerSimple("generation_7_purification_chamber",
                    AttachedSideConfig.ADVANCED_MACHINE_INPUT_ONLY,
                    BEMekInItemStackChemicalToItemStackProgressMachine.getContainerAdder(Long.MAX_VALUE)::accept,
                    BEGen7PurificationChamber::new,
                    BEGen7PurificationChamber.class,
                    MekanismLang.DESCRIPTION_PURIFICATION_CHAMBER,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
                            .withEnergyConfig(
                                    MekInMathUtils.multiplyClamped(MekanismConfig.usage.purificationChamber, 200),
                                    ENERGY_STORAGE)
                            .withSound(MekanismSounds.PURIFICATION_CHAMBER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.CHEMICAL, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEGen7RotaryCondensentrator> GENERATION_7_ROTARY_CONDENSENTRATOR = MACHINES
            .registerSimple("generation_7_rotary_condensentrator",
                    AttachedSideConfig.ROTARY,
                    BEMekInRotaryCondensentrator.getContainerAdder(Long.MAX_VALUE, 0x7fffffff)::accept,
                    BEGen7RotaryCondensentrator::new,
                    BEGen7RotaryCondensentrator.class,
                    MekanismLang.DESCRIPTION_ROTARY_CONDENSENTRATOR,
                    builder -> builder
                            .withSound(MekanismSounds.ROTARY_CONDENSENTRATOR)
                            .withEnergyConfig(
                                    MekanismConfig.usage.rotaryCondensentrator,
                                    ENERGY_STORAGE)
                            .withSideConfig(TransmissionType.CHEMICAL, TransmissionType.FLUID, TransmissionType.ITEM,
                                    TransmissionType.ENERGY)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.MUFFLING));

    public static final GuiSizedMachineRegistryObject<BEGen7SmallDigitalAssembler> GENERATION_7_SMALL_DIGITAL_ASSEMBLER = MACHINES
            .registerGuiSized("generation_7_small_digital_assembler",
                    IItemStackListFluidChemicalToItemRecipeMachine.SIDE_CONFIG,
                    IItemStackListFluidChemicalToItemRecipeMachine::addContainersToItem,
                    BEGen7SmallDigitalAssembler::new,
                    BEGen7SmallDigitalAssembler.class,
                    MekUtMachines.SMALL_DIGITAL_ASSEMBLER.descriptionEntry,
                    builder -> builder
                            .withEnergyConfig(
                                    MekInMathUtils.multiplyClamped(MekanismConfig.usage.formulaicAssemblicator, 100),
                                    ENERGY_STORAGE)
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.CHEMICAL,
                                    TransmissionType.ENERGY)
                            .withSound(MekanismSounds.CHEMICAL_CRYSTALLIZER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.MUFFLING));

    public static final GuiSizedMachineRegistryObject<BEGen7SmallDigitalReactionChamber> GENERATION_7_SMALL_DIGITAL_REACTION_CHAMBER = MACHINES
            .registerGuiSized("generation_7_small_digital_reaction_chamber",
                    IItemStackListFluidChemicalToItemFluidChemicalRecipeMachine.SIDE_CONFIG,
                    IItemStackListFluidChemicalToItemFluidChemicalRecipeMachine::addContainersToItem,
                    BEGen7SmallDigitalReactionChamber::new,
                    BEGen7SmallDigitalReactionChamber.class,
                    MekUtMachines.SMALL_DIGITAL_REACTION_CHAMBER.descriptionEntry,
                    builder -> builder
                            .withEnergyConfig(
                                    MekInMathUtils.multiplyClamped(MekanismConfig.usage.pressurizedReactionBase, 100),
                                    ENERGY_STORAGE)
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.CHEMICAL,
                                    TransmissionType.ENERGY)
                            .withSound(MekanismSounds.PRESSURIZED_REACTION_CHAMBER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEGen7SPS> GENERATION_7_SUPERCRITICAL_PHASE_SHIFTER = MACHINES
            .registerSimple("generation_7_supercritical_phase_shifter",
                    AttachedSideConfig.CENTRIFUGE,
                    BEAbstractCompactSPS.getContainerAdder(Long.MAX_VALUE)::accept,
                    BEGen7SPS::new,
                    BEGen7SPS.class,
                    MekUtMachines.COMPACT_SUPERCRITICAL_PHASE_SHIFTER.descriptionEntry,
                    builder -> builder
                            .withSideConfig(TransmissionType.CHEMICAL, TransmissionType.ENERGY)
                            .withEnergyConfig(
                                    MekUtMathUtils.getMultiplied(
                                            MekanismConfig.general.spsEnergyPerInput,
                                            MekanismConfig.general.spsInputPerAntimatter),
                                    ENERGY_STORAGE)
                            .withSound(MekanismSounds.SPS)
                            .withSupportedUpgrades(Upgrade.MUFFLING));

    public static final GuiSizedMachineRegistryObject<BEGen7TEP> GENERATION_7_THERMAL_EVAPORATION_PLANT = MACHINES
            .registerGuiSized("generation_7_thermal_evaporation_plant",
                    BEAbstractCompactThermalEvaporationPlant.SIDE_CONFIG,
                    BEAbstractCompactThermalEvaporationPlant.getContainerAdder(0x7fffffff)::accept,
                    BEGen7TEP::new,
                    BEGen7TEP.class,
                    MekUtMachines.COMPACT_THERMAL_EVAPOLATION_PLANT.descriptionEntry,
                    builder -> builder
                            .withSideConfig(TransmissionType.FLUID, TransmissionType.ITEM, TransmissionType.HEAT)
                            .withSupportedUpgrades(Upgrade.MUFFLING));

}
