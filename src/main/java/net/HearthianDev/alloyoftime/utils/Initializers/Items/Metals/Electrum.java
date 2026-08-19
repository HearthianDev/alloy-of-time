package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import static net.HearthianDev.alloyoftime.AlloyOfTime.MODID;
import net.minecraft.world.level.block.Block;

public class Electrum {
    public static final Item ELECTRUM_INGOT, ELECTRUM_DUST;
    public static final Block ELECTRUM_BLOCK;

    public static void init() {
        Register.item("electrum_ingot", ELECTRUM_INGOT);
        Register.item("electrum_dust", ELECTRUM_DUST);
        Register.blockItem("electrum_block", ELECTRUM_BLOCK);
    }

    static {
        ELECTRUM_INGOT = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "electrum_ingot"))));
        ELECTRUM_DUST = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "electrum_dust"))));
        ELECTRUM_BLOCK = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "electrum_block"))));
    }
}
