package me.angeloo.pixelmonplaceholders;

import com.pixelmonmod.pixelmon.spawning.LegendarySpawner;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class NextLegendary {

    private LegendarySpawner spawner;

    public NextLegendary(PixelmonPlaceholders main){
        spawner = main.getSpawner();
    }

    public String getNextLegendaryTime(){

        long now = System.currentTimeMillis();
        long next = spawner.nextSpawnTime;
        long diff = Math.max(0, next - now);

        return formatTime(diff);
    }

    private String formatTime(long diffMillis) {

        long totalSeconds = diffMillis / 1000;

        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;

        return String.format("%02d:%02d:%02d",
                hours, minutes, seconds);
    }
}
