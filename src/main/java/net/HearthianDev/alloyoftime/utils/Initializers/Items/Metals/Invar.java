package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import static net.HearthianDev.alloyoftime.AlloyOfTime.MODID;
import net.minecraft.world.level.block.Block;

public class Invar {
    public static final Item INVAR_INGOT, INVAR_DUST;
    public static final Block INVAR_BLOCK;

    public static void init() {
        Register.item("invar_ingot", INVAR_INGOT);
        Register.item("invar_dust", INVAR_DUST);
        Register.blockItem("invar_block", INVAR_BLOCK);
    }

    static {
        INVAR_INGOT = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "invar_ingot"))));
        INVAR_DUST = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "invar_dust"))));
        INVAR_BLOCK = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "invar_block"))));
    }
}
