package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.Item;

public class Tin {
    public static final Item RAW_TIN, TIN_INGOT, TIN_DUST;
    public static final Block TIN_ORE, DEEPSLATE_TIN_ORE, RAW_TIN_BLOCK, TIN_BLOCK;

    public static void init() {
        Register.item("raw_tin", RAW_TIN);
        Register.item("tin_ingot", TIN_INGOT);
        Register.item("tin_dust", TIN_DUST);
        Register.blockItem("tin_ore", TIN_ORE);
        Register.blockItem("deepslate_tin_ore", DEEPSLATE_TIN_ORE);
        Register.blockItem("raw_tin_block", RAW_TIN_BLOCK);
        Register.blockItem("tin_block", TIN_BLOCK);
    }

    static {
        RAW_TIN = new Item(new Item.Settings());
        TIN_INGOT = new Item(new Item.Settings());
        TIN_DUST = new Item(new Item.Settings());
        TIN_ORE = new Block(AbstractBlock.Settings.create());
        DEEPSLATE_TIN_ORE = new Block(AbstractBlock.Settings.create());
        RAW_TIN_BLOCK = new Block(AbstractBlock.Settings.create());
        TIN_BLOCK = new Block(AbstractBlock.Settings.create());
    }
}
