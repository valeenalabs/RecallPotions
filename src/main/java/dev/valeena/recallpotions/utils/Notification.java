package dev.valeena.recallpotions.utils;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.UUIDComponent;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.io.PacketHandler;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.util.NotificationUtil;

import java.util.Objects;
import java.util.UUID;

public class Notification {
	public static void sendSuccessNotification(InteractionData interactionData, String message) {
		var uuid = getUuid(interactionData);
		var packetHandler = getPacketHandler(uuid);
		var primaryMessage = Message.raw("Success");
		var secondaryMessage = Message.raw(message);
		var icon = new ItemStack("Weapon_Sword_Mithril", 1).toPacket();

		NotificationUtil
				.sendNotification(
						packetHandler,
						primaryMessage,
						secondaryMessage,
						icon
				);
	}

	public static void sendFailureNotification(InteractionData interactionData, String message) {
		var uuid = getUuid(interactionData);
		var packetHandler = getPacketHandler(uuid);
		var primaryMessage = Message.raw("Nope!");
		var secondaryMessage = Message.raw(message);
		var icon = new ItemStack("Deco_Bone_Skulls", 1).toPacket();

		NotificationUtil.sendNotification(
				packetHandler,
				primaryMessage,
				secondaryMessage,
				icon
		);
	}

	private static UUID getUuid(InteractionData interactionData) {
		return Objects.requireNonNull(Objects.requireNonNull(interactionData.getStore()).getComponent(Objects.requireNonNull(interactionData.getRef()), UUIDComponent.getComponentType())).getUuid();
	}

	private static PacketHandler getPacketHandler(UUID uuid) {
		return Objects.requireNonNull(Universe.get().getPlayer(uuid)).getPacketHandler();
	}
}
