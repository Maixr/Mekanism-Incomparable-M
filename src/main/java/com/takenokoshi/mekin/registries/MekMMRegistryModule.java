package com.takenokoshi.mekin.registries;

import com.jerry.mekmm.common.MoreMachineLang;
import com.jerry.mekmm.common.config.MoreMachineConfig;
import com.takenokoshi.mekaddonlib.registration.MachineDeferredRegister;
import com.takenokoshi.mekaddonlib.registration.SimpleMachineRegistryObject;
import com.takenokoshi.mekin.blockentity.abs.BEMekInItemStackToItemStackProgressMachine;
import com.takenokoshi.mekin.blockentity.gen7.BEGen7Recycler;
import com.takenokoshi.mekin.blockentity.x20machine.BEPotentRecycler;
import com.takenokoshi.mekin.core.MekInConstants;
import com.takenokoshi.mekin.core.MekInMathUtils;

import mekanism.api.Upgrade;
import mekanism.common.attachments.component.AttachedSideConfig;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.registration.impl.CreativeTabDeferredRegister;
import mekanism.common.registries.MekanismSounds;
import net.minecraft.world.item.CreativeModeTab;

public class MekMMRegistryModule {
    public static final MachineDeferredRegister MACHINES = new MachineDeferredRegister(MekInConstants.MODID);

    public static final SimpleMachineRegistryObject<BEPotentRecycler> POTENT_RECYCLER = MACHINES
            .registerSimple("potent_recycler",
                    AttachedSideConfig.ELECTRIC_MACHINE,
                    BEMekInItemStackToItemStackProgressMachine::addContainersToItem,
                    BEPotentRecycler::new,
                    BEPotentRecycler.class,
                    MoreMachineLang.DESCRIPTION_RECYCLER,
                    builder -> builder
                            .withSound(MekanismSounds.PRECISION_SAWMILL)
                            .withEnergyConfig(MoreMachineConfig.usage.recycler,
                                    MekInMathUtils.multiplyClamped(MoreMachineConfig.storage.recycler, 20))
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.ENERGY)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.SPEED, Upgrade.MUFFLING));

    public static final SimpleMachineRegistryObject<BEGen7Recycler> GENERATION_7_RECYCLER = MACHINES
            .registerSimple("generation_7_recycler",
                    AttachedSideConfig.ELECTRIC_MACHINE,
                    BEMekInItemStackToItemStackProgressMachine::addContainersToItem,
                    BEGen7Recycler::new,
                    BEGen7Recycler.class,
                    MoreMachineLang.DESCRIPTION_RECYCLER,
                    builder -> builder
                            .withSound(MekanismSounds.PRECISION_SAWMILL)
                            .withEnergyConfig(
                                    MekInMathUtils.multiplyClamped(MoreMachineConfig.usage.recycler, 200),
                                    MekInGen7Machines.ENERGY_STORAGE)
                            .withSideConfig(TransmissionType.ITEM, TransmissionType.ENERGY)
                            .withSupportedUpgrades(Upgrade.ENERGY, Upgrade.MUFFLING));

    static void addMachinesToCreativeTab(CreativeModeTab.Output output) {
        CreativeTabDeferredRegister.addToDisplay(MACHINES.blockRegister, output);
    }

}
