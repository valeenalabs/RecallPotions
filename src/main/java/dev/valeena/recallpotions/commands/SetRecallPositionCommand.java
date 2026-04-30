package dev.valeena.recallpotions.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.modules.entity.component.TransformComponent;
import com.hypixel.hytale.server.core.permissions.HytalePermissions;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import dev.valeena.recallpotions.RecallPotions;
import dev.valeena.recallpotions.components.PlayerDataComponent;
import dev.valeena.recallpotions.utils.Notification;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class SetRecallPositionCommand extends AbstractPlayerCommand {
	public SetRecallPositionCommand() {
		super(RecallPotions.getConfig().getCommandName(), "Set the position to teleport to when using a Home Recall Potion");
		addAliases("recall", "srp", "setrecall", "recallset");
		requirePermission(HytalePermissions.fromCommand("recall_potions.setrecallpos"));
	}

	@Override
	protected void execute(
			@NonNullDecl CommandContext ctx,
			@NonNullDecl Store<EntityStore> store,
			@NonNullDecl Ref<EntityStore> ref,
			@NonNullDecl PlayerRef playerRef,
			@NonNullDecl World world) {
		Player player = store.getComponent(ref, Player.getComponentType());
		TransformComponent transformComponent = store.getComponent(ref, TransformComponent.getComponentType());
		PlayerDataComponent respawnPos = store.ensureAndGetComponent(ref, PlayerDataComponent.getComponentType());
		if (transformComponent != null) {
			respawnPos.setRecallPosition(transformComponent.getTransform());
		}
		var message = Message.raw("Your recall position has been set!");
		assert player != null;
		player.sendMessage(message);
	}

}
