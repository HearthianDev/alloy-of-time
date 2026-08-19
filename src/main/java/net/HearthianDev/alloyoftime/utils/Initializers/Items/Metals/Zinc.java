package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.Item;

public class Zinc {
    public static final Item RAW_ZINC, ZINC_INGOT, ZINC_DUST;
    public static final Block ZINC_ORE, DEEPSLATE_ZINC_ORE, RAW_ZINC_BLOCK, ZINC_BLOCK;

    public static void init() {
        Register.item("raw_zinc", RAW_ZINC);
        Register.item("zinc_ingot", ZINC_INGOT);
        Register.item("zinc_dust", ZINC_DUST);
        Register.blockItem("zinc_ore", ZINC_ORE);
        Register.blockItem("deepslate_zinc_ore", DEEPSLATE_ZINC_ORE);
        Register.blockItem("raw_zinc_block", RAW_ZINC_BLOCK);
        Register.blockItem("zinc_block", ZINC_BLOCK);
    }

    static {
        RAW_ZINC = new Item(new Item.Settings());
        ZINC_INGOT = new Item(new Item.Settings());
        ZINC_DUST = new Item(new Item.Settings());
        ZINC_ORE = new Block(AbstractBlock.Settings.create());
        DEEPSLATE_ZINC_ORE = new Block(AbstractBlock.Settings.create());
        RAW_ZINC_BLOCK = new Block(AbstractBlock.Settings.create());
        ZINC_BLOCK = new Block(AbstractBlock.Settings.create());
    }
}
