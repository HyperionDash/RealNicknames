package com.nitron.nickname.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.nitron.nickname.RealNickname;
import com.nitron.nickname.cca.entity.PlayerNickComponent;
import com.nitron.nickname.config.RealNicknameConfig;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Player.class)
public class PlayerMixin {
    @ModifyReturnValue(method = "getDisplayName", at = @At("RETURN"))
    private Component nickname$getNickname(Component original){
        Player player = ((Player) (Object) this);
        PlayerNickComponent component = PlayerNickComponent.KEY.get(player);

        if(component.isHasNickname()) {
            if (component.isHasColor() && RealNicknameConfig.showColor) {
                return Component.literal(component.getNickname()).setStyle(Style.EMPTY.withColor(RealNickname.convertToHex(component.getColor())));
            } else {
                return Component.literal(component.getNickname());
            }
        }
        return original;
    }
}
