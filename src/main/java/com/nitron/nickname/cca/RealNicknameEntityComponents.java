package com.nitron.nickname.cca;

import com.nitron.nickname.cca.entity.PlayerNickComponent;
import dev.onyxstudios.cca.api.v3.entity.EntityComponentFactoryRegistry;
import dev.onyxstudios.cca.api.v3.entity.EntityComponentInitializer;
import dev.onyxstudios.cca.api.v3.entity.RespawnCopyStrategy;

public class RealNicknameEntityComponents implements EntityComponentInitializer {
    @Override
    public void registerEntityComponentFactories(EntityComponentFactoryRegistry registry) {
        registry.registerForPlayers(PlayerNickComponent.KEY, PlayerNickComponent::new, RespawnCopyStrategy.ALWAYS_COPY);
    }
}
