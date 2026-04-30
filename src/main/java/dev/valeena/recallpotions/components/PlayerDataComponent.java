package dev.valeena.recallpotions.components;

import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.codec.validation.Validators;
import com.hypixel.hytale.component.Component;
import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.math.vector.Transform;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import dev.valeena.recallpotions.RecallPotions;

import javax.annotation.Nonnull;


public class PlayerDataComponent implements Component<EntityStore> {
	private Transform recallPosition;

	public static final BuilderCodec<PlayerDataComponent> CODEC =
		BuilderCodec.builder(PlayerDataComponent.class, PlayerDataComponent::new)
				.append(new KeyedCodec<>("RecallPosition", Transform.CODEC),
						(data, value) -> data.recallPosition = value,
						data -> data.recallPosition)
				.addValidator(Validators.nonNull())
				.add()
				.build();

	public PlayerDataComponent() {
		this.recallPosition = new Transform();
	}

	public PlayerDataComponent(PlayerDataComponent clone) {
			this.recallPosition = clone.recallPosition;
	}

	@Nonnull
	@Override
	public Component<EntityStore> clone() {
		return new PlayerDataComponent(this);
	}

	public Transform getRecallPosition() {
		return recallPosition;
	}

	public void setRecallPosition(Transform recallPosition) {
		this.recallPosition = recallPosition;
	}

	public static ComponentType<EntityStore,  PlayerDataComponent> getComponentType() {
		return RecallPotions.get().getPlayerDataComponentType();
	}
}
