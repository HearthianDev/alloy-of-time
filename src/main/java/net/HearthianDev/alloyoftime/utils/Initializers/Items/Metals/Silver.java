package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.Item;

public class Silver {
    public static final Item RAW_SILVER, SILVER_INGOT, SILVER_DUST;
    public static final Block SILVER_ORE, DEEPSLATE_SILVER_ORE, RAW_SILVER_BLOCK, SILVER_BLOCK;

    public static void init() {
        Register.item("raw_silver", RAW_SILVER);
        Register.item("silver_ingot", SILVER_INGOT);
        Register.item("silver_dust", SILVER_DUST);
        Register.blockItem("silver_ore", SILVER_ORE);
        Register.blockItem("deepslate_silver_ore", DEEPSLATE_SILVER_ORE);
        Register.blockItem("raw_silver_block", RAW_SILVER_BLOCK);
        Register.blockItem("silver_block", SILVER_BLOCK);
    }

    static {
        RAW_SILVER = new Item(new Item.Settings());
        SILVER_INGOT = new Item(new Item.Settings());
        SILVER_DUST = new Item(new Item.Settings());
        SILVER_ORE = new Block(AbstractBlock.Settings.create());
        DEEPSLATE_SILVER_ORE = new Block(AbstractBlock.Settings.create());
        RAW_SILVER_BLOCK = new Block(AbstractBlock.Settings.create());
        SILVER_BLOCK = new Block(AbstractBlock.Settings.create());
    }
}
