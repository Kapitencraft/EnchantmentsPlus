package net.kapitencraft.enchantments_plus.mixin.classes.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.kapitencraft.enchantments_plus.data_gen.ModEnchantments;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin {

    @ModifyExpressionValue(method = "aiStep", at = @At(value = "CONSTANT", args = "floatValue=0.2"))
    private float implementLightWeight(float original) {
        LocalPlayer player = (LocalPlayer) (Object) this;
        ItemStack useItem = player.getUseItem();
        int level = useItem.getEnchantmentLevel(player.level().registryAccess().holderOrThrow(ModEnchantments.LIGHT_WEIGHT));
        return Math.min(original + level * .16f, 1f);
    }
}
