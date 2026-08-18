package com.takenokoshi.mekin.recipe;

import java.util.List;

import com.jerry.mekextras.MekanismExtras;
import com.jerry.mekextras.common.registries.ExtraChemicals;
import com.jerry.mekextras.common.registries.ExtraItems;
import com.jerry.mekextras.common.resource.ExtraResource;
import com.takenokoshi.mekin.registries.MekInChemicals;
import com.takenokoshi.mekin.registries.MekInItems;
import com.takenokoshi.mekut.registries.MekUtChemicals;
import com.takenokoshi.mekut.registries.MekUtItems;

import fixdol.mekanismelements.common.registries.MSGases;
import mekanism.api.chemical.Chemical;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.registries.MekanismItems;
import mekanism.common.resource.PrimaryResource;
import mekanism.common.resource.ResourceType;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

public record MekInMaterial(String name,
        Holder<Chemical> plasma,
        ItemLike chargedShard,
        ItemLike dirtyCrystal,
        Holder<Chemical> dirtySlurry,
        Holder<Chemical> cleanSlurry,
        Holder<Chemical> secondaryChemical,
        ItemLike crystal,
        ItemLike shard,
        ItemLike clump,
        String enrichdName,
        ItemLike enrichment,
        String finalName,
        ItemLike finalItem,
        String... requiredMods) {

    private MekInMaterial(String name,
            Holder<Chemical> plasma,
            ItemLike chargedShard,
            ItemLike dirtyCrystal,
            Holder<Chemical> dirtySlurry,
            Holder<Chemical> cleanSlurry,
            Holder<Chemical> secondaryChemical,
            ItemLike crystal,
            ItemLike shard,
            ItemLike clump,
            String enrichdName,
            ItemLike enrichment) {
        this(name, plasma, chargedShard, dirtyCrystal, dirtySlurry, cleanSlurry, secondaryChemical, crystal,
                shard, clump, enrichdName, enrichment, enrichdName, enrichment, new String[0]);
    }

    public TagKey<Item> rawTag() {
        return ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "raw_materials/" + name));
    }

    public TagKey<Item> crystalTag() {
        return ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "crystals/" + name));
    }

    public TagKey<Item> shardTag() {
        return ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "shards/" + name));
    }

    public TagKey<Item> clumpTag() {
        return ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "clumps/" + name));
    }

    public static final MekInMaterial AMETHYST = new MekInMaterial("amethyst",
            MekInChemicals.AMETHYST_PLASMA,
            MekInItems.CHARGED_AMETHYST_SHARD,
            MekInItems.DIRTY_AMETHYST_CRYSTAL,
            MekUtChemicals.DIRTY_AMETHYST_SLURRY,
            MekUtChemicals.CLEAN_AMETHYST_SLURRY,
            MekUtChemicals.CLEAN_QUARTZ_SLURRY,
            MekUtItems.AMETHYST_CRYSTAL,
            MekUtItems.AMETHYST_SHARD,
            MekUtItems.AMETHYST_CLUMP,
            "gem",
            Items.AMETHYST_SHARD);

    public static final MekInMaterial COAL = new MekInMaterial("coal",
            MekInChemicals.COAL_PLASMA,
            MekInItems.CHARGED_COAL_SHARD,
            MekInItems.DIRTY_COAL_CRYSTAL,
            MekUtChemicals.DIRTY_COAL_SLURRY,
            MekUtChemicals.CLEAN_COAL_SLURRY,
            MSGases.NITROGEN,
            MekUtItems.COAL_CRYSTAL,
            MekUtItems.COAL_SHARD,
            MekUtItems.COAL_CLUMP,
            "gem",
            Items.COAL);

    public static final MekInMaterial COPPER = new MekInMaterial("copper",
            MekInChemicals.COPPER_PLASMA,
            MekInItems.CHARGED_COPPER_SHARD,
            MekInItems.DIRTY_COPPER_CRYSTAL,
            MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.COPPER).getDelegate(),
            MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.COPPER).getCleanSlurry(),
            MekInChemicals.SILVER,
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.CRYSTAL, PrimaryResource.COPPER),
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.SHARD, PrimaryResource.COPPER),
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.CLUMP, PrimaryResource.COPPER),
            "dust",
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.DUST, PrimaryResource.COPPER),
            "ingot",
            Items.COPPER_INGOT);

    public static final MekInMaterial DIAMOND = new MekInMaterial("diamond",
            MekInChemicals.DIAMOND_PLASMA,
            MekInItems.CHARGED_DIAMOND_SHARD,
            MekInItems.DIRTY_DIAMOND_CRYSTAL,
            MekUtChemicals.DIRTY_DIAMOND_SLURRY,
            MekUtChemicals.CLEAN_DIAMOND_SLURRY,
            MekanismChemicals.DIAMOND,
            MekUtItems.DIAMOND_CRYSTAL,
            MekUtItems.DIAMOND_SHARD,
            MekUtItems.DIAMOND_CLUMP,
            "gem",
            Items.DIAMOND);

    public static final MekInMaterial EMERALD = new MekInMaterial("emerald",
            MekInChemicals.EMERALD_PLASMA,
            MekInItems.CHARGED_EMERALD_SHARD,
            MekInItems.DIRTY_EMERALD_CRYSTAL,
            MekUtChemicals.DIRTY_EMERALD_SLURRY,
            MekUtChemicals.CLEAN_EMERALD_SLURRY,
            MSGases.BERYLLIUM,
            MekUtItems.EMERALD_CRYSTAL,
            MekUtItems.EMERALD_SHARD,
            MekUtItems.EMERALD_CLUMP,
            "gem",
            Items.EMERALD);

    public static final MekInMaterial FLUORITE = new MekInMaterial("fluorite",
            MekInChemicals.FLUORITE_PLASMA,
            MekInItems.CHARGED_FLUORITE_SHARD,
            MekInItems.DIRTY_FLUORITE_CRYSTAL,
            MekUtChemicals.DIRTY_FLUORITE_SLURRY,
            MekUtChemicals.CLEAN_FLUORITE_SLURRY,
            MSGases.YTTRIUM,
            MekUtItems.FLUORITE_CRYSTAL,
            MekUtItems.FLUORITE_SHARD,
            MekUtItems.FLUORITE_CLUMP,
            "gem",
            MekanismItems.FLUORITE_GEM);

    public static final MekInMaterial GOLD = new MekInMaterial("gold",
            MekInChemicals.GOLD_PLASMA,
            MekInItems.CHARGED_GOLD_SHARD,
            MekInItems.DIRTY_GOLD_CRYSTAL,
            MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.GOLD).getDelegate(),
            MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.GOLD).getCleanSlurry(),
            MekInChemicals.SILVER,
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.CRYSTAL, PrimaryResource.GOLD),
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.SHARD, PrimaryResource.GOLD),
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.CLUMP, PrimaryResource.GOLD),
            "dust",
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.DUST, PrimaryResource.GOLD),
            "ingot",
            Items.GOLD_INGOT);

    public static final MekInMaterial IRON = new MekInMaterial("iron",
            MekInChemicals.IRON_PLASMA,
            MekInItems.CHARGED_IRON_SHARD,
            MekInItems.DIRTY_IRON_CRYSTAL,
            MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.IRON).getDelegate(),
            MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.IRON).getCleanSlurry(),
            MekInChemicals.TITANIUM,
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.CRYSTAL, PrimaryResource.IRON),
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.SHARD, PrimaryResource.IRON),
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.CLUMP, PrimaryResource.IRON),
            "dust",
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.DUST, PrimaryResource.IRON),
            "ingot",
            Items.IRON_INGOT);

    public static final MekInMaterial LAPIS_LAZULI = new MekInMaterial("lapis_lazuli",
            MekInChemicals.LAPIS_LAZULI_PLASMA,
            MekInItems.CHARGED_LAPIS_LAZULI_SHARD,
            MekInItems.DIRTY_LAPIS_LAZULI_CRYSTAL,
            MekUtChemicals.DIRTY_LAPIS_LAZULI_SLURRY,
            MekUtChemicals.CLEAN_LAPIS_LAZULI_SLURRY,
            MekUtChemicals.REFINED_LAPIS_LAZULI,
            MekUtItems.LAPIS_LAZULI_CRYSTAL,
            MekUtItems.LAPIS_LAZULI_SHARD,
            MekUtItems.LAPIS_LAZULI_CLUMP,
            "gem",
            Items.LAPIS_LAZULI);

    public static final MekInMaterial LEAD = new MekInMaterial("lead",
            MekInChemicals.LEAD_PLASMA,
            MekInItems.CHARGED_LEAD_SHARD,
            MekInItems.DIRTY_LEAD_CRYSTAL,
            MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.LEAD).getDelegate(),
            MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.LEAD).getCleanSlurry(),
            MekUtChemicals.IRIDIUM,
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.CRYSTAL, PrimaryResource.LEAD),
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.SHARD, PrimaryResource.LEAD),
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.CLUMP, PrimaryResource.LEAD),
            "dust",
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.DUST, PrimaryResource.LEAD),
            "ingot",
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.INGOT, PrimaryResource.LEAD));

    public static final MekInMaterial NAQUADAH = new MekInMaterial("naquadah",
            MekInChemicals.NAQUADAH_PLASMA,
            MekInItems.CHARGED_NAQUADAH_SHARD,
            MekInItems.DIRTY_NAQUADAH_CRYSTAL,
            ExtraChemicals.DIRTY_AND_CLEAN_SLURRIES_NAQUADAH.getDelegate(),
            ExtraChemicals.DIRTY_AND_CLEAN_SLURRIES_NAQUADAH.getCleanSlurry(),
            MekUtChemicals.IRIDIUM,
            ExtraItems.PROCESSED_RESOURCES.get(ResourceType.CRYSTAL, ExtraResource.NAQUADAH),
            ExtraItems.PROCESSED_RESOURCES.get(ResourceType.SHARD, ExtraResource.NAQUADAH),
            ExtraItems.PROCESSED_RESOURCES.get(ResourceType.CLUMP, ExtraResource.NAQUADAH),
            "dust",
            ExtraItems.PROCESSED_RESOURCES.get(ResourceType.DUST, ExtraResource.NAQUADAH),
            "ingot",
            ExtraItems.PROCESSED_RESOURCES.get(ResourceType.INGOT, ExtraResource.NAQUADAH),
            new String[] { MekanismExtras.MOD_ID });

    public static final MekInMaterial NETHERITE = new MekInMaterial("netherite",
            MekInChemicals.NETHERITE_PLASMA,
            MekInItems.CHARGED_NETHERITE_SHARD,
            MekInItems.DIRTY_NETHERITE_CRYSTAL,
            MekUtChemicals.DIRTY_NETHERITE_SLURRY,
            MekUtChemicals.CLEAN_NETHERITE_SLURRY,
            MekUtChemicals.IRIDIUM,
            MekUtItems.NETHERITE_CRYSTAL,
            MekUtItems.NETHERITE_SHARD,
            MekUtItems.NETHERITE_CLUMP,
            "dust",
            MekanismItems.NETHERITE_DUST,
            "ingot",
            Items.NETHERITE_INGOT);

    public static final MekInMaterial OSMIUM = new MekInMaterial("osmium",
            MekInChemicals.OSMIUM_PLASMA,
            MekInItems.CHARGED_OSMIUM_SHARD,
            MekInItems.DIRTY_OSMIUM_CRYSTAL,
            MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.OSMIUM).getDelegate(),
            MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.OSMIUM).getCleanSlurry(),
            MekUtChemicals.IRIDIUM,
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.CRYSTAL, PrimaryResource.OSMIUM),
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.SHARD, PrimaryResource.OSMIUM),
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.CLUMP, PrimaryResource.OSMIUM),
            "dust",
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.DUST, PrimaryResource.OSMIUM),
            "ingot",
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.INGOT, PrimaryResource.OSMIUM));

    public static final MekInMaterial QUARTZ = new MekInMaterial("quartz",
            MekInChemicals.QUARTZ_PLASMA,
            MekInItems.CHARGED_QUARTZ_SHARD,
            MekInItems.DIRTY_QUARTZ_CRYSTAL,
            MekUtChemicals.DIRTY_QUARTZ_SLURRY,
            MekUtChemicals.CLEAN_QUARTZ_SLURRY,
            MekUtChemicals.CLEAN_AMETHYST_SLURRY,
            MekUtItems.QUATRZ_CRYSTAL,
            MekUtItems.QUATRZ_SHARD,
            MekUtItems.QUATRZ_CLUMP,
            "gem",
            Items.QUARTZ);

    public static final MekInMaterial REDSTONE = new MekInMaterial("redstone",
            MekInChemicals.REDSTONE_PLASMA,
            MekInItems.CHARGED_REDSTONE_SHARD,
            MekInItems.DIRTY_REDSTONE_CRYSTAL,
            MekUtChemicals.DIRTY_REDSTONE_SLURRY,
            MekUtChemicals.CLEAN_REDSTONE_SLURRY,
            MekUtChemicals.IRIDIUM,
            MekUtItems.REDSTONE_CRYSTAL,
            MekUtItems.REDSTONE_SHARD,
            MekUtItems.REDSTONE_CLUMP,
            "dust",
            Items.REDSTONE);

    public static final MekInMaterial TIN = new MekInMaterial("tin",
            MekInChemicals.TIN_PLASMA,
            MekInItems.CHARGED_TIN_SHARD,
            MekInItems.DIRTY_TIN_CRYSTAL,
            MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.TIN).getDelegate(),
            MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.TIN).getCleanSlurry(),
            MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.LEAD).getCleanSlurry(),
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.CRYSTAL, PrimaryResource.TIN),
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.SHARD, PrimaryResource.TIN),
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.CLUMP, PrimaryResource.TIN),
            "dust",
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.DUST, PrimaryResource.TIN),
            "ingot",
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.INGOT, PrimaryResource.TIN));

    public static final MekInMaterial URANIUM = new MekInMaterial("uranium",
            MekInChemicals.URANIUM_PLASMA,
            MekInItems.CHARGED_URANIUM_SHARD,
            MekInItems.DIRTY_URANIUM_CRYSTAL,
            MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.URANIUM).getDelegate(),
            MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.URANIUM).getCleanSlurry(),
            MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.LEAD).getCleanSlurry(),
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.CRYSTAL, PrimaryResource.URANIUM),
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.SHARD, PrimaryResource.URANIUM),
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.CLUMP, PrimaryResource.URANIUM),
            "dust",
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.DUST, PrimaryResource.URANIUM),
            "ingot",
            MekanismItems.PROCESSED_RESOURCES.get(ResourceType.INGOT, PrimaryResource.URANIUM));

    public static final List<MekInMaterial> MATERIALS = List.of(new MekInMaterial[] {
            AMETHYST, COAL, COPPER, DIAMOND, EMERALD, FLUORITE, GOLD, IRON, LAPIS_LAZULI, LEAD, NAQUADAH, NETHERITE,
            OSMIUM, QUARTZ, REDSTONE, TIN, URANIUM
    });
}
