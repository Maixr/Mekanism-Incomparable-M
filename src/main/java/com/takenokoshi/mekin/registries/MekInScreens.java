package com.takenokoshi.mekin.registries;

import com.takenokoshi.mekaddonlib.registration.MachineRegistryObject;
import com.takenokoshi.mekin.blockentity.abs.BEAbstractTEPS;
import com.takenokoshi.mekin.blockentity.gen7.*;
import com.takenokoshi.mekin.blockentity.machine.*;
import com.takenokoshi.mekin.blockentity.tiered.*;
import com.takenokoshi.mekin.gui.machine.*;
import com.takenokoshi.mekut.gui.machine.*;

import mekanism.client.ClientRegistrationUtil;
import mekanism.common.inventory.container.tile.MekanismTileContainer;
import mekanism.common.tile.base.TileEntityMekanism;
import net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

public class MekInScreens {
    public static void registerScreens(RegisterMenuScreensEvent event) {

        registerMachineGui(event, MekInMachines.ANTINEUTRONIC_EXISTENCE_TRANSMUTATOR, GuiAET<BlockEntityAET>::new);
        registerMachineGui(event, MekInMachines.CHEMICAL_EXTRACTOR, GuiChemicalExtractor<BEChemicalExtractor>::new);
        registerMachineGui(event, MekInMachines.CHEMICAL_LEACHING_CHAMBER,
                GuiChemicalLeachingChamber<BEChemicalLeachingChamber>::new);
        registerMachineGui(event, MekInMachines.CHEMICAL_REFINER, GuiChemicalCutter<BEChemicalRefiner>::new);
        registerMachineGui(event, MekInMachines.FLUX_CONDENSER, GuiFluxCondenser::new);
        registerMachineGui(event, MekInMachines.METEOR_COLLECTOR, GuiMeteorCollector::new);
        registerMachineGui(event, MekInMachines.ADVANCED_METEOR_COLLECTOR, GuiMeteorCollector::new);
        registerMachineGui(event, MekInMachines.TEPS, GuiCompactAPT<BEAbstractTEPS>::new);

        registerMachineGui(event, MekInTieredMachines.POTENT_BOILER,
                GuiCompactBoiler<BEPotentBoiler>::new);
        registerMachineGui(event, MekInTieredMachines.PRIME_CHEMICAL_CUTTER,
                GuiChemicalCutter<BEPrimeChemicalCutter>::new);
        registerMachineGui(event, MekInTieredMachines.ENHANCED_CHEMICAL_INFUSER,
                GuiMekInChemicalInfuser<BEEnhancedChemicalInfuser>::new);
        registerMachineGui(event, MekInTieredMachines.PRIME_CHEMICAL_INJECTION_CHAMBER,
                GuiChemicalCutter<BEPrimeChemicalInjectionChamber>::new);
        registerMachineGui(event, MekInTieredMachines.ENHANCED_CRUSHER,
                GuiMekInItemStackToItemStackMachine<BEEnhancedCrusher>::new);
        registerMachineGui(event, MekInTieredMachines.POTENT_ELECTROLYTIC_SEPARATOR,
                GuiMekInElectrolyticSeparator<BEPotentElectrolyticSeparator>::new);
        registerMachineGui(event, MekInTieredMachines.ENHANCED_ENERGIZED_SMELTER,
                GuiMekUtEnergizedSmelter<BEEnhancedEnergizedSmelter>::new);
        registerMachineGui(event, MekInTieredMachines.ENHANCED_ENRICHMENT_CHAMBER,
                GuiMekInItemStackToItemStackMachine<BEEnhancedEnrichmentChamber>::new);
        registerMachineGui(event, MekInTieredMachines.PRIME_FISSION_REACTOR,
                GuiCompactFissionReactor<BEPrimeFissionReactor>::new);
        registerMachineGui(event, MekInTieredMachines.POTENT_ICE_MAKER,
                GuiFluidToObjectMachine<BEPotentIceMaker>::new);
        registerMachineGui(event, MekInTieredMachines.POTENT_INDUSTRIAL_TURBINE,
                GuiCompactIndustrialTurbine<BEPotentIndustrialTurbine>::new);
        registerMachineGui(event, MekInTieredMachines.POTENT_OSMIUM_COMPRESSOR,
                GuiChemicalCutter<BEPotentOsmiumCompressor>::new);
        registerMachineGui(event, MekInTieredMachines.POTENT_PAINTING_MACHINE,
                GuiMekInPaintingMachine<BEPotentPaintingMachine>::new);
        registerMachineGui(event, MekInTieredMachines.ENHANCED_PRECISION_SAWMILL,
                GuiMekInItemStackToItemStackMachine<BEEnhancedPrecisionSawmill>::new);
        registerMachineGui(event, MekInTieredMachines.POTENT_PURIFICATION_CHAMBER,
                GuiChemicalCutter<BEPotentPurificationChamber>::new);
        registerMachineGui(event, MekInTieredMachines.ENHANCED_ROTARY_CONDENSENTRATOR,
                GuiMekInRotaryCondensentrator<BEEnhancedRotaryCondensentrator>::new);
        registerMachineGui(event, MekInTieredMachines.POTENT_SMALL_DIGITAL_ASSEMBLER,
                GuiSmallDigitalAssembler<BEPotentSmallDigitalAssembler>::new);
        registerMachineGui(event, MekInTieredMachines.PRIME_SMALL_DIGITAL_REACTION_CHAMBER,
                GuiSmallDigitalReactionChamber<BEPrimeSmallDigitalReactionChamber>::new);
        registerMachineGui(event, MekInTieredMachines.POTENT_THERMAL_EVAPORATION_PLANT,
                GuiCompactThermalEvaporationPlant<BEPotentTEP>::new);

        registerMachineGui(event, MekInTieredMachines.APEX_CHEMICAL_CRYSTALLIZER,
                GuiMekInChemicalCrystallizer<BEApexChemicalCrystallizer>::new);
        registerMachineGui(event, MekInTieredMachines.APEX_CHEMICAL_DISSOLUTION_CHAMBER,
                GuiAET<BEApexChemicalDissolutionChamber>::new);
        registerMachineGui(event, MekInTieredMachines.APEX_CHEMICAL_WASHER,
                GuiMekInChemicalWasher<BEApexChemicalWasher>::new);
        registerMachineGui(event, MekInTieredMachines.APEX_LAZER_COMPRESS_NUCLEO_SYNTHESIZER,
                GuiBiChemicalToChemicalMachine<BEApexLCNS>::new);
        registerMachineGui(event, MekInTieredMachines.APEX_SUPERCRITICAL_PHASE_SHIFTER,
                GuiCompactSPS<BEApexSPS>::new);

        registerMachineGui(event, MekInGen7Machines.GENERATION_7_BOILER, GuiCompactBoiler<BEGen7Boiler>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_CHEMICAL_CRYSTALLIZER,
                GuiMekInChemicalCrystallizer<BEGen7ChemicalCrystallizer>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_CHEMICAL_CUTTER,
                GuiChemicalCutter<BEGen7ChemicalCutter>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_CHEMICAL_DISSOLUTION_CHAMBER,
                GuiAET<BEGen7ChemicalDissolutionChamber>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_CHEMICAL_INFUSER,
                GuiMekInChemicalInfuser<BEGen7ChemicalInfuser>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_CHEMICAL_INJECTION_CHAMBER,
                GuiChemicalCutter<BEGen7ChemicalInjectionChamber>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_CHEMICAL_WASHER,
                GuiMekInChemicalWasher<BEGen7ChemicalWasher>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_CRUSHER,
                GuiMekInItemStackToItemStackMachine<BEGen7Crusher>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_ELECTROLYTIC_SEPARATOR,
                GuiMekInElectrolyticSeparator<BEGen7ElectrolyticSeparator>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_ENERGIZED_SMELTER,
                GuiMekUtEnergizedSmelter<BEGen7EnergizedSmelter>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_ENRICHMENT_CHAMBER,
                GuiMekInItemStackToItemStackMachine<BEGen7EnrichmentChamber>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_FISSION_REACTOR,
                GuiCompactFissionReactor<BEGen7FissionReactor>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_ICE_MAKER,
                GuiFluidToObjectMachine<BEGen7IceMaker>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_INDUSTRIAL_TURBINE,
                GuiCompactIndustrialTurbine<BEGen7IndustrialTurbine>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_LAZER_COMPRESS_NUCLEO_SYNTHESIZER,
                GuiBiChemicalToChemicalMachine<BEGen7LCNS>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_OSMIUM_COMPRESSOR,
                GuiChemicalCutter<BEGen7OsmiumCompressor>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_PAINTING_MACHINE,
                GuiMekInPaintingMachine<BEGen7PaintingMachine>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_PRECISION_SAWMILL,
                GuiMekInItemStackToItemStackMachine<BEGen7PrecisionSawmill>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_PURIFICATION_CHAMBER,
                GuiChemicalCutter<BEGen7PurificationChamber>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_ROTARY_CONDENSENTRATOR,
                GuiMekInRotaryCondensentrator<BEGen7RotaryCondensentrator>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_SMALL_DIGITAL_ASSEMBLER,
                GuiSmallDigitalAssembler<BEGen7SmallDigitalAssembler>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_SMALL_DIGITAL_REACTION_CHAMBER,
                GuiSmallDigitalReactionChamber<BEGen7SmallDigitalReactionChamber>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_SUPERCRITICAL_PHASE_SHIFTER,
                GuiCompactSPS<BEGen7SPS>::new);
        registerMachineGui(event, MekInGen7Machines.GENERATION_7_THERMAL_EVAPORATION_PLANT,
                GuiCompactThermalEvaporationPlant<BEGen7TEP>::new);
    }

    public static <BE extends TileEntityMekanism, CONTAINER extends MekanismTileContainer<BE>, GUI extends Screen & MenuAccess<CONTAINER>> void registerMachineGui(
            RegisterMenuScreensEvent event, MachineRegistryObject<BE, ?, CONTAINER, ?> registryObject,
            ScreenConstructor<CONTAINER, GUI> constructor) {
        ClientRegistrationUtil.registerScreen(event, registryObject.getContainer(), constructor);
    }
}
