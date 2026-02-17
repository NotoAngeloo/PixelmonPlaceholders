package me.angeloo.pixelmonplaceholders;

import com.pixelmonmod.pixelmon.spawning.LegendarySpawner;
import com.pixelmonmod.pixelmon.spawning.PixelmonSpawning;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class PixelmonPlaceholders extends JavaPlugin {

    private LegendarySpawner spawner;
    private NextLegendary nextLegendary;

    @Override
    public void onEnable() {
        // Plugin startup logic

        spawner = PixelmonSpawning.legendarySpawner;
        nextLegendary = new NextLegendary(this);

        if(Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null){
            new PixelmonExpansion(this).register();
        }

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public LegendarySpawner getSpawner(){
        return this.spawner;
    }

    public NextLegendary getNextLegendary(){
        return nextLegendary;
    }
}
