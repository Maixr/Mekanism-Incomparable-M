package com.takenokoshi.mekin.registries;

import com.takenokoshi.mekaddonlib.registration.MachineRegistryObject;
import com.takenokoshi.mekin.blockentity.abs.BEAbstractTEPS;
import com.takenokoshi.mekin.blockentity.machine.*;
import com.takenokoshi.mekin.blockentity.x20machine.*;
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

        registerMachineGui(event, MekInx20Machines.POTENT_BOILER,
                GuiCompactBoiler<BEPotentBoiler>::new);
        registerMachineGui(event, MekInx20Machines.PRIME_CHEMICAL_CUTTER,
                GuiChemicalCutter<BEPrimeChemicalCutter>::new);
        registerMachineGui(event, MekInx20Machines.ENHANCED_CHEMICAL_INFUSER,
                GuiAbsoluteChemicalInfuser<BEEnhancedChemicalInfuser>::new);
        registerMachineGui(event, MekInx20Machines.PRIME_CHEMICAL_INJECTION_CHAMBER,
                GuiChemicalCutter<BEPrimeChemicalInjectionChamber>::new);
        registerMachineGui(event, MekInx20Machines.ENHANCED_CRUSHER,
                GuiItemStackToItemStackMachine<BEEnhancedCrusher>::new);
        registerMachineGui(event, MekInx20Machines.POTENT_ELECTROLYTIC_SEPARATOR,
                GuiAbsoluteElectrolyticSeparator<BEPotentElectrolyticSeparator>::new);
        registerMachineGui(event, MekInx20Machines.ENHANCED_ENERIZED_SMELTER,
                GuiTweakedEnergizedSmelter<BEEnhancedEnergizedSmelter>::new);
        registerMachineGui(event, MekInx20Machines.ENHANCED_ENRICHMENT_CHAMBER,
                GuiItemStackToItemStackMachine<BEEnhancedEnrichmentChamber>::new);
        registerMachineGui(event, MekInx20Machines.PRIME_FISSION_REACTOR,
                GuiCompactFissionReactor<BEPrimeFissionReactor>::new);
        registerMachineGui(event, MekInx20Machines.POTENT_ICE_MAKER,
                GuiFluidToObjectMachine<BEPotentIceMaker>::new);
        registerMachineGui(event, MekInx20Machines.POTENT_INDUSTRIAL_TURBINE,
                GuiCompactIndustrialTurbine<BEPotentIndustrialTurbine>::new);
        registerMachineGui(event, MekInx20Machines.POTENT_OSMIUM_COMPRESSOR,
                GuiChemicalCutter<BEPotentOsmiumCompressor>::new);
        registerMachineGui(event, MekInx20Machines.POTENT_PAINTING_MACHINE,
                GuiAbsolutePaintingMachine<BEPotentPaintingMachine>::new);
        registerMachineGui(event, MekInx20Machines.ENHANCED_PRECISION_SAWMILL,
                GuiItemStackToItemStackMachine<BEEnhancedPrecisionSawmill>::new);
        registerMachineGui(event, MekInx20Machines.POTENT_PURIFICATION_CHAMBER,
                GuiChemicalCutter<BEPotentPurificationChamber>::new);
        registerMachineGui(event, MekInx20Machines.ENHANCED_ROTARY_CONDENSENTRATOR,
                GuiAbsoluteRotaryCondensentrator<BEEnhancedRotaryCondensentrator>::new);
        registerMachineGui(event, MekInx20Machines.POTENT_SMALL_DIGITAL_ASSEMBLER,
                GuiSmallDigitalAssembler<BEPotentSmallDigitalAssembler>::new);
        registerMachineGui(event, MekInx20Machines.PRIME_SMALL_DIGITAL_REACTION_CAHMBER,
                GuiSmallDigitalReactionChamber<BEPrimeSmallDigitalReactionChamber>::new);
        registerMachineGui(event, MekInx20Machines.POTENT_THERMAL_EVAPORATION_PLANT,
                GuiCompactThermalEvaporationPlant<BEPotentTEP>::new);

        registerMachineGui(event, MekInx20Machines.APEX_CHEMICAL_CRYSTALLIZER,
                GuiSupremeChemicalCrystallizer<BEApexChemicalCrystallizer>::new);
        registerMachineGui(event, MekInx20Machines.APEX_CHEMICAL_DISSOLUTION_CHAMBER,
                GuiAET<BEApexChemicalDissolutionChamber>::new);
        registerMachineGui(event, MekInx20Machines.APEX_CHEMICAL_WASHER,
                GuiSupremeChemicalWasher<BEApexChemicalWasher>::new);
        registerMachineGui(event, MekInx20Machines.APEX_LAZER_COMPRESS_NUCLEO_SYNTHESIZER,
                GuiBiChemicalToChemicalMachine<BEApexLCNS>::new);
        registerMachineGui(event, MekInx20Machines.APEX_SUPERCRITICAL_PHASE_SHIFTER,
                GuiCompactSPS<BEApexSPS>::new);
    }

    public static <BE extends TileEntityMekanism, CONTAINER extends MekanismTileContainer<BE>, GUI extends Screen & MenuAccess<CONTAINER>> void registerMachineGui(
            RegisterMenuScreensEvent event, MachineRegistryObject<BE, ?, CONTAINER, ?> registryObject,
            ScreenConstructor<CONTAINER, GUI> constructor) {
        ClientRegistrationUtil.registerScreen(event, registryObject.getContainer(), constructor);
    }
}
