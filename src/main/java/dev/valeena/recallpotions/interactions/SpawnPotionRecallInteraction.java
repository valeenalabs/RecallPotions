package dev.valeena.recallpotions.interactions;

import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.math.vector.Transform;
import com.hypixel.hytale.protocol.InteractionState;
import com.hypixel.hytale.protocol.InteractionType;
import com.hypixel.hytale.server.core.entity.InteractionContext;
import com.hypixel.hytale.server.core.inventory.InventoryComponent;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.modules.interaction.interaction.CooldownHandler;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.SimpleInstantInteraction;
import com.hypixel.hytale.server.core.universe.world.WorldConfig;
import dev.valeena.recallpotions.utils.InteractionData;
import dev.valeena.recallpotions.utils.Notification;
import dev.valeena.recallpotions.utils.TeleportPlayer;

import javax.annotation.Nonnull;
import java.util.Objects;

public class SpawnPotionRecallInteraction extends SimpleInstantInteraction {
	public static final BuilderCodec<SpawnPotionRecallInteraction> CODEC = BuilderCodec.builder(SpawnPotionRecallInteraction.class, SpawnPotionRecallInteraction::new, SimpleInstantInteraction.CODEC).build();

	@Override
	protected void firstRun(@Nonnull InteractionType interactionType, @Nonnull InteractionContext ctx, @Nonnull CooldownHandler cooldownHandler) {
		InteractionData interactionData = new InteractionData(ctx);

		WorldConfig worldConfig = Objects.requireNonNull(interactionData.getWorld()).getWorldConfig();
		Transform spawnPoint = Objects.requireNonNull(worldConfig.getSpawnProvider()).getSpawnPoint(interactionData.getWorld(), worldConfig.getUuid());

		if (spawnPoint == null) {
			ctx.getState().state = InteractionState.Failed;
			assert interactionData.getRef() != null;
			assert interactionData.getStore() != null;
			var hotbar = interactionData.getStore().getComponent(interactionData.getRef(), InventoryComponent.Storage.getComponentType());
			assert hotbar != null;
			hotbar.getInventory().addItemStack(new ItemStack("SpawnPotionRecall", 1));
			return;
		}

		assert interactionData.getStore() != null;
		assert interactionData.getCommandBuffer() != null;
		TeleportPlayer.teleportPlayer(interactionData.getCommandBuffer() ,interactionData.getRef(), interactionData.getStore(), interactionData.getWorld(), spawnPoint);
		Notification.sendSuccessNotification(interactionData, "Teleported to spawn");
	}
}
