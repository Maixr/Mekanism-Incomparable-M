package com.takenokoshi.mekin.registries;

import com.takenokoshi.mekin.core.MekInConstants;
import com.takenokoshi.mekin.core.MekInLang;
import mekanism.common.registration.MekanismDeferredHolder;
import mekanism.common.registration.impl.CreativeTabDeferredRegister;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.fml.ModList;

public class MekInCreativeTabs {
    public static final CreativeTabDeferredRegister CREATIVE_TABS = new CreativeTabDeferredRegister(
            MekInConstants.MODID);

    public static final MekanismDeferredHolder<CreativeModeTab, CreativeModeTab> MATERIALS = CREATIVE_TABS.register(
            "materials",
            MekInLang.CREATIVE_TAB_MATERIALS,
            MekInItems.GENERATION_7_CONTROL_CIRCUIT,
            builder -> builder.displayItems(
                    (displayParameters, output) -> {
                        CreativeTabDeferredRegister.addToDisplay(MekInItems.ITEMS, output);
                        CreativeTabDeferredRegister.addToDisplay(MekInBlocks.BLOCKS, output);
                    }));

    public static final MekanismDeferredHolder<CreativeModeTab, CreativeModeTab> MACHINES = CREATIVE_TABS.register(
            "machines",
            MekInLang.CREATIVE_TAB_MACHINES,
            MekInMachines.CHEMICAL_LEACHING_CHAMBER.getBlock().getItemHolder(),
            builder -> builder.displayItems(
                    (displayParameters, output) -> {
                        CreativeTabDeferredRegister.addToDisplay(MekInMachines.MACHINES.blockRegister, output);
                        CreativeTabDeferredRegister.addToDisplay(MekInTieredMachines.MACHINES.blockRegister,
                                output);
                        CreativeTabDeferredRegister.addToDisplay(MekInGen7Machines.MACHINES.blockRegister,
                                output);
                        if (ModList.get().isLoaded("mekmm")) {
                            addMoreMachineModlue(output);
                        }
                    }));

    static void addMoreMachineModlue(CreativeModeTab.Output output) {
        MekMMRegistryModule.addMachinesToCreativeTab(output);
    }
}
