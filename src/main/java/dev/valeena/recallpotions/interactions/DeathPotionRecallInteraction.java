package dev.valeena.recallpotions.interactions;

import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.math.vector.Transform;
import com.hypixel.hytale.protocol.InteractionState;
import com.hypixel.hytale.protocol.InteractionType;
import com.hypixel.hytale.server.core.entity.InteractionContext;
import com.hypixel.hytale.server.core.entity.entities.player.data.PlayerDeathPositionData;
import com.hypixel.hytale.server.core.inventory.InventoryComponent;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.modules.interaction.interaction.CooldownHandler;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.SimpleInstantInteraction;
import dev.valeena.recallpotions.utils.InteractionData;
import dev.valeena.recallpotions.utils.Notification;
import dev.valeena.recallpotions.utils.TeleportPlayer;

import javax.annotation.Nonnull;

public class DeathPotionRecallInteraction extends SimpleInstantInteraction {
	public static final BuilderCodec<DeathPotionRecallInteraction> CODEC = BuilderCodec.builder(DeathPotionRecallInteraction.class, DeathPotionRecallInteraction::new, SimpleInstantInteraction.CODEC).build();

	@Override
	protected void firstRun(@Nonnull InteractionType interactionType, @Nonnull InteractionContext ctx, @Nonnull CooldownHandler cooldownHandler) {
		InteractionData interactionData = new InteractionData(ctx);

		assert interactionData.getPlayerWorldData() != null;
		var deathPositions = interactionData.getPlayerWorldData().getDeathPositions();
		if (deathPositions.isEmpty()) {
			ctx.getState().state = InteractionState.Failed;
			Notification.sendFailureNotification(interactionData,"What about... dying first?");
			assert interactionData.getRef() != null;
			assert interactionData.getStore() != null;
			var hotbar = interactionData.getCommandBuffer().getComponent(interactionData.getRef(), InventoryComponent.Hotbar.getComponentType());
			assert hotbar != null;
			hotbar.getInventory().addItemStack(new ItemStack("DeathPotionRecall", 1));
			return;
		}
		PlayerDeathPositionData lastDeath = deathPositions.getLast();

		Transform deathPosition;
		if (lastDeath == null) {
			ctx.getState().state = InteractionState.Failed;
			assert interactionData.getRef() != null;
			assert interactionData.getStore() != null;
			var inventory = interactionData.getStore().getComponent(interactionData.getRef(), InventoryComponent.Storage.getComponentType());
			assert inventory != null;
			inventory.getInventory().addItemStack(new ItemStack("DeathPotionRecall", 1));
			return;
		}

		deathPosition = lastDeath.getTransform();
		if (interactionData.getStore() != null) {
			assert interactionData.getCommandBuffer() != null;
			TeleportPlayer.teleportPlayer(interactionData.getCommandBuffer() ,interactionData.getRef(), interactionData.getStore(), interactionData.getWorld(), deathPosition);
			Notification.sendSuccessNotification(interactionData, "Teleported to your last death position");
		} else {
			ctx.getState().state = InteractionState.Failed;
		}
	}
}
