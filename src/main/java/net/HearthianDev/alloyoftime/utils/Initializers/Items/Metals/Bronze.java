package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import static net.HearthianDev.alloyoftime.AlloyOfTime.MODID;
import net.minecraft.world.level.block.Block;

public class Bronze {
    public static final Item BRONZE_INGOT, BRONZE_DUST;
    public static final Block BRONZE_BLOCK;

    public static void init() {
        Register.item("bronze_ingot", BRONZE_INGOT);
        Register.item("bronze_dust", BRONZE_DUST);
        Register.blockItem("bronze_block", BRONZE_BLOCK);
    }

    static {
        BRONZE_INGOT = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "bronze_ingot"))));
        BRONZE_DUST = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "bronze_dust"))));
        BRONZE_BLOCK = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "bronze_block"))));
    }
}
