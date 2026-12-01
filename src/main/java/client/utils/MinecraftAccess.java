package client.utils;

import net.minecraft.client.MinecraftClient;

public interface MinecraftAccess {

    // Unique name prevents collisions with instance fields on Minecraft mixin targets.
    MinecraftClient DELUXE_CLIENT = MinecraftClient.getInstance();
}
