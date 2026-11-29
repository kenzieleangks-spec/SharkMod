package com.example.sharkmod;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SharkModClient implements ClientModInitializer {
    public static final String MOD_ID = "sharkmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("SharkMod berhasil dimuat!");
    }
}
