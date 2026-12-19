package de.awaitd.elytrarocketgamerule;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;

public class ElytraRocketGamerule implements ModInitializer {
	public static final GameRule<Boolean> ALLOW_ELYTRA_ROCKET_BOOSTING = GameRuleBuilder.forBoolean(true)
			.category(GameRuleCategory.PLAYER)
			.buildAndRegister(Identifier.fromNamespaceAndPath("elytra-rocket-gamerule", "allow_elytra_rocket_boosting"));

	@Override
	public void onInitialize() {
	}
}
