package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.Item;

public class Bronze {
    public static final Item BRONZE_INGOT, BRONZE_DUST;
    public static final Block BRONZE_BLOCK;

    public static void init() {
        Register.item("bronze_ingot", BRONZE_INGOT);
        Register.item("bronze_dust", BRONZE_DUST);
        Register.blockItem("bronze_block", BRONZE_BLOCK);
    }

    static {
        BRONZE_INGOT = new Item(new Item.Settings());
        BRONZE_DUST = new Item(new Item.Settings());
        BRONZE_BLOCK = new Block(AbstractBlock.Settings.create());
    }
}
