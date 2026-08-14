package gay.badstagram.antidarkness.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AntiDarknessClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        Logger logger = LoggerFactory.getLogger("${archives_base_name}");

        logger.debug("Be Gay, Do Crime");

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            LocalPlayer player = client.player;
            logger.debug("player == null: {}", player == null);
            if (player != null) {
                MobEffectInstance effect = player.getEffect(MobEffects.DARKNESS);
                logger.debug("effect == null: {}", effect == null);

                if (effect != null) {
                    logger.debug("removing darkness effect");
                    player.removeEffect(MobEffects.DARKNESS);
                }
            }

        });
    }
}
