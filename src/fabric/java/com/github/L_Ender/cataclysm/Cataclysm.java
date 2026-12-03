package com.github.L_Ender.cataclysm;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Fabric 26.1 port entrypoint. Mirrors {@code Cataclysm.java} from the Forge tree.
 *
 * Personal use only: upstream (L_Ender's Cataclysm) is CC BY-NC-ND 4.0 and
 * forbids redistribution of ports. Keep this fork private.
 */
public class Cataclysm implements ModInitializer {

    public static final String MOD_ID = "cataclysm";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Cataclysm {} bootstrapping on Fabric 26.1", MOD_ID);
    }
}
