package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import static net.HearthianDev.alloyoftime.AlloyOfTime.MODID;

public class Aluminium {
    public static final Item RAW_ALUMINIUM, ALUMINIUM_INGOT, ALUMINIUM_DUST;
    public static final Block ALUMINIUM_ORE, DEEPSLATE_ALUMINIUM_ORE, RAW_ALUMINIUM_BLOCK, ALUMINIUM_BLOCK;

    public static void init() {
        Register.item("raw_aluminium", RAW_ALUMINIUM);
        Register.item("aluminium_ingot", ALUMINIUM_INGOT);
        Register.item("aluminium_dust", ALUMINIUM_DUST);
        Register.blockItem("aluminium_ore", ALUMINIUM_ORE);
        Register.blockItem("deepslate_aluminium_ore", DEEPSLATE_ALUMINIUM_ORE);
        Register.blockItem("raw_aluminium_block", RAW_ALUMINIUM_BLOCK);
        Register.blockItem("aluminium_block", ALUMINIUM_BLOCK);
    }

    static {
        RAW_ALUMINIUM = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "raw_aluminium"))));
        ALUMINIUM_INGOT = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "aluminium_ingot"))));
        ALUMINIUM_DUST = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "aluminium_dust"))));
        ALUMINIUM_ORE = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "aluminium_ore"))));
        DEEPSLATE_ALUMINIUM_ORE = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "deepslate_aluminium_ore"))));
        RAW_ALUMINIUM_BLOCK = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "raw_aluminium_block"))));
        ALUMINIUM_BLOCK = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "aluminium_block"))));
    }
}
