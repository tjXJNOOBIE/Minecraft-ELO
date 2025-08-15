package Commands;

import API.StorageR;
import Events.JoinEvent;
import Events.RankingEvents;
import dev.tjxjnoobie.ranking.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Created by TJ on 11/22/2017.
 */
public class Legacy implements CommandExecutor {


    public boolean onCommand(CommandSender sender, Command cmd, String arg, String[] args) {
        Player player = (Player) sender;
        if (!RankingEvents.dead.contains(player)) {
            sender.sendMessage(Main.getPrefix() + "§cYou must be dead to view your legacy");
            return true;
        } else if (JoinEvent.ingame.size() <= 1) {
            runLeagacy(player);
            return false;
        }else {
            runLeagacy(player);
        }
            return false;
        }


private void runLeagacy(Player player){
    StorageR StorageR = new StorageR();
    player.sendMessage("§7§m---§r  §b§lYour Legacy §7§m---");
    int place = JoinEvent.ingame.size()+1;

    player.sendMessage("§7You came in §c#" + place + "§e §7place this match");

    if ((int) StorageR.getGradePoints(player) < 0) {
        player.sendMessage("§7You lost §c" + (int) StorageR.getGradePoints(player) * -1 + "§7 grade points");
    } else {
        player.sendMessage("§7You earned §c" + (int) StorageR.getGradePoints(player) + "§7 grade points");

    }
    player.sendMessage("§7You had §c" + StorageR.getKills(player) + "§7 kills");
    if ((int) StorageR.getBowMisses(player) ==0) {
        player.sendMessage("§7You had §c" + 0 + "%§7 bow accuracy");

    }else{
        int bowrate = (int)(((int)StorageR.getBowHits(player) * 100.0f) / (int)StorageR.getBowMisses(player));

        player.sendMessage("§7You had §c" + bowrate + "%§7 bow accuracy");

    }
    if ((int) StorageR.getSwings(player) ==0) {
        player.sendMessage("§7You had §c" + 0 + "%§7 swing accuracy");

    }else{
        int swingrate = (int)(((int)StorageR.getSwingHits(player) * 100.0f) / (int)StorageR.getSwings(player));

        player.sendMessage("§7You had §c" + swingrate + "%§7 swing accuracy");

    }
}
}
