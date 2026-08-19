package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.Item;

public class Aluminium {
    public static final Item RAW_ALUMINIUM, ALUMINIUM_INGOT, ALUMINIUM_DUST;
    public static final Block ALUMINIUM_ORE, DEEPSLATE_ALUMINIUM_ORE, RAW_ALUMINIUM_BLOCK, ALUMINIUM_BLOCK;

    public static void init() {
        Register.item("raw_aluminium", RAW_ALUMINIUM);
        Register.item("aluminium_ingot", ALUMINIUM_INGOT);
        Register.item("aluminium_dust", ALUMINIUM_DUST);
        Register.blockItem("aluminium_ore", ALUMINIUM_ORE);
        Register.blockItem("deepslate_aluminium_ore", DEEPSLATE_ALUMINIUM_ORE);
        Register.blockItem("raw_aluminium_block", RAW_ALUMINIUM_BLOCK);
        Register.blockItem("aluminium_block", ALUMINIUM_BLOCK);
    }

    static {
        RAW_ALUMINIUM = new Item(new Item.Settings());
        ALUMINIUM_INGOT = new Item(new Item.Settings());
        ALUMINIUM_DUST = new Item(new Item.Settings());
        ALUMINIUM_ORE = new Block(AbstractBlock.Settings.create());
        DEEPSLATE_ALUMINIUM_ORE = new Block(AbstractBlock.Settings.create());
        RAW_ALUMINIUM_BLOCK = new Block(AbstractBlock.Settings.create());
        ALUMINIUM_BLOCK = new Block(AbstractBlock.Settings.create());
    }
}
