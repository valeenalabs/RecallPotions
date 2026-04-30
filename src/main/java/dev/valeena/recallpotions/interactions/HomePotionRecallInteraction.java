package dev.valeena.recallpotions.interactions;

import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.math.vector.Transform;
import com.hypixel.hytale.protocol.InteractionState;
import com.hypixel.hytale.protocol.InteractionType;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.InteractionContext;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.inventory.InventoryComponent;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.inventory.container.ItemContainer;
import com.hypixel.hytale.server.core.modules.entity.teleport.Teleport;
import com.hypixel.hytale.server.core.modules.interaction.interaction.CooldownHandler;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.SimpleInstantInteraction;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import dev.valeena.recallpotions.RecallPotions;
import dev.valeena.recallpotions.components.PlayerDataComponent;
import dev.valeena.recallpotions.utils.InteractionData;
import dev.valeena.recallpotions.utils.Notification;
import dev.valeena.recallpotions.utils.TeleportPlayer;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

import javax.annotation.Nonnull;


public class HomePotionRecallInteraction extends SimpleInstantInteraction {
	public static final BuilderCodec<HomePotionRecallInteraction> CODEC = BuilderCodec.builder(HomePotionRecallInteraction.class, HomePotionRecallInteraction::new, SimpleInstantInteraction.CODEC).build();

	@Override
	protected void firstRun(@Nonnull InteractionType interactionType, @Nonnull InteractionContext ctx, @Nonnull CooldownHandler cooldownHandler) {
		InteractionData interactionData = new InteractionData(ctx);
		var player = interactionData.getPlayer();
		if (player == null) {
			ctx.getState().state = InteractionState.Skip;
			return;
		}
		assert interactionData.getStore() != null;
		assert interactionData.getRef() != null;
		PlayerDataComponent recallPos = interactionData.getStore().getComponent(interactionData.getRef(), RecallPotions.get().getPlayerDataComponentType());
		if (recallPos == null) {
			var hotbar = interactionData.getStore().getComponent(interactionData.getRef(), InventoryComponent.Hotbar.getComponentType());
			assert hotbar != null;
			hotbar.getInventory().addItemStack(new ItemStack("HomePotionRecall", 1));
			ctx.getState().state = InteractionState.Failed;
			player.sendMessage(Message.raw("You don't have a recall position yet! Set one with /srp."));
			return;
		}
		assert interactionData.getCommandBuffer() != null;
		TeleportPlayer.teleportPlayer(interactionData.getCommandBuffer() ,interactionData.getRef(),interactionData.getStore(), interactionData.getWorld(), recallPos.getRecallPosition());
		Notification.sendSuccessNotification(interactionData, "Teleported to your recall position");
	}
}
