package net.ixdarklord.trophypedestals.compat.render;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import net.ixdarklord.trophypedestals.compat.ResolvableProfile;
import net.ixdarklord.trophypedestals.compat.ValueInput;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public final class StatueFigure extends RemotePlayer {
    private @Nullable GameProfile skinOf;
    boolean fallFlying;
    float swimAmount;
    int fallFlyingTicks;
    @Nullable Direction bed;
    private float @Nullable [] standPose;

    private StatueFigure(ClientLevel level) {
        super(level, new GameProfile(Util.NIL_UUID, ""));
    }

    public static StatueFigure create(ClientLevel level) {
        return new StatueFigure(level);
    }

    public float @Nullable [] standPose() {
        return standPose;
    }

    void standPose(float @Nullable [] pose) {
        standPose = pose;
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        try {
            super.readAdditionalSaveData(tag);
        } catch (RuntimeException ignored) {
        }
        wear(tag, "ArmorItems", new EquipmentSlot[] {EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD});
        wear(tag, "HandItems", new EquipmentSlot[] {EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND});
        ValueInput.of(tag).read("profile", ResolvableProfile.CODEC).ifPresent(profile -> {
            skinOf = profile.gameProfile();
            profile.resolve().thenAccept(resolved -> skinOf = resolved.gameProfile());
        });
    }

    @Override
    public ResourceLocation getSkinTextureLocation() {
        return skinOf == null ? super.getSkinTextureLocation() : Minecraft.getInstance().getSkinManager().getInsecureSkinLocation(skinOf);
    }

    @Override
    public boolean isCapeLoaded() {
        return getCloakTextureLocation() != null;
    }

    @Override
    public @Nullable ResourceLocation getCloakTextureLocation() {
        return texture(MinecraftProfileTexture.Type.CAPE);
    }

    @Override
    public boolean isElytraLoaded() {
        return getElytraTextureLocation() != null;
    }

    @Override
    public @Nullable ResourceLocation getElytraTextureLocation() {
        return texture(MinecraftProfileTexture.Type.ELYTRA);
    }

    private @Nullable ResourceLocation texture(MinecraftProfileTexture.Type type) {
        if (skinOf == null) return null;
        SkinManager skins = Minecraft.getInstance().getSkinManager();
        MinecraftProfileTexture texture = skins.getInsecureSkinInformation(skinOf).get(type);
        return texture == null ? null : skins.registerTexture(texture, type);
    }

    @Override
    public String getModelName() {
        if (skinOf == null) return super.getModelName();
        MinecraftProfileTexture skin = Minecraft.getInstance().getSkinManager().getInsecureSkinInformation(skinOf).get(MinecraftProfileTexture.Type.SKIN);
        String model = skin == null ? null : skin.getMetadata("model");
        return model == null ? "default" : model;
    }

    @Override
    public boolean isModelPartShown(PlayerModelPart part) {
        return true;
    }

    void settleCape() {
        xCloakO = xo;
        yCloakO = yo;
        zCloakO = zo;
        xCloak = getX();
        yCloak = getY();
        zCloak = getZ();
    }

    private void wear(CompoundTag tag, String key, EquipmentSlot[] slots) {
        if (!tag.contains(key, Tag.TAG_LIST)) return;
        ListTag list = tag.getList(key, Tag.TAG_COMPOUND);
        for (int i = 0; i < slots.length && i < list.size(); i++) setItemSlot(slots[i], ItemStack.of(list.getCompound(i)));
    }

    @Override
    public boolean isFallFlying() {
        return fallFlying;
    }

    @Override
    public int getFallFlyingTicks() {
        return fallFlyingTicks;
    }

    @Override
    public float getSwimAmount(float partialTicks) {
        return swimAmount;
    }

    @Override
    public @Nullable Direction getBedOrientation() {
        return bed;
    }

    @Override
    public boolean isVehicle() {
        return true;
    }

    @Override
    public boolean isSpectator() {
        return false;
    }

    @Override
    public boolean isCreative() {
        return false;
    }
}
