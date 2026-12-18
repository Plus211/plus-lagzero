package com.plus.lagzero;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;

public class PlusLagZeroClient implements ClientModInitializer {
    public static final String MOD_ID = "pluslagzero";

    @Override
    public void onInitializeClient() {
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) ->
                client.execute(() -> OptionTuner.apply(client)));
    }
}
