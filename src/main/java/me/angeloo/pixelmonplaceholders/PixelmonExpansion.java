package me.angeloo.pixelmonplaceholders;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class PixelmonExpansion extends PlaceholderExpansion {

    private static String cachedTime = "Loading...";

    private final NextLegendary nextLegendary;

    public PixelmonExpansion(PixelmonPlaceholders main){
        nextLegendary = main.getNextLegendary();

        Bukkit.getScheduler().runTaskTimer(main, ()->{
            cachedTime = nextLegendary.getNextLegendaryTime();
        }, 0L, 20L);

    }

    @Override
    public String getIdentifier() {
        return "pixelmon";
    }

    @Override
    public String getAuthor() {
        return "Angeloo";
    }

    @Override
    public String getVersion() {
        return "1.0";
    }

    @Override
    public String onPlaceholderRequest(Player player, String params) {

        if (params.equalsIgnoreCase("next_legendary")) {
            return cachedTime;
        }

        return null;
    }

}
