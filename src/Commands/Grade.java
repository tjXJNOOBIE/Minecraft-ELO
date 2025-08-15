package Commands;

import API.StatsR;
import dev.tjxjnoobie.ranking.Main;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.logging.Level;

/**
 * Created by TJ on 7/1/2017.
 */
public class Grade implements CommandExecutor{

        public boolean onCommand(CommandSender sender, Command cmd, String arg, String[] args){

            Player p = (Player)sender;

            if (cmd.getName().equalsIgnoreCase("grade")){
                if (args.length == 0) {
                    int left = API.Grade.getPlacementMatches(p.getUniqueId().toString(),"UUID");
                    if(left >0){
                        sender.sendMessage(Main.getPrefix()+"§cYou have to complete 10 placement matches to view your rank");
                        sender.sendMessage(Main.getPrefix()+"§cYou have §a" + left + " §cplacement matches left");
                        return true;
                    }
                    String playerusername = p.getName();
                    String playeruuid = p.getUniqueId().toString();
                    sender.sendMessage( "§7§m-------§8[§b§lYour Ranking§8]§7§m--------");
                    sender.sendMessage(Main.getPrefix() + "§7Grade§f: " + API.Grade.getGrade(playeruuid,"UUID"));
                    sender.sendMessage(Main.getPrefix()  + "§7Points§f: " + API.Grade.getTillNextBar(playeruuid,"UUID") + " §7(§c" + API.Grade.getTillNextRank(playeruuid,"UUID") + " points till next rank§7)");

                    return true;
                }


                if (args.length == 1) {
                    Player tp = Bukkit.getPlayer(args[0]);
                    if (tp != null) {
                        String tplayerusername = args[0];
                        String tplayeruuid = tp.getUniqueId().toString();
                        sender.sendMessage( "§7§m-------[§b§l"+tp.getDisplayName()+"§b§l Ranking]§7§m--------");
                        sender.sendMessage(Main.getPrefix() + "§7Grade§8:§f §a" + API.Grade.getGrade(tplayeruuid,"UUID"));
                        sender.sendMessage(Main.getPrefix()  + "§7Points§8: " + API.Grade.getTillNextBar(tplayeruuid,"UUID") + " §7(§c" + API.Grade.getTillNextRank(tplayeruuid,"UUID") + " points till next rank§7)");


                    } else if(!StatsR.OfflinePlayerExists(args[0])){
                        sender.sendMessage(Main.getPrefix() + ChatColor.RED+"That player has never played on §5Sonder Network");
                        Bukkit.getLogger().log(Level.INFO,"Does offline "+args[0]+" exist? "+StatsR.OfflinePlayerExists(args[0]));
                        return true;
                    } else if(StatsR.OfflinePlayerExists(args[0])){
                        sender.sendMessage( "§7§m-------[§b§l"+args[0]+"§b§l Ranking]§7§m--------");
                        sender.sendMessage(Main.getPrefix() + "Grade§8:§f §a" + API.Grade.getGrade(args[0],"USERNAME"));
                        sender.sendMessage(Main.getPrefix()  + "Points§8: " + API.Grade.getTillNextBar(args[0],"USERNAME") + " §7(§c" + API.Grade.getTillNextRank(args[0],"USERNAME") + " points till next rank§7)");
                        Bukkit.getLogger().log(Level.INFO,"Does offline "+args[0]+" exist? "+StatsR.OfflinePlayerExists(args[0]));
                    }
                }





                return false;

            }
            return false;


        }
    }

