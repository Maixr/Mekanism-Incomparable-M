package com.takenokoshi.mekin.registries;

import com.jerry.mekextras.api.ExtraUpgrade;
import com.takenokoshi.mekaddonlib.registration.GuiSizedMachineRegistryObject;
import com.takenokoshi.mekaddonlib.registration.MachineDeferredRegister;
import com.takenokoshi.mekaddonlib.registration.SimpleMachineRegistryObject;
import com.takenokoshi.mekin.blockentity.abs.BEAbstractAET;
import com.takenokoshi.mekin.blockentity.abs.BEAbstractChemicalCrystallizer;
import com.takenokoshi.mekin.blockentity.abs.BEAbstractChemicalInfuser;
import com.takenokoshi.mekin.blockentity.abs.BEAbstractChemicalWasher;
import com.takenokoshi.mekin.blockentity.abs.BEAbstractElectrolyticSeparator;
import com.takenokoshi.mekin.blockentity.abs.BEAbstractItemStackChemicalToItemStackMachine;
import com.takenokoshi.mekin.blockentity.abs.BEAbstractItemStackToItemStackMachine;
import com.takenokoshi.mekin.blockentity.abs.BEAbstractPrecisionSawmill;
import com.takenokoshi.mekin.blockentity.abs.BEAbstractRotaryCondensentrator;
import com.takenokoshi.mekin.blockentity.x20machine.*;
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

public class MekInx20Machines {

    public static final MachineDeferredRegister MACHINES = new MachineDeferredRegister(MekInConstants.MODID);

