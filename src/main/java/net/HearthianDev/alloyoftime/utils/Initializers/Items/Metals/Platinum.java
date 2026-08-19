package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import static net.HearthianDev.alloyoftime.AlloyOfTime.MODID;
import net.minecraft.world.level.block.Block;

public class Platinum {
    public static final Item RAW_PLATINUM, PLATINUM_INGOT, PLATINUM_DUST;
    public static final Block PLATINUM_ORE, DEEPSLATE_PLATINUM_ORE, RAW_PLATINUM_BLOCK, PLATINUM_BLOCK;

    public static void init() {
        Register.item("raw_platinum", RAW_PLATINUM);
        Register.item("platinum_ingot", PLATINUM_INGOT);
        Register.item("platinum_dust", PLATINUM_DUST);
        Register.blockItem("platinum_ore", PLATINUM_ORE);
        Register.blockItem("deepslate_platinum_ore", DEEPSLATE_PLATINUM_ORE);
        Register.blockItem("raw_platinum_block", RAW_PLATINUM_BLOCK);
        Register.blockItem("platinum_block", PLATINUM_BLOCK);
    }

    static {
        RAW_PLATINUM = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "raw_platinum"))));
        PLATINUM_INGOT = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "platinum_ingot"))));
        PLATINUM_DUST = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "platinum_dust"))));
        PLATINUM_ORE = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "platinum_ore"))));
        DEEPSLATE_PLATINUM_ORE = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "deepslate_platinum_ore"))));
        RAW_PLATINUM_BLOCK = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "raw_platinum_block"))));
        PLATINUM_BLOCK = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "platinum_block"))));
    }
}
