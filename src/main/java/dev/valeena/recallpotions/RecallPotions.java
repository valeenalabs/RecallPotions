package dev.valeena.recallpotions;

import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.Interaction;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.core.util.Config;
import dev.valeena.recallpotions.commands.SetHomeRecallPotionPositionCommand;
import dev.valeena.recallpotions.components.HomeRecallPosition;
import dev.valeena.recallpotions.components.LastDeathPosition;
import dev.valeena.recallpotions.interactions.BedPotionRecallInteraction;
import dev.valeena.recallpotions.interactions.DeathPotionRecallInteraction;
import dev.valeena.recallpotions.interactions.HomePotionRecallInteraction;
import dev.valeena.recallpotions.interactions.SpawnPotionRecallInteraction;

import javax.annotation.Nonnull;

public class RecallPotions extends JavaPlugin {
	private static RecallPotions instance;
	private final Config<RecallPotionsConfig> configWrapper = this.withConfig("RecallPotionsConfig", RecallPotionsConfig.CODEC);
	private ComponentType<EntityStore, HomeRecallPosition> homeRecallPositionComponentType;
	private ComponentType<EntityStore, LastDeathPosition> lastDeathPositionComponentType;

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
		this.getCommandRegistry().registerCommand(new SetHomeRecallPotionPositionCommand());

		// Registering Codecs for Components
		this.homeRecallPositionComponentType = this.getEntityStoreRegistry().registerComponent(HomeRecallPosition.class, "HomeRecallPotionPosition", HomeRecallPosition.CODEC);
		this.lastDeathPositionComponentType = this.getEntityStoreRegistry().registerComponent(LastDeathPosition.class, "LastDeathPotionPosition", LastDeathPosition.CODEC);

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

	public ComponentType<EntityStore, HomeRecallPosition> getHomeRecallPositionComponentType() {
		return this.homeRecallPositionComponentType;
	}

	public ComponentType<EntityStore, LastDeathPosition> getLastDeathPositionComponentType() {
		return this.lastDeathPositionComponentType;
	}
}
