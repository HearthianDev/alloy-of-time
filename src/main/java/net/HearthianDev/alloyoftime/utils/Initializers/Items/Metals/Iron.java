package net.HearthianDev.alloyoftime.utils.Initializers.Items.Metals;

import net.HearthianDev.alloyoftime.utils.Initializers.Items.Register;
import net.minecraft.item.Item;

public class Iron {
    public static final Item IRON_DUST;

    public static void init() {
        Register.item("iron_dust", IRON_DUST);
    }

    static {
        IRON_DUST = new Item(new Item.Settings());
    }
}
