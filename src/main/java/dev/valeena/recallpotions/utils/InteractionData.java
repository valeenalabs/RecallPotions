package dev.valeena.recallpotions.utils;

import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.entity.InteractionContext;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.entity.entities.player.data.PlayerConfigData;
import com.hypixel.hytale.server.core.entity.entities.player.data.PlayerWorldData;
import com.hypixel.hytale.server.core.modules.entity.component.TransformComponent;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public class InteractionData {
	@NullableDecl
	private final CommandBuffer<EntityStore> commandBuffer;
	@NullableDecl
	private final World world;
	@NullableDecl
	private final Store<EntityStore> store;
	@NullableDecl
	private final Ref<EntityStore> ref;
	@NullableDecl
	private final Player player;
	@NullableDecl
	private final PlayerConfigData playerConfigData;
	@NullableDecl
	private final PlayerWorldData playerWorldData;
	@NullableDecl
	private final TransformComponent transformComponent;

	public InteractionData(InteractionContext interactionContext) {
		this.commandBuffer = interactionContext.getCommandBuffer();
		this.world = commandBuffer.getExternalData().getWorld();
		this.store = commandBuffer.getExternalData().getStore();
		this.ref = interactionContext.getEntity();
		this.player = commandBuffer.getComponent(ref, Player.getComponentType());
		this.playerConfigData = player.getPlayerConfigData();
		this.playerWorldData = playerConfigData.getPerWorldData(world.getName());
		this.transformComponent = store.getComponent(ref, TransformComponent.getComponentType());
	}

	@NullableDecl
	public CommandBuffer<EntityStore> getCommandBuffer() {
		return commandBuffer;
	}

	@NullableDecl
	public World getWorld() {
		return world;
	}

	@NullableDecl
	public Store<EntityStore> getStore() {
		return store;
	}

	@NullableDecl
	public  Ref<EntityStore> getRef() {
		return ref;
	}

	@NullableDecl
	public Player getPlayer() {
		return player;
	}

	@NullableDecl
	public PlayerConfigData getPlayerConfigData() {
		return playerConfigData;
	}

	@NullableDecl
	public PlayerWorldData getPlayerWorldData() {
		return playerWorldData;
	}

	@NullableDecl
	public TransformComponent getTransformComponent() {
		return transformComponent;
	}
}


