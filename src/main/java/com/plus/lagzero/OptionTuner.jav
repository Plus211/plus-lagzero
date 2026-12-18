package com.plus.lagzero;

import net.minecraft.client.CloudStatus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.ParticleStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class OptionTuner {
    private static final Logger LOG = LoggerFactory.getLogger(PlusLagZeroClient.MOD_ID);

    public static final int MAX_RENDER_DISTANCE = 10;
    public static final int MAX_SIMULATION_DISTANCE = 6;

    private OptionTuner() {}

    public static void apply(Minecraft mc) {
        Options o = mc.options;
        boolean changed = false;
        try {
            if (o.particles().get() != ParticleStatus.MINIMAL) {
                o.particles().set(ParticleStatus.MINIMAL);
                changed = true;
            }
            if (o.cloudStatus().get() != CloudStatus.OFF) {
                o.cloudStatus().set(CloudStatus.OFF);
                changed = true;
            }
            if (o.entityShadows().get()) {
                o.entityShadows().set(false);
                changed = true;
            }
            if (o.biomeBlendRadius().get() != 0) {
                o.biomeBlendRadius().set(0);
                changed = true;
            }
            if (o.entityDistanceScaling().get() > 0.5) {
                o.entityDistanceScaling().set(0.5);
                changed = true;
            }
            if (o.renderDistance().get() > MAX_RENDER_DISTANCE) {
                o.renderDistance().set(MAX_RENDER_DISTANCE);
                changed = true;
            }
            if (o.simulationDistance().get() > MAX_SIMULATION_DISTANCE) {
                o.simulationDistance().set(MAX_SIMULATION_DISTANCE);
                changed = true;
            }
            if (changed) {
                o.save();
                LOG.info("Plus LagZero: da ap dung cai dat giam lag.");
            }
        } catch (Throwable t) {
            LOG.warn("Plus LagZero: khong ap dung duoc mot so cai dat", t);
        }
    }
}
