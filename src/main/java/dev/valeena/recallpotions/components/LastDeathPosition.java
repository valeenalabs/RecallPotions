package dev.valeena.recallpotions.components;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.Component;
import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.math.vector.Transform;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import dev.valeena.recallpotions.RecallPotions;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public class LastDeathPosition implements Component<EntityStore> {

	public static final BuilderCodec<LastDeathPosition> CODEC =
			BuilderCodec.builder(LastDeathPosition.class, LastDeathPosition::new)
					.addField(new KeyedCodec<>("X", Codec.DOUBLE),
							(data, value) -> data.x = value,
							data -> data.x)
					.addField(new KeyedCodec<>("Y", Codec.DOUBLE),
							(data, value) -> data.y = value,
							data -> data.y)
					.addField(new KeyedCodec<>("Z", Codec.DOUBLE),
							(data, value) -> data.y = value,
							data -> data.y)
					.addField(new KeyedCodec<>("Pitch", Codec.FLOAT),
							(data, value) -> data.pitch = value,
							data -> data.pitch)
					.addField(new KeyedCodec<>("Yaw", Codec.FLOAT),
							(data, value) -> data.yaw = value,
							data -> data.yaw)
					.addField(new KeyedCodec<>("Roll", Codec.FLOAT),
							(data, value) -> data.roll = value,
							data -> data.roll)
					.build();
	private double x;
	private double y;
	private double z;
	private float pitch;
	private float yaw;
	private float roll;

	public LastDeathPosition() {
	}

	public LastDeathPosition(LastDeathPosition clone) {
		this.x = clone.x;
		this.y = clone.y;
		this.z = clone.z;
		this.pitch = clone.pitch;
		this.yaw = clone.yaw;
		this.roll = clone.roll;
	}

	public static ComponentType<EntityStore, LastDeathPosition> getComponentType() {
		return RecallPotions.get().getLastDeathPositionComponentType();
	}

	public void set(Transform transform) {
		this.x = transform.getPosition().x;
		this.y = transform.getPosition().y;
		this.z = transform.getPosition().z;
		this.pitch = transform.getRotation().getPitch();
		this.yaw = transform.getRotation().getYaw();
		this.roll = transform.getRotation().getRoll();
	}

	@NullableDecl
	@Override
	public Component<EntityStore> clone() {
		return new LastDeathPosition(this);
	}

	public Transform get() {
		return new Transform(
				x,
				y,
				z,
				pitch,
				yaw,
				roll
		);
	}
}
