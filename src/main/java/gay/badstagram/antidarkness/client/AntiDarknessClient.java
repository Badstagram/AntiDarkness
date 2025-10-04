package gay.badstagram.antidarkness.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AntiDarknessClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        Logger logger = LoggerFactory.getLogger("${archives_base_name}");

        logger.debug("Be Gay, Do Crime");

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            ClientPlayerEntity player = client.player;
            if (player != null) {
                StatusEffectInstance darkness = player.getStatusEffect(StatusEffects.DARKNESS);

                if (darkness != null) {
                    player.removeStatusEffect(StatusEffects.DARKNESS);
                }
            }

        });
    }
}
