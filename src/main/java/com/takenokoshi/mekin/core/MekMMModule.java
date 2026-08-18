package com.takenokoshi.mekin.core;

import com.takenokoshi.mekin.registries.MekMMRegistryModule;

import net.neoforged.bus.api.IEventBus;

public class MekMMModule {
    static void addRegistrationListeners(IEventBus modEventBus){
        MekMMRegistryModule.MACHINES.register(modEventBus);
    }
}
