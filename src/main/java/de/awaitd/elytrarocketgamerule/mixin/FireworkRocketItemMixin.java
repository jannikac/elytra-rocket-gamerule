package de.awaitd.elytrarocketgamerule.mixin;

import de.awaitd.elytrarocketgamerule.ElytraRocketGamerule;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FireworkRocketItem;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FireworkRocketItem.class)
public class FireworkRocketItemMixin {
	@Inject(method = "use", at = @At("HEAD"), cancellable = true)
	private void elytrarocketgamerule$blockElytraBoost(Level level, Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
		if (player.isFallFlying() && level instanceof ServerLevel serverLevel
				&& !serverLevel.getGameRules().get(ElytraRocketGamerule.ALLOW_ELYTRA_ROCKET_BOOSTING)) {
			((ServerPlayer) player).sendOverlayMessage(Component.literal("Elytra rocket boosting is disabled on this server."));
			cir.setReturnValue(InteractionResult.FAIL);
		}
	}
}
