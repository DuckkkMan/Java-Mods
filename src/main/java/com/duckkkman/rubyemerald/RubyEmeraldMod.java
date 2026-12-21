package com.duckkkman.rubyemerald;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class RubyEmeraldMod implements ModInitializer {
    public static final String MOD_ID = "ruby_emerald_expansion";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("[Ruby & Emerald Expansion] Mod successfully loaded!");
    }
}
