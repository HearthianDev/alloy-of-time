package net.HearthianDev.alloyoftime.utils.Initializers;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import static net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals.Aluminium.*;
import static net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals.Brass.*;
import static net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals.Bronze.*;
import static net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals.Cobalt.*;
import static net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals.Copper.*;
import static net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals.Electrum.*;
import static net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals.Gold.*;
import static net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals.Invar.*;
import static net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals.Iron.*;
import static net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals.Lead.*;
import static net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals.Nickel.*;
import static net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals.Platinum.*;
import static net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals.Silver.*;
import static net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals.Steel.*;
import static net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals.Tin.*;
import static net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals.WhiteGold.*;
import static net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals.Zinc.*;

public class CreativeInventory {
    public static final CreativeModeTab ITEM_GROUP = FabricCreativeModeTab.builder()
        .icon(() -> new ItemStack(TIN_INGOT))
        .title(Component.translatable("itemGroup.alloyoftime"))
        .displayItems(CreativeInventory::addEntry)
        .build();


    private static void addEntry(CreativeModeTab.ItemDisplayParameters displayContext, CreativeModeTab.@NotNull Output entries) {
        entries.accept(RAW_TIN);
        entries.accept(RAW_ALUMINIUM);
        entries.accept(RAW_LEAD);
        entries.accept(RAW_COBALT);
        entries.accept(RAW_PLATINUM);
        entries.accept(RAW_NICKEL);
        entries.accept(RAW_ZINC);
        entries.accept(RAW_SILVER);
        entries.accept(TIN_INGOT);
        entries.accept(ALUMINIUM_INGOT);
        entries.accept(LEAD_INGOT);
        entries.accept(COBALT_INGOT);
        entries.accept(PLATINUM_INGOT);
        entries.accept(NICKEL_INGOT);
        entries.accept(ZINC_INGOT);
        entries.accept(SILVER_INGOT);
        entries.accept(STEEL_INGOT);
        entries.accept(BRASS_INGOT);
        entries.accept(BRONZE_INGOT);
        entries.accept(WHITE_GOLD_INGOT);
        entries.accept(ELECTRUM_INGOT);
        entries.accept(INVAR_INGOT);
        entries.accept(TIN_DUST);
        entries.accept(ALUMINIUM_DUST);
        entries.accept(LEAD_DUST);
        entries.accept(COBALT_DUST);
        entries.accept(PLATINUM_DUST);
        entries.accept(NICKEL_DUST);
        entries.accept(ZINC_DUST);
        entries.accept(SILVER_DUST);
        entries.accept(STEEL_DUST);
        entries.accept(BRASS_DUST);
        entries.accept(BRONZE_DUST);
        entries.accept(WHITE_GOLD_DUST);
        entries.accept(ELECTRUM_DUST);
        entries.accept(INVAR_DUST);
        entries.accept(IRON_DUST);
        entries.accept(GOLD_DUST);
        entries.accept(COPPER_DUST);

        entries.accept(TIN_ORE);
        entries.accept(ALUMINIUM_ORE);
        entries.accept(LEAD_ORE);
        entries.accept(COBALT_ORE);
        entries.accept(PLATINUM_ORE);
        entries.accept(NICKEL_ORE);
        entries.accept(ZINC_ORE);
        entries.accept(SILVER_ORE);
        entries.accept(DEEPSLATE_TIN_ORE);
        entries.accept(DEEPSLATE_ALUMINIUM_ORE);
        entries.accept(DEEPSLATE_LEAD_ORE);
        entries.accept(DEEPSLATE_COBALT_ORE);
        entries.accept(DEEPSLATE_PLATINUM_ORE);
        entries.accept(DEEPSLATE_NICKEL_ORE);
        entries.accept(DEEPSLATE_ZINC_ORE);
        entries.accept(DEEPSLATE_SILVER_ORE);
        entries.accept(RAW_TIN_BLOCK);
        entries.accept(RAW_ALUMINIUM_BLOCK);
        entries.accept(RAW_LEAD_BLOCK);
        entries.accept(RAW_COBALT_BLOCK);
        entries.accept(RAW_PLATINUM_BLOCK);
        entries.accept(RAW_NICKEL_BLOCK);
        entries.accept(RAW_ZINC_BLOCK);
        entries.accept(RAW_SILVER_BLOCK);
        entries.accept(TIN_BLOCK);
        entries.accept(ALUMINIUM_BLOCK);
        entries.accept(LEAD_BLOCK);
        entries.accept(COBALT_BLOCK);
        entries.accept(PLATINUM_BLOCK);
        entries.accept(NICKEL_BLOCK);
        entries.accept(ZINC_BLOCK);
        entries.accept(SILVER_BLOCK);
        entries.accept(STEEL_BLOCK);
        entries.accept(BRASS_BLOCK);
        entries.accept(BRONZE_BLOCK);
        entries.accept(WHITE_GOLD_BLOCK);
        entries.accept(ELECTRUM_BLOCK);
        entries.accept(INVAR_BLOCK);
    }
}
