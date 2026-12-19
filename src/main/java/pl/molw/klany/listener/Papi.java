package pl.molw.klany.listener;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import me.clip.placeholderapi.PlaceholderAPI;

/** Osobna klasa, żeby plugin działał też bez PlaceholderAPI. */
final class Papi {

    private Papi() {}

    static String apply(Player p, String text) {
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") == null) return text;
        return PlaceholderAPI.setPlaceholders(p, text);
    }
}
