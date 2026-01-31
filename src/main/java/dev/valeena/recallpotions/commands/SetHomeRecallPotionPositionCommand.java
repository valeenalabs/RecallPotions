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
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import dev.valeena.RecallPotions;
import dev.valeena.RecallPotionsConfig;
import dev.valeena.components.HomeRecallPosition;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class SetHomeRecallPotionPositionCommand extends AbstractPlayerCommand {
	public SetHomeRecallPotionPositionCommand() {
		super(RecallPotions.getConfig().getCommandName(), "Set the position to teleport to when using a Home Recall Potion");
		//addAliases("srecallpos", "srp", "srpos", "recallpos", "setrecall");
		requirePermission(HytalePermissions.fromCommand("recall_potions.setrecallpos"));
	}

	@Override
	protected void execute(
			@NonNullDecl CommandContext ctx,
			@NonNullDecl Store<EntityStore> store,
			@NonNullDecl Ref<EntityStore> ref,
			@NonNullDecl PlayerRef playerRef,
			@NonNullDecl World world)
	{
		Player player = store.getComponent(ref, Player.getComponentType());
		TransformComponent transformComponent = store.getComponent(ref, TransformComponent.getComponentType());
		HomeRecallPosition respawnPos = store.ensureAndGetComponent(ref, RecallPotions.get().getHomeRecallPositionComponentType());
		if (transformComponent != null) {
			respawnPos.set(transformComponent.getTransform());
		}
		var message = Message.raw("Your recall position has been set!");
		assert player != null;
		player.sendMessage(message);
	}

}
