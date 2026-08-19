package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import static net.HearthianDev.alloyoftime.AlloyOfTime.MODID;
import net.minecraft.world.level.block.Block;

public class Lead {
    public static final Item RAW_LEAD, LEAD_INGOT, LEAD_DUST;
    public static final Block LEAD_ORE, DEEPSLATE_LEAD_ORE, RAW_LEAD_BLOCK, LEAD_BLOCK;

    public static void init() {
        Register.item("raw_lead", RAW_LEAD);
        Register.item("lead_ingot", LEAD_INGOT);
        Register.item("lead_dust", LEAD_DUST);
        Register.blockItem("lead_ore", LEAD_ORE);
        Register.blockItem("deepslate_lead_ore", DEEPSLATE_LEAD_ORE);
        Register.blockItem("raw_lead_block", RAW_LEAD_BLOCK);
        Register.blockItem("lead_block", LEAD_BLOCK);
    }

    static {
        RAW_LEAD = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "raw_lead"))));
        LEAD_INGOT = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "lead_ingot"))));
        LEAD_DUST = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "lead_dust"))));
        LEAD_ORE = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "lead_ore"))));
        DEEPSLATE_LEAD_ORE = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "deepslate_lead_ore"))));
        RAW_LEAD_BLOCK = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "raw_lead_block"))));
        LEAD_BLOCK = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "lead_block"))));
    }
}
