package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.Item;

public class Brass {
    public static final Item BRASS_INGOT, BRASS_DUST;
    public static final Block BRASS_BLOCK;

    public static void init() {
        Register.item("brass_ingot", BRASS_INGOT);
        Register.item("brass_dust", BRASS_DUST);
        Register.blockItem("brass_block", BRASS_BLOCK);
    }

    static {
        BRASS_INGOT = new Item(new Item.Settings());
        BRASS_DUST = new Item(new Item.Settings());
        BRASS_BLOCK = new Block(AbstractBlock.Settings.create());
    }
}
