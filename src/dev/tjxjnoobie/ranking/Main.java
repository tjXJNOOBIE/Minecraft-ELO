package dev.tjxjnoobie.ranking;

import API.MySQL;
import API.StatsR;
import Commands.Legacy;
import Events.JoinEvent;
import Events.QuitEvent;
import Events.RankingEvents;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Created by TJ on 7/1/2017.
 */
public class Main extends JavaPlugin{
    private static String prefix = ChatColor.translateAlternateColorCodes('&', "&cELO&8 » &7");

    public void onEnable(){
        getCommand("grade").setExecutor(new Commands.Grade());
        getCommand("ranking").setExecutor(new Commands.Grade());
        getCommand("legacy").setExecutor(new Legacy());
        Bukkit.getServer().getPluginManager().registerEvents(new JoinEvent(), this);
        Bukkit.getServer().getPluginManager().registerEvents(new RankingEvents(), this);
        Bukkit.getServer().getPluginManager().registerEvents(new QuitEvent(), this);
        MySQL.setDefualtRating();
        MySQL.setSGFile();
        MySQL.getRatingFile();
        MySQL.getSgFile();
        MySQL.readRatingFiles();
        MySQL.readSGFiles();
        MySQL.connect();
        MySQL.connectSG();
        MySQL.createGameIDTable();
        MySQL.createUHCStatsTable();


    }

    public void onDisable(){
        StatsR.setRanks("rating","ELO");
        MySQL.close();
    }
    public static String getPrefix(){
        return prefix;
    }
}