    public static final SimpleMachineRegistryObject<BEEnhancedChemicalInfuser> ENHANCED_CHEMICAL_INFUSER = MACHINES
            .registerSimple("enhanced_chemical_infuser",
                    AttachedSideConfig.CHEMICAL_INFUSING,
                    BEAbstractChemicalInfuser.getContainerAdder(4_000_000L)::accept,
                    BEEnhancedChemicalInfuser::new,
                    BEEnhancedChemicalInfuser.class,
                    MekanismLang.DESCRIPTION_CHEMICAL_INFUSER,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
                            .withEnergyConfig(
                                    MekanismConfig.usage.chemicalInfuser,
                                    MekInMathUtils.multiplyClamped(MekanismConfig.storage.chemicalInfuser, 20))
                            .withSound(MekanismSounds.CHEMICAL_INFUSER)
                            .withSupportedUpgrades(Upgrade.SPEED, Upgrade.ENERGY,
                                    Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEEnhancedCrusher> ENHANCED_CRUSHER = MACHINES
            .registerSimple("enhanced_crusher",
                    AttachedSideConfig.ELECTRIC_MACHINE,
                    BEAbstractItemStackToItemStackMachine::addContainersToItem,
                    BEEnhancedCrusher::new,
                    BEEnhancedCrusher.class,
                    MekanismLang.DESCRIPTION_CRUSHER,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.ENERGY)
                            .withEnergyConfig(MekanismConfig.usage.crusher,
                                    MekInMathUtils.multiplyClamped(MekanismConfig.storage.crusher, 20))
                            .withSound(MekanismSounds.CRUSHER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.SPEED, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEEnhancedEnergizedSmelter> ENHANCED_ENERIZED_SMELTER = MACHINES
            .registerSimple("enhanced_energized_smelter",
                    AttachedSideConfig.CHEMICAL_OUT_MACHINE,
                    BEAbstractEnergizedSmelter::addContainersToItem,
                    BEEnhancedEnergizedSmelter::new,
                    BEEnhancedEnergizedSmelter.class,
                    MekUtMachines.TWEAKED_ENERGIZED_SMELTER.descriptionEntry,
                    builder -> builder
                            .withEnergyConfig(
                                    MekanismConfig.usage.energizedSmelter,
                                    MekInMathUtils.multiplyClamped(MekanismConfig.storage.energizedSmelter, 20))
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
                            .withSound(MekanismSounds.ENERGIZED_SMELTER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.SPEED, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEEnhancedEnrichmentChamber> ENHANCED_ENRICHMENT_CHAMBER = MACHINES
            .registerSimple("enhanced_enrichment_chamber",
                    AttachedSideConfig.ELECTRIC_MACHINE,
                    BEAbstractItemStackToItemStackMachine::addContainersToItem,
                    BEEnhancedEnrichmentChamber::new,
                    BEEnhancedEnrichmentChamber.class,
                    MekanismLang.DESCRIPTION_ENRICHMENT_CHAMBER,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.ENERGY)
                            .withEnergyConfig(MekanismConfig.usage.enrichmentChamber,
                                    MekInMathUtils.multiplyClamped(MekanismConfig.storage.enrichmentChamber, 20))
                            .withSound(MekanismSounds.ENRICHMENT_CHAMBER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.SPEED, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEEnhancedPrecisionSawmill> ENHANCED_PRECISION_SAWMILL = MACHINES
            .registerSimple("enhanced_precision_sawmill",
                    AttachedSideConfig.ELECTRIC_MACHINE,
                    BEAbstractPrecisionSawmill::addContainersToItem,
                    BEEnhancedPrecisionSawmill::new,
                    BEEnhancedPrecisionSawmill.class,
                    MekanismLang.DESCRIPTION_PRECISION_SAWMILL,
                    builder -> builder
                            .withSound(MekanismSounds.PRECISION_SAWMILL)
                            .withEnergyConfig(MekanismConfig.usage.precisionSawmill,
                                    MekInMathUtils.multiplyClamped(MekanismConfig.storage.precisionSawmill, 20))
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.ENERGY)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.SPEED, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEEnhancedRotaryCondensentrator> ENHANCED_ROTARY_CONDENSENTRATOR = MACHINES
            .registerSimple("enhanced_rotary_condensentrator",
                    AttachedSideConfig.ROTARY,
                    BEAbstractRotaryCondensentrator.getContainerAdder(200_000L, 200_000)::accept,
                    BEEnhancedRotaryCondensentrator::new,
                    BEEnhancedRotaryCondensentrator.class,
                    MekanismLang.DESCRIPTION_ROTARY_CONDENSENTRATOR,
                    builder -> builder
                            .withSound(MekanismSounds.ROTARY_CONDENSENTRATOR)
                            .withEnergyConfig(
                                    MekanismConfig.usage.rotaryCondensentrator,
                                    MekInMathUtils.multiplyClamped(MekanismConfig.storage.rotaryCondensentrator, 20))
                            .withSideConfig(TransmissionType.CHEMICAL, TransmissionType.FLUID, TransmissionType.ITEM,
                                    TransmissionType.ENERGY)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.SPEED, Upgrade.MUFFLING));

    public static final GuiSizedMachineRegistryObject<BEPotentBoiler> POTENT_BOILER = MACHINES
            .registerGuiSized("potent_boiler",
                    BEAbstractCompactBoiler.SIDE_CONFIG,
                    BEAbstractCompactBoiler.getContainerAdder(19_251_200_000L, 5_184_000_000L, 8_294_400_000L,
                            123_200_000)::accept,
                    BEPotentBoiler::new,
                    BEPotentBoiler.class,
                    MekUtMachines.COMPACT_BOILER.descriptionEntry,
                    builder -> builder
                            .withSideConfig(TransmissionType.CHEMICAL, TransmissionType.FLUID, TransmissionType.HEAT)
                            .withSound(MekanismSounds.CHARGEPAD)
                            .withSupportedUpgrades(Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEPotentElectrolyticSeparator> POTENT_ELECTROLYTIC_SEPARATOR = MACHINES
            .registerSimple("potent_electrolytic_separator",
                    AttachedSideConfig.SEPARATOR,
                    BEAbstractElectrolyticSeparator.getContainerAdder(480_000, 480_000L)::accept,
                    BEPotentElectrolyticSeparator::new,
                    BEPotentElectrolyticSeparator.class,
                    MekanismLang.DESCRIPTION_ELECTROLYTIC_SEPARATOR,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.CHEMICAL,
                                    TransmissionType.ENERGY)
                            .withEnergyConfig(
                                    () -> MathUtils.multiplyClamped(2, ChemicalUtil.hydrogenEnergyDensity()),
                                    MekInMathUtils.multiplyClamped(MekanismConfig.storage.electrolyticSeparator, 20))
                            .withSound(MekanismSounds.ELECTROLYTIC_SEPARATOR)
                            .withSupportedUpgrades(Upgrade.SPEED, Upgrade.ENERGY, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEPotentIceMaker> POTENT_ICE_MAKER = MACHINES
            .registerSimple("potent_ice_maker",
                    IFluidToObjectMachine.SIDE_CONFIG_TO_ITEM,
                    IFluidToObjectMachine.getToItemContainerAdder(200_000)::accept,
                    BEPotentIceMaker::new,
                    BEPotentIceMaker.class,
                    MekUtMachines.ICE_MAKER.descriptionEntry,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.ENERGY)
                            .withEnergyConfig(
                                    MekanismConfig.usage.chemicalCrystallizer,
                                    MekInMathUtils.multiplyClamped(MekanismConfig.storage.chemicalCrystallizer, 20))
                            .withSupportedUpgrades(Upgrade.SPEED, Upgrade.ENERGY));

    public static final SimpleMachineRegistryObject<BEPotentIndustrialTurbine> POTENT_INDUSTRIAL_TURBINE = MACHINES
            .registerSimple("potent_industrial_turbine",
                    BEAbstractCompactIndustrialTurbine.SIDE_CONFIG,
                    BEAbstractCompactIndustrialTurbine.getContainerAdder(4_808_960_000L, 259_840_000)::accept,
                    BEPotentIndustrialTurbine::new,
                    BEPotentIndustrialTurbine.class,
                    MekUtMachines.COMPACT_INDUSTRIAL_TURBINE.descriptionEntry,
                    builder -> builder
                            .withSideConfig(TransmissionType.CHEMICAL, TransmissionType.ENERGY, TransmissionType.FLUID,
                                    TransmissionType.ITEM)
                            .withSupportedUpgrades(Upgrade.FILTER));

    public static final SimpleMachineRegistryObject<BEPotentOsmiumCompressor> POTENT_OSMIUM_COMPRESSOR = MACHINES
            .registerSimple("potent_osmium_compressor",
                    AttachedSideConfig.ADVANCED_MACHINE_INPUT_ONLY,
                    BEAbstractItemStackChemicalToItemStackMachine.getContainerAdder(40000L)::accept,
                    BEPotentOsmiumCompressor::new,
                    BEPotentOsmiumCompressor.class,
                    MekanismLang.DESCRIPTION_OSMIUM_COMPRESSOR,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
                            .withEnergyConfig(MekanismConfig.usage.osmiumCompressor,
                                    MekInMathUtils.multiplyClamped(MekanismConfig.storage.osmiumCompressor, 20))
                            .withSound(MekanismSounds.OSMIUM_COMPRESSOR)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.SPEED, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEPotentPaintingMachine> POTENT_PAINTING_MACHINE = MACHINES
            .registerSimple("potent_painting_machine",
                    AttachedSideConfig.ADVANCED_MACHINE_INPUT_ONLY,
                    BEAbstractItemStackChemicalToItemStackMachine.getContainerAdder(3000000L)::accept,
                    BEPotentPaintingMachine::new,
                    BEPotentPaintingMachine.class,
                    MekanismLang.DESCRIPTION_PAINTING_MACHINE,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
                            .withEnergyConfig(MekanismConfig.usage.paintingMachine,
                                    MekInMathUtils.multiplyClamped(MekanismConfig.storage.paintingMachine, 20))
                            .withSound(MekanismSounds.PAINTING_MACHINE)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.SPEED, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEPotentPurificationChamber> POTENT_PURIFICATION_CHAMBER = MACHINES
            .registerSimple("potent_purification_chamber",
                    AttachedSideConfig.ADVANCED_MACHINE_INPUT_ONLY,
                    BEAbstractItemStackChemicalToItemStackMachine.getContainerAdder(40000L)::accept,
                    BEPotentPurificationChamber::new,
                    BEPotentPurificationChamber.class,
                    MekanismLang.DESCRIPTION_PURIFICATION_CHAMBER,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
                            .withEnergyConfig(MekanismConfig.usage.purificationChamber,
                                    MekInMathUtils.multiplyClamped(MekanismConfig.storage.purificationChamber, 20))
                            .withSound(MekanismSounds.PURIFICATION_CHAMBER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.SPEED, Upgrade.CHEMICAL, Upgrade.MUFFLING));

    public static final GuiSizedMachineRegistryObject<BEPotentSmallDigitalAssembler> POTENT_SMALL_DIGITAL_ASSEMBLER = MACHINES
            .registerGuiSized("potent_small_digital_assembler",
                    IItemStackListFluidChemicalToItemRecipeMachine.SIDE_CONFIG,
                    IItemStackListFluidChemicalToItemRecipeMachine::addContainersToItem,
                    BEPotentSmallDigitalAssembler::new,
                    BEPotentSmallDigitalAssembler.class,
                    MekUtMachines.SMALL_DIGITAL_ASSEMBLER.descriptionEntry,
                    builder -> builder
                            .withEnergyConfig(
                                    MekanismConfig.usage.formulaicAssemblicator,
                                    MekInMathUtils.multiplyClamped(MekanismConfig.storage.formulaicAssemblicator, 20))
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.CHEMICAL,
                                    TransmissionType.ENERGY)
                            .withSound(MekanismSounds.CHEMICAL_CRYSTALLIZER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.SPEED, Upgrade.MUFFLING));

    public static final GuiSizedMachineRegistryObject<BEPotentTEP> POTENT_THERMAL_EVAPORATION_PLANT = MACHINES
            .registerGuiSized("potent_thermal_evaporation_plant",
                    BEAbstractCompactThermalEvaporationPlant.SIDE_CONFIG,
                    BEAbstractCompactThermalEvaporationPlant.getContainerAdder(100_000_000)::accept,
                    BEPotentTEP::new,
                    BEPotentTEP.class,
                    MekUtMachines.COMPACT_THERMAL_EVAPOLATION_PLANT.descriptionEntry,
                    builder -> builder
                            .withSideConfig(TransmissionType.FLUID, TransmissionType.ITEM, TransmissionType.HEAT)
                            .withSupportedUpgrades(Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEPrimeChemicalCutter> PRIME_CHEMICAL_CUTTER = MACHINES
            .registerSimple("prime_chemical_cutter",
                    AttachedSideConfig.EXTRA_MACHINE,
                    IItemStackChemicalToItemStackMachine.getContainerAdder(4_000_000L)::accept,
                    BEPrimeChemicalCutter::new,
                    BEPrimeChemicalCutter.class,
                    MekUtMachines.CHEMICAL_CUTTER.descriptionEntry,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
                            .withEnergyConfig(
                                    MekanismConfig.usage.chemicalCrystallizer,
                                    MekInMathUtils.multiplyClamped(MekanismConfig.storage.chemicalCrystallizer, 20))
                            .withSupportedUpgrades(Upgrade.SPEED, Upgrade.ENERGY, Upgrade.CHEMICAL));

    public static final SimpleMachineRegistryObject<BEPrimeChemicalInjectionChamber> PRIME_CHEMICAL_INJECTION_CHAMBER = MACHINES
            .registerSimple("prime_chemical_injection_chamber",
                    AttachedSideConfig.ADVANCED_MACHINE_INPUT_ONLY,
                    BEAbstractItemStackChemicalToItemStackMachine.getContainerAdder(40000L)::accept,
                    BEPrimeChemicalInjectionChamber::new,
                    BEPrimeChemicalInjectionChamber.class,
                    MekanismLang.DESCRIPTION_CHEMICAL_INJECTION_CHAMBER,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
                            .withEnergyConfig(MekanismConfig.usage.chemicalInjectionChamber,
                                    MekInMathUtils.multiplyClamped(MekanismConfig.storage.chemicalInjectionChamber, 20))
                            .withSound(MekanismSounds.CHEMICAL_INJECTION_CHAMBER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.SPEED, Upgrade.CHEMICAL, Upgrade.MUFFLING));

    public static final GuiSizedMachineRegistryObject<BEPrimeFissionReactor> PRIME_FISSION_REACTOR = MACHINES
            .registerGuiSized("prime_fission_reactor",
                    BEAbstractCompactFissionReactor.SIDE_CONFIG,
                    item -> BEAbstractCompactFissionReactor.addContainers(item,
                            307_200_000L,
                            34_720_000.0d,
                            0x7fffffff,
                            11_664_000_000L,
                            116_640_000_000L),
                    BEPrimeFissionReactor::new,
                    BEPrimeFissionReactor.class,
                    MekUtMachines.COMPACT_FISSION_REACTOR.descriptionEntry,
                    builder -> builder
                            .withSideConfig(TransmissionType.CHEMICAL, TransmissionType.FLUID, TransmissionType.HEAT)
                            .withSound(GeneratorsSounds.FISSION_REACTOR)
                            .withSupportedUpgrades(Upgrade.MUFFLING));

    public static final GuiSizedMachineRegistryObject<BEPrimeSmallDigitalReactionChamber> PRIME_SMALL_DIGITAL_REACTION_CAHMBER = MACHINES
            .registerGuiSized("prime_small_digital_reaction_chamber",
                    IItemStackListFluidChemicalToItemFluidChemicalRecipeMachine.SIDE_CONFIG,
                    IItemStackListFluidChemicalToItemFluidChemicalRecipeMachine::addContainersToItem,
                    BEPrimeSmallDigitalReactionChamber::new,
                    BEPrimeSmallDigitalReactionChamber.class,
                    MekUtMachines.SMALL_DIGITAL_REACTION_CHAMBER.descriptionEntry,
                    builder -> builder
                            .withEnergyConfig(
                                    MekanismConfig.usage.pressurizedReactionBase,
                                    MekInMathUtils.multiplyClamped(MekanismConfig.storage.chemicalCrystallizer, 20))
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.CHEMICAL,
                                    TransmissionType.ENERGY)
                            .withSound(MekanismSounds.PRESSURIZED_REACTION_CHAMBER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.SPEED, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEApexChemicalCrystallizer> APEX_CHEMICAL_CRYSTALLIZER = MACHINES
            .registerSimple("apex_chemical_crystallizer",
                    AttachedSideConfig.CRYSTALLIZER,
                    BEAbstractChemicalCrystallizer.getContainerAdder(4_000_000L)::accept,
                    BEApexChemicalCrystallizer::new,
                    BEApexChemicalCrystallizer.class,
                    MekanismLang.DESCRIPTION_CHEMICAL_CRYSTALLIZER,
                    builder -> builder
                            .withEnergyConfig(
                                    MekanismConfig.usage.chemicalCrystallizer,
                                    MekInMathUtils.multiplyClamped(MekanismConfig.storage.chemicalCrystallizer, 40))
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL,
                                    TransmissionType.ENERGY)
                            .withSound(MekanismSounds.CHEMICAL_WASHER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.SPEED, Upgrade.MUFFLING,
                                    ExtraUpgrade.STACK));

    public static final SimpleMachineRegistryObject<BEApexChemicalDissolutionChamber> APEX_CHEMICAL_DISSOLUTION_CHAMBER = MACHINES
            .registerSimple("apex_chemical_dissolution_chamber",
                    AttachedSideConfig.DISSOLUTION,
                    BEAbstractAET.getContainerAdder(4_000_000L)::accept,
                    BEApexChemicalDissolutionChamber::new,
                    BEApexChemicalDissolutionChamber.class,
                    MekanismLang.DESCRIPTION_CHEMICAL_DISSOLUTION_CHAMBER,
                    builder -> builder
                            .withEnergyConfig(
                                    MekanismConfig.usage.chemicalDissolutionChamber,
                                    MekInMathUtils.multiplyClamped(MekanismConfig.storage.chemicalDissolutionChamber,
                                            40))
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL,
                                    TransmissionType.ENERGY)
                            .withSound(MekanismSounds.CHEMICAL_DISSOLUTION_CHAMBER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.SPEED, Upgrade.MUFFLING, Upgrade.CHEMICAL,
                                    ExtraUpgrade.STACK));

    public static final SimpleMachineRegistryObject<BEApexChemicalWasher> APEX_CHEMICAL_WASHER = MACHINES
            .registerSimple("apex_chemical_washer",
                    AttachedSideConfig.WASHER,
                    BEAbstractChemicalWasher.getContainerAdder(4_000_000L, 400_000)::accept,
                    BEApexChemicalWasher::new,
                    BEApexChemicalWasher.class,
                    MekanismLang.DESCRIPTION_CHEMICAL_WASHER,
                    builder -> builder
                            .withEnergyConfig(
                                    MekanismConfig.usage.chemicalWasher,
                                    MekInMathUtils.multiplyClamped(MekanismConfig.storage.chemicalWasher, 40))
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.CHEMICAL,
                                    TransmissionType.ENERGY)
                            .withSound(MekanismSounds.CHEMICAL_WASHER)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.SPEED, Upgrade.MUFFLING,
                                    ExtraUpgrade.STACK));

    public static final SimpleMachineRegistryObject<BEApexLCNS> APEX_LAZER_COMPRESS_NUCLEO_SYNTHESIZER = MACHINES
            .registerSimple("apex_lazer_compress_nucleo_synthesizer",
                    AttachedSideConfig.CHEMICAL_INFUSING,
                    IBiChemicalToObjectRecipeMachine.getToChemicalContainerAdder(8_000_000_000L)::accept,
                    BEApexLCNS::new,
                    BEApexLCNS.class,
                    MekUtMachines.LAZER_COMPRESS_NUCLEO_SYNTHESIZER.descriptionEntry,
                    builder -> builder
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
                            .withEnergyConfig(
                                    MekanismConfig.usage.antiprotonicNucleosynthesizer,
                                    MekInMathUtils.multiplyClamped(MekanismConfig.storage.antiprotonicNucleosynthesizer,
                                            40))
                            .withSound(MekanismSounds.ANTIPROTONIC_NUCLEOSYNTHESIZER)
                            .withSupportedUpgrades(Upgrade.SPEED, Upgrade.ENERGY, Upgrade.MUFFLING,
                                    ExtraUpgrade.STACK));

    public static final SimpleMachineRegistryObject<BEApexSPS> APEX_SUPERCRITICAL_PHASE_SHIFTER = MACHINES
            .registerSimple("apex_supercritical_phase_shifter",
                    AttachedSideConfig.CENTRIFUGE,
                    BEAbstractCompactSPS.getContainerAdder(800_000)::accept,
                    BEApexSPS::new,
                    BEApexSPS.class,
                    MekUtMachines.COMPACT_SUPERCRITICAL_PHASE_SHIFTER.descriptionEntry,
                    builder -> builder
                            .withSideConfig(TransmissionType.CHEMICAL, TransmissionType.ENERGY)
                            .withEnergyConfig(
                                    MekUtMathUtils.getMultiplied(
                                            MekanismConfig.general.spsEnergyPerInput,
                                            MekanismConfig.general.spsInputPerAntimatter),
                                    MekInMathUtils.multiplyClamped(
                                            MekUtMathUtils.getMultiplied(
                                                    MekanismConfig.general.spsEnergyPerInput,
                                                    MekanismConfig.general.spsInputPerAntimatter,
                                                    MekanismConfig.general.spsOutputTankCapacity),
                                            40))
                            .withSound(MekanismSounds.SPS)
                            .withSupportedUpgrades(Upgrade.MUFFLING));
}
