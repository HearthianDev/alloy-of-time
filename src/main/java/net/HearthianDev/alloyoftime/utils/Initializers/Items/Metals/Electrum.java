package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.Item;

public class Electrum {
    public static final Item ELECTRUM_INGOT, ELECTRUM_DUST;
    public static final Block ELECTRUM_BLOCK;

    public static void init() {
        Register.item("electrum_ingot", ELECTRUM_INGOT);
        Register.item("electrum_dust", ELECTRUM_DUST);
        Register.blockItem("electrum_block", ELECTRUM_BLOCK);
    }

    static {
        ELECTRUM_INGOT = new Item(new Item.Settings());
        ELECTRUM_DUST = new Item(new Item.Settings());
        ELECTRUM_BLOCK = new Block(AbstractBlock.Settings.create());
    }
}
