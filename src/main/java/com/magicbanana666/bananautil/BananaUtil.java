package com.magicbanana666.bananautil;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;

/**
 * BananaUtil: the small shared library behind Hats Reinvented (Tabula models, head locating, easing, GUI entity rendering).
 */
public final class BananaUtil implements ModInitializer
{
    public static final String MOD_ID = "bananautil";
    public static final Logger LOGGER = LogUtils.getLogger();

    @Override
    public void onInitialize()
    {
    }
}
