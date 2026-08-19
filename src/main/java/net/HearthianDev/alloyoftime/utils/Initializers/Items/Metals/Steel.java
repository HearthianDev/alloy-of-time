package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.Item;

public class Steel {
    public static final Item STEEL_INGOT, STEEL_DUST;
    public static final Block STEEL_BLOCK;

    public static void init() {
        Register.item("steel_ingot", STEEL_INGOT);
        Register.item("steel_dust", STEEL_DUST);
        Register.blockItem("steel_block", STEEL_BLOCK);
    }

    static {
        STEEL_INGOT = new Item(new Item.Settings());
        STEEL_DUST = new Item(new Item.Settings());
        STEEL_BLOCK = new Block(AbstractBlock.Settings.create());
    }
}
