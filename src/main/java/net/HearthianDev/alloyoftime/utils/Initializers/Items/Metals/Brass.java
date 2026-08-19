package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import static net.HearthianDev.alloyoftime.AlloyOfTime.MODID;
import net.minecraft.world.level.block.Block;

public class Brass {
    public static final Item BRASS_INGOT, BRASS_DUST;
    public static final Block BRASS_BLOCK;

    public static void init() {
        Register.item("brass_ingot", BRASS_INGOT);
        Register.item("brass_dust", BRASS_DUST);
        Register.blockItem("brass_block", BRASS_BLOCK);
    }

    static {
        BRASS_INGOT = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "brass_ingot"))));
        BRASS_DUST = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "brass_dust"))));
        BRASS_BLOCK = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "brass_block"))));
    }
}
