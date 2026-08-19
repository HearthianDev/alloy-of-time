package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import static net.HearthianDev.alloyoftime.AlloyOfTime.MODID;
import net.minecraft.world.level.block.Block;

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
        RAW_ZINC = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "raw_zinc"))));
        ZINC_INGOT = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "zinc_ingot"))));
        ZINC_DUST = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "zinc_dust"))));
        ZINC_ORE = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "zinc_ore"))));
        DEEPSLATE_ZINC_ORE = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "deepslate_zinc_ore"))));
        RAW_ZINC_BLOCK = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "raw_zinc_block"))));
        ZINC_BLOCK = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "zinc_block"))));
    }
}
