package com.nitron.nickname.cca;

import com.nitron.nickname.cca.components.PlayerNickComponent;
import org.ladysnake.cca.api.v3.entity.EntityComponentFactoryRegistry;
import org.ladysnake.cca.api.v3.entity.EntityComponentInitializer;
import org.ladysnake.cca.api.v3.entity.RespawnCopyStrategy;

public class NicknameComponents implements EntityComponentInitializer {
    @Override
    public void registerEntityComponentFactories(EntityComponentFactoryRegistry registry) {
        registry.registerForPlayers(PlayerNickComponent.KEY, PlayerNickComponent::new, RespawnCopyStrategy.ALWAYS_COPY);
    }
}
