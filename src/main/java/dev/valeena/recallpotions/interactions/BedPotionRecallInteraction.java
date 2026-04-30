package dev.valeena.recallpotions.interactions;

import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.math.vector.Transform;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.protocol.InteractionState;
import com.hypixel.hytale.protocol.InteractionType;
import com.hypixel.hytale.server.core.entity.InteractionContext;
import com.hypixel.hytale.server.core.entity.entities.player.data.PlayerRespawnPointData;
import com.hypixel.hytale.server.core.inventory.InventoryComponent;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.modules.interaction.interaction.CooldownHandler;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.SimpleInstantInteraction;
import dev.valeena.recallpotions.utils.InteractionData;
import dev.valeena.recallpotions.utils.Notification;
import dev.valeena.recallpotions.utils.TeleportPlayer;

import javax.annotation.Nonnull;
import java.util.Objects;

public class BedPotionRecallInteraction extends SimpleInstantInteraction {
	public static final BuilderCodec<BedPotionRecallInteraction> CODEC = BuilderCodec.builder(BedPotionRecallInteraction.class, BedPotionRecallInteraction::new, SimpleInstantInteraction.CODEC).build();

	@Override
	protected void firstRun(@Nonnull InteractionType interactionType, @Nonnull InteractionContext ctx, @Nonnull CooldownHandler cooldownHandler) {
		InteractionData interactionData = new InteractionData(ctx);
		PlayerRespawnPointData[] respawnPoints = Objects.requireNonNull(interactionData.getPlayerWorldData()).getRespawnPoints();
		if (respawnPoints == null || respawnPoints.length == 0) {
			ctx.getState().state = InteractionState.Failed;
			Notification.sendFailureNotification(interactionData, "You don't even own a bed...");
			assert interactionData.getRef() != null;
			assert interactionData.getStore() != null;
			var hotbar = interactionData.getStore().getComponent(interactionData.getRef(), InventoryComponent.Hotbar.getComponentType());
			assert hotbar != null;
			hotbar.getInventory().addItemStack(new ItemStack("BedPotionRecall", 1));
			return;
		}
		PlayerRespawnPointData bed = respawnPoints[0];
		Vector3d bedPosition = bed.getRespawnPosition();
		assert interactionData.getTransformComponent() != null;
		Transform transform = new Transform(bedPosition, interactionData.getTransformComponent().getRotation());
		assert interactionData.getStore() != null;
		assert interactionData.getCommandBuffer() != null;
		TeleportPlayer.teleportPlayer(interactionData.getCommandBuffer() ,interactionData.getRef(), interactionData.getStore(), interactionData.getWorld(), transform);
		Notification.sendSuccessNotification(interactionData, "Teleported to your bed!");
	}
}
