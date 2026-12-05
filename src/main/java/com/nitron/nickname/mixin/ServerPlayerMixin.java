package com.nitron.nickname.mixin;

import com.nitron.nickname.RealNickname;
import com.nitron.nickname.cca.entity.PlayerNickComponent;
import com.nitron.nickname.config.RealNicknameConfig;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayer.class)
public class ServerPlayerMixin {
    @Inject(method = "initInventoryMenu", at = @At("TAIL"))
    private void nickname$onSpawn(CallbackInfo ci){
        ServerPlayer player = (ServerPlayer) (Object) this;
        nickname$updateTabList(player);
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void nickname$tick(CallbackInfo ci){
        ServerPlayer player = (ServerPlayer) (Object) this;
        nickname$updateTabList(player);
    }

    @Inject(method = "getTabListDisplayName", at = @At("TAIL"), cancellable = true)
    private void nickname$replaceNameOnTabList(CallbackInfoReturnable<Component> cir){
        ServerPlayer player = (ServerPlayer) (Object) this;
        PlayerNickComponent component = PlayerNickComponent.KEY.get(player);

        if(component.isHasNickname()){
            if (component.isHasColor() && RealNicknameConfig.showColor) {
                cir.setReturnValue(Component.literal(component.getNickname()).setStyle(Style.EMPTY.withColor(RealNickname.convertToHex(component.getColor()))));
            } else {
                cir.setReturnValue(Component.literal(component.getNickname()));
            }
        }
    }

    @Unique
    private static void nickname$updateTabList(ServerPlayer player){
        MinecraftServer server = player.getServer();

        if(server != null){
            ServerPlayer playerEntity = server.getPlayerList().getPlayer(player.getUUID());
            if(playerEntity != null){
                server.getPlayerList().broadcastAll(new ClientboundPlayerInfoUpdatePacket(ClientboundPlayerInfoUpdatePacket.Action.UPDATE_DISPLAY_NAME, playerEntity));
            }
        }
    }
}
