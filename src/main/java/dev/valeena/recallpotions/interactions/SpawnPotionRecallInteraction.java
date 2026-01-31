package dev.valeena.recallpotions.interactions;

import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.math.vector.Transform;
import com.hypixel.hytale.protocol.InteractionType;
import com.hypixel.hytale.server.core.entity.InteractionContext;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.modules.entity.teleport.Teleport;
import com.hypixel.hytale.server.core.modules.interaction.interaction.CooldownHandler;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.SimpleInstantInteraction;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public class SpawnPotionRecallInteraction extends SimpleInstantInteraction {
	public static final BuilderCodec<SpawnPotionRecallInteraction> CODEC = BuilderCodec.builder(SpawnPotionRecallInteraction.class, SpawnPotionRecallInteraction::new, SimpleInstantInteraction.CODEC).build();

	@Override
	protected void firstRun(@NullableDecl InteractionType interactionType, @NullableDecl InteractionContext ctx, @NullableDecl CooldownHandler cooldownHandler) {
		if (ctx == null) return;

		Ref<EntityStore> ref = ctx.getEntity();
		if (!ref.isValid()) return;

		CommandBuffer<EntityStore> buffer = ctx.getCommandBuffer();
		if (buffer == null) return;

		Player player = buffer.getComponent(ref, Player.getComponentType());
		if (player == null) return;

		World world = buffer.getExternalData().getWorld();
		Store<EntityStore> store = buffer.getExternalData().getStore();

		Transform worldSpawnPoint = world.getWorldConfig().getSpawnProvider().getSpawnPoint(world, world.getWorldConfig().getUuid());

		if (worldSpawnPoint != null) {
			world.execute(() -> {
				Teleport teleport = Teleport.createForPlayer(world, worldSpawnPoint.getPosition(), worldSpawnPoint.getRotation());
				store.addComponent(ref, Teleport.getComponentType(), teleport);
			});
		}
	}
}
