package dev.valeena.recallpotions;

import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.Interaction;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.core.util.Config;
import dev.valeena.recallpotions.commands.SetRecallPositionCommand;
import dev.valeena.recallpotions.components.PlayerDataComponent;
import dev.valeena.recallpotions.interactions.BedPotionRecallInteraction;
import dev.valeena.recallpotions.interactions.DeathPotionRecallInteraction;
import dev.valeena.recallpotions.interactions.HomePotionRecallInteraction;
import dev.valeena.recallpotions.interactions.SpawnPotionRecallInteraction;

import javax.annotation.Nonnull;

public class RecallPotions extends JavaPlugin {
	private static RecallPotions instance;
	private final Config<RecallPotionsConfig> configWrapper = this.withConfig("RecallPotionsConfig", RecallPotionsConfig.CODEC);
	private ComponentType<EntityStore, PlayerDataComponent> playerDataComponentType;

	public RecallPotions(@Nonnull JavaPluginInit init) {
		super(init);
		instance = this;
	}

	public static RecallPotions get() {
		return instance;
	}

	public static RecallPotionsConfig getConfig() {
		return instance.configWrapper.get();
	}


	protected void setup() {
		// Ensure the config file is created if it doesn't exist
		this.configWrapper.save();

		// Registering Commands
		this.getCommandRegistry().registerCommand(new SetRecallPositionCommand());

		// Registering Codecs for Components
		this.playerDataComponentType = this.getEntityStoreRegistry().registerComponent(PlayerDataComponent.class, "PlayerDataComponent", PlayerDataComponent.CODEC);

		// ** Registering Codecs for Interactions **

		// Bed Potion Recall
		this.getCodecRegistry(Interaction.CODEC).register("BedPotionRecall", BedPotionRecallInteraction.class, BedPotionRecallInteraction.CODEC);

		// Death Potion Recall
		this.getCodecRegistry(Interaction.CODEC).register("DeathPotionRecall", BedPotionRecallInteraction.class, DeathPotionRecallInteraction.CODEC);

		// Spawn Recall Potion
		this.getCodecRegistry(Interaction.CODEC).register("SpawnPotionRecall", SpawnPotionRecallInteraction.class, SpawnPotionRecallInteraction.CODEC);

		// "Home" Recall Potion
		this.getCodecRegistry(Interaction.CODEC).register("HomePotionRecall", HomePotionRecallInteraction.class, HomePotionRecallInteraction.CODEC);
	}

	public ComponentType<EntityStore, PlayerDataComponent> getPlayerDataComponentType() {
		return this.playerDataComponentType;
	}
}
