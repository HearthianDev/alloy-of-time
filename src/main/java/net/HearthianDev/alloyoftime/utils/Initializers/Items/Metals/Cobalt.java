package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import static net.HearthianDev.alloyoftime.AlloyOfTime.MODID;
import net.minecraft.world.level.block.Block;

public class Cobalt {
    public static final Item RAW_COBALT, COBALT_INGOT, COBALT_DUST;
    public static final Block COBALT_ORE, DEEPSLATE_COBALT_ORE, RAW_COBALT_BLOCK, COBALT_BLOCK;

    public static void init() {
        Register.item("raw_cobalt", RAW_COBALT);
        Register.item("cobalt_ingot", COBALT_INGOT);
        Register.item("cobalt_dust", COBALT_DUST);
        Register.blockItem("cobalt_ore", COBALT_ORE);
        Register.blockItem("deepslate_cobalt_ore", DEEPSLATE_COBALT_ORE);
        Register.blockItem("raw_cobalt_block", RAW_COBALT_BLOCK);
        Register.blockItem("cobalt_block", COBALT_BLOCK);
    }

    static {
        RAW_COBALT = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "raw_cobalt"))));
        COBALT_INGOT = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "cobalt_ingot"))));
        COBALT_DUST = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "cobalt_dust"))));
        COBALT_ORE = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "cobalt_ore"))));
        DEEPSLATE_COBALT_ORE = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "deepslate_cobalt_ore"))));
        RAW_COBALT_BLOCK = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "raw_cobalt_block"))));
        COBALT_BLOCK = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "cobalt_block"))));
    }
}
