package com.infrastructuresickos.portalpool;

import net.minecraftforge.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(PortalPool.MOD_ID)
public class PortalPool {
    public static final String MOD_ID = "portalpool";
    private static final Logger LOGGER = LogManager.getLogger();

    public PortalPool() {
        LOGGER.info("Portal Pool mod loaded.");
    }
}
