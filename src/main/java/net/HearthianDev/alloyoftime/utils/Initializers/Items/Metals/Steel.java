package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import static net.HearthianDev.alloyoftime.AlloyOfTime.MODID;
import net.minecraft.world.level.block.Block;

public class Steel {
    public static final Item STEEL_INGOT, STEEL_DUST;
    public static final Block STEEL_BLOCK;

    public static void init() {
        Register.item("steel_ingot", STEEL_INGOT);
        Register.item("steel_dust", STEEL_DUST);
        Register.blockItem("steel_block", STEEL_BLOCK);
    }

    static {
        STEEL_INGOT = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "steel_ingot"))));
        STEEL_DUST = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "steel_dust"))));
        STEEL_BLOCK = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "steel_block"))));
    }
}
