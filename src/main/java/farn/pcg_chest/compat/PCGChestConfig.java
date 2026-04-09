package farn.pcg_chest.compat;

import net.glasslauncher.mods.gcapi3.api.ConfigEntry;
import net.glasslauncher.mods.gcapi3.api.ConfigRoot;

public class PCGChestConfig {

    @ConfigRoot(value = "pcg", visibleName = "PC Gamer Chest Setting")
    public static final Config instance = new Config();

    public static class Config {

        @ConfigEntry(name = "Enabled", description = "Note: Doesn't stop it from generate if using RetroCommand's command to generate")
        public Boolean largeChest = true;

        @ConfigEntry(name = "Gunpowder's Chest", description = "A Secret chest underneath the sign")
        public Boolean secretChest = true;

        @ConfigEntry(name = "Maximum Height", description = "Prevent game crash cause by chest generating above height limit", maxValue = Integer.MAX_VALUE, minValue = Integer.MIN_VALUE)
        public Integer maxHeight = 128;

        @ConfigEntry(name = "Minimum Height", description = "Prevent chest from generating underground", maxValue = Integer.MAX_VALUE, minValue = Integer.MIN_VALUE)
        public Integer minHeight = 63;

        @ConfigEntry(name = "Default Maximum Height", description = "Use StationAPI's World height limit")
        public Boolean stapiHighLimit = true;

    }
}
