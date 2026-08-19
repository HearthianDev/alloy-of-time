package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.item.Item;

public class Copper {
    public static final Item COPPER_DUST;

    public static void init() {
        Register.item("copper_dust", COPPER_DUST);
    }

    static {
        COPPER_DUST = new Item(new Item.Settings());
    }
}
