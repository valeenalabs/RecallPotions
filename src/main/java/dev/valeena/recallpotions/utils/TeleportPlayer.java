package dev.valeena.recallpotions.utils;

import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.math.vector.Transform;
import com.hypixel.hytale.server.core.modules.entity.teleport.Teleport;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

public class TeleportPlayer {
	public static void teleportPlayer(CommandBuffer<EntityStore> commandBuffer, Ref<EntityStore> ref, Store<EntityStore> store, World targetWorld, Transform transform) {
		Teleport teleport = Teleport.createForPlayer(targetWorld, transform);
		commandBuffer.addComponent(ref, Teleport.getComponentType(), teleport);
	}
}
