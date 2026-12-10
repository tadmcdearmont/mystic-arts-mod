package net.mysticarts;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MysticArtsMod implements ModInitializer {
    public static final String MOD_ID = "mysticarts";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Mystic Arts Mod initialized.");
        LOGGER.info("Channel your inner peace into power.");
    }
}
