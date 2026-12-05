package com.nitron.nickname.cca.entity;

import com.nitron.nickname.RealNickname;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import org.ladysnake.cca.api.v3.component.ComponentKey;
import org.ladysnake.cca.api.v3.component.ComponentRegistry;
import org.ladysnake.cca.api.v3.component.sync.AutoSyncedComponent;
import org.ladysnake.cca.api.v3.component.tick.CommonTickingComponent;

public class PlayerNickComponent implements AutoSyncedComponent, CommonTickingComponent {
    public static final ComponentKey<PlayerNickComponent> KEY = ComponentRegistry.getOrCreate(ResourceLocation.fromNamespaceAndPath(RealNickname.MOD_ID, "nickname"), PlayerNickComponent.class);
    private final Player player;
    private boolean hasNickname = false;
    private String nickname = "";
    private boolean hasColor = false;
    private String color = "";

    public PlayerNickComponent(Player player) {
        this.player = player;
    }

    @Override
    public void tick() {}
    private void sync() {
        KEY.sync(this.player);
    }

    @Override
    public void readFromNbt(CompoundTag tag, HolderLookup.Provider registryLookup) {
        this.hasNickname = tag.getBooleanOr("hasNickname", false);
        this.hasColor = tag.getBooleanOr("hasColor", false);
        this.nickname = tag.getStringOr("nickname", "");
        this.color = tag.getStringOr("color", "");
    }

    @Override
    public void writeToNbt(CompoundTag tag, HolderLookup.Provider registryLookup) {
        tag.putBoolean("hasNickname", this.hasNickname);
        tag.putBoolean("hasColor", this.hasColor);
        tag.putString("nickname", this.nickname);
        tag.putString("color", this.color);
    }

    public boolean isHasNickname() {
        return hasNickname;
    }
    public void setHasNickname(boolean hasNickname) {
        this.hasNickname = hasNickname;
        this.sync();
    }
    public String getNickname() {
        return nickname;
    }
    public void setNickname(String nickname) {
        this.nickname = nickname;
        this.sync();
    }

    public boolean isHasColor() {
        return hasColor;
    }
    public void setHasColor(boolean hasColor) {
        this.hasColor = hasColor;
        this.sync();
    }
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
        this.sync();
    }
}
