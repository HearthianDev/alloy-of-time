package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import static net.HearthianDev.alloyoftime.AlloyOfTime.MODID;
import net.minecraft.world.level.block.Block;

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
        RAW_TIN = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "raw_tin"))));
        TIN_INGOT = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "tin_ingot"))));
        TIN_DUST = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "tin_dust"))));
        TIN_ORE = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "tin_ore"))));
        DEEPSLATE_TIN_ORE = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "deepslate_tin_ore"))));
        RAW_TIN_BLOCK = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "raw_tin_block"))));
        TIN_BLOCK = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "tin_block"))));
    }
}
