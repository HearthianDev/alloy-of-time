package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.Item;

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
        RAW_LEAD = new Item(new Item.Settings());
        LEAD_INGOT = new Item(new Item.Settings());
        LEAD_DUST = new Item(new Item.Settings());
        LEAD_ORE = new Block(AbstractBlock.Settings.create());
        DEEPSLATE_LEAD_ORE = new Block(AbstractBlock.Settings.create());
        RAW_LEAD_BLOCK = new Block(AbstractBlock.Settings.create());
        LEAD_BLOCK = new Block(AbstractBlock.Settings.create());
    }
}
