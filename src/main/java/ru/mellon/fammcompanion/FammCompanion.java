package ru.mellon.fammcompanion;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(FammCompanion.MOD_ID)
public final class FammCompanion {
    public static final String MOD_ID = "fammcompanion";
    public static final Logger LOGGER = LogUtils.getLogger();

    public FammCompanion() {
        LOGGER.info("Famm Companion framework loaded.");
    }
}
