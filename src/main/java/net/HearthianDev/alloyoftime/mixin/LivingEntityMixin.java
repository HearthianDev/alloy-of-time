package net.HearthianDev.alloyoftime.mixin;

import net.HearthianDev.alloyoftime.Interfaces.AotPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Shadow
    public ItemStack getItemInHand(InteractionHand hand) {
        return null;
    }

    @Inject(method = "checkTotemDeathProtection", at = @At("HEAD"))
    public void awaken(DamageSource killingDamage, CallbackInfoReturnable<Boolean> cir) {
        ItemStack itemStack = null;

        for (InteractionHand hand : InteractionHand.values()) {
            ItemStack itemStack2 = this.getItemInHand(hand);
            if (!itemStack2.is(Items.TOTEM_OF_UNDYING)) continue;
            itemStack = itemStack2.copy();
            break;
        }

        if (itemStack != null && !((AotPlayer) this).aot_hasAwaken()) {
            ((AotPlayer) this).aot_awaken();
        }
    }
}
