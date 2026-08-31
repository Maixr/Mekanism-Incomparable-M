package com.takenokoshi.mekin.core;

import com.takenokoshi.mekin.blockentity.x20machine.BEPotentRecycler;
import com.takenokoshi.mekin.gui.machine.GuiMekInItemStackToItemStackMachine;
import com.takenokoshi.mekin.registries.MekMMRegistryModule;
import com.takenokoshi.mekin.registries.MekInScreens;

import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

public class MekMMClientModule {
    static void registerScreens(RegisterMenuScreensEvent event) {
        MekInScreens.registerMachineGui(event, MekMMRegistryModule.POTENT_RECYCLER,
                GuiMekInItemStackToItemStackMachine<BEPotentRecycler>::new);
    }
}
