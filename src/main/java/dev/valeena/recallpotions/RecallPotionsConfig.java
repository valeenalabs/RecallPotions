package dev.valeena.recallpotions;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;

public class RecallPotionsConfig {
	public static final BuilderCodec<RecallPotionsConfig> CODEC = BuilderCodec.builder(RecallPotionsConfig.class, RecallPotionsConfig::new)
			.append(new KeyedCodec<String>("CommandName", Codec.STRING),
					(recallPotionsConfig, value) -> recallPotionsConfig.commandName = value,
					(recallPotionsConfig) -> recallPotionsConfig.commandName).add()
			.build();

	private String commandName = "setrecallpos";

	public RecallPotionsConfig() {
	}

	public String getCommandName() {
		return commandName;
	}

	public void setCommandName(String commandName) {
		this.commandName = commandName;
	}
}
