package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import static net.HearthianDev.alloyoftime.AlloyOfTime.MODID;
import net.minecraft.world.level.block.Block;

public class Silver {
    public static final Item RAW_SILVER, SILVER_INGOT, SILVER_DUST;
    public static final Block SILVER_ORE, DEEPSLATE_SILVER_ORE, RAW_SILVER_BLOCK, SILVER_BLOCK;

    public static void init() {
        Register.item("raw_silver", RAW_SILVER);
        Register.item("silver_ingot", SILVER_INGOT);
        Register.item("silver_dust", SILVER_DUST);
        Register.blockItem("silver_ore", SILVER_ORE);
        Register.blockItem("deepslate_silver_ore", DEEPSLATE_SILVER_ORE);
        Register.blockItem("raw_silver_block", RAW_SILVER_BLOCK);
        Register.blockItem("silver_block", SILVER_BLOCK);
    }

    static {
        RAW_SILVER = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "raw_silver"))));
        SILVER_INGOT = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "silver_ingot"))));
        SILVER_DUST = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, "silver_dust"))));
        SILVER_ORE = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "silver_ore"))));
        DEEPSLATE_SILVER_ORE = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "deepslate_silver_ore"))));
        RAW_SILVER_BLOCK = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "raw_silver_block"))));
        SILVER_BLOCK = new Block(Block.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, "silver_block"))));
    }
}
