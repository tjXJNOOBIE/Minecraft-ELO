package Events;

import API.Grade;
import API.StorageR;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Damageable;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.player.PlayerInteractEvent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

/**
 * Created by TJ on 7/1/2017.
 */
public class RankingEvents implements Listener {

    public static Map<org.bukkit.entity.Entity, Integer> hits = new HashMap<>();
    public static Map<org.bukkit.entity.Entity, Integer> dmgd = new HashMap<>();
    public static ArrayList<Player> dead = new ArrayList<>();
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onDeath(PlayerDeathEvent e){
        if(Bukkit.getServer().getServerId().contains("LOBBY") || Bukkit.getServer().getServerId().contains("FFA")){
            Bukkit.getLogger().log(Level.INFO,"Death event stopped - Ranking");
            return;
        }
        Player p = e.getEntity();
        Player k = e.getEntity().getKiller();
        StorageR StorageR = new StorageR();
        String playeruuid = e.getEntity().getUniqueId().toString();
        int take = 1;
        int take2 = 2;
        int take3 = 3;
        int take4 = 4;
        int take5 = 5;
        int stolenrating = Grade.getGradePoints(playeruuid,"UUID") * take / 100;
        int stolenrating2 = Grade.getGradePoints(playeruuid,"UUID")* take2 / 100;
        int stolenrating3 = Grade.getGradePoints(playeruuid,"UUID") * take3 / 100;
        int stolenrating4 = Grade.getGradePoints(playeruuid,"UUID")* take4 / 100;
        int stolenrating5 = Grade.getGradePoints(playeruuid,"UUID")* take5 / 100;
        dead.add(p);
        JoinEvent.ingame.remove(p);
            TextComponent message = new TextComponent( "§b§lClick here to view your legacy for this match" );
            message.setHoverEvent( new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("§7View legacy for "+ e.getEntity().getDisplayName()).create() ) );
            message.setClickEvent( new ClickEvent( ClickEvent.Action.RUN_COMMAND ,"/legacy" ));
            p.spigot().sendMessage(message);
            StorageR.addGradePoints(k,2);
            StorageR.removeGradePoints(p,3);
            if(p.getHealth()==20){
            StorageR.addGradePoints(k,4);
            StorageR.removeGradePoints(p,6);
            }
            if(p.getHealth()<=10){
            StorageR.addGradePoints(k,2);
            StorageR.removeGradePoints(p,4);
        }
        if(!(e.getEntity() instanceof Player)){
            StorageR.removeGradePoints(p,16);
        }
        if(Grade.getPlacementMatches(playeruuid,"UUID")==0){
                return;
        }
        if(Grade.getPlacementMatches(playeruuid,"UUID") >0){
            Grade.setPlacements(p.getUniqueId().toString(),Grade.getPlacementMatches(p.getUniqueId().toString(),"UUID") -1);

        }
        if(JoinEvent.ingame.size()<=1){
                Grade.setPlacements(JoinEvent.ingame.get(0).getUniqueId().toString(),Grade.getPlacementMatches(JoinEvent.ingame.get(0).getUniqueId().toString(),"UUID") -1);
        }
        if(JoinEvent.ingame.size()>=1){
            StorageR.addWins(p);
        }



    }

    @EventHandler
    public void onDmg(EntityDamageByEntityEvent e){
        Entity dplayer = e.getEntity();
        Entity tplayer =  e.getDamager();
        if(Bukkit.getServer().getServerId().contains("LOBBY")){

            return;

        }
        if(e.getEntity() instanceof Player){
            //hits.put(e.getDamager(),hits.get(e.getDamager())+1);
           // dmgd.put(e.getEntity(),0);

            if(e.getDamager() instanceof  Player){
                if(dmgd.containsKey(e.getEntity())){
                    hits.replace(e.getDamager(),0);
                    Bukkit.getLogger().log(Level.INFO,tplayer.getName()+" broke "+dplayer.getName() +"'s combo");
                }
            }
        }


    }




    @EventHandler
    public void onMiss(ProjectileLaunchEvent e) {
        Player shooter = (Player) e.getEntity().getShooter();
        StorageR StorageR = new StorageR();
        if (shooter.getItemInHand().getType() == Material.BOW && e.getEntity() instanceof Arrow) {
            StorageR.addBowMiss(shooter);
        } else {

            return;
        }

    }

    @EventHandler
    public void onDmgHit(EntityDamageByEntityEvent e) {


        StorageR StorageR = new StorageR();
        if (e.getDamager() instanceof Player) {

            Player player = (Player) e.getDamager();


            if (player.getItemInHand().getType() == Material.WOOD_AXE || player.getItemInHand().getType() == Material.WOOD_SWORD) {
                StorageR.addSwingHit(player);
                return;
            }
            if (player.getItemInHand().getType() == Material.STONE_AXE || player.getItemInHand().getType() == Material.STONE_SWORD) {
                StorageR.addSwingHit(player);
                return;
            }
            if (player.getItemInHand().getType() == Material.IRON_AXE || player.getItemInHand().getType() == Material.IRON_SWORD) {
                StorageR.addSwingHit(player);
                return;
            }
            if (player.getItemInHand().getType() == Material.DIAMOND_AXE || player.getItemInHand().getType() == Material.DIAMOND_SWORD) {
                StorageR.addSwingHit(player);
                return;
            }
        }
        if ((e.getDamager() instanceof Arrow)) {
            Arrow a = (Arrow) e.getDamager();
            if ((a.getShooter() instanceof Player)) {
                a.getShooter();
                Player p = (Player) a.getShooter();

                Damageable dp = (Damageable) e.getEntity();
                if ((dp instanceof Player)) {
                    Player v = (Player) dp;
                    double ptviev = dp.getHealth();
                    Integer damage = Integer.valueOf((int) e.getFinalDamage());
                    if ((!dp.isDead())) {
                        StorageR.addBowHit(p);
                    }

                }
            }
        }
    }





    @EventHandler
    public void onDmgMiss(PlayerInteractEvent e) {
        Player player = e.getPlayer();
        Action action = e.getAction();
        StorageR StorageR = new StorageR();
        if (action.equals(Action.LEFT_CLICK_AIR) || action.equals(Action.LEFT_CLICK_BLOCK)) {
            if (player.getItemInHand().getType() == Material.WOOD_AXE || player.getItemInHand().getType() == Material.WOOD_SWORD) {
                StorageR.addSwing(player);
            }
            if (player.getItemInHand().getType() == Material.STONE_AXE || player.getItemInHand().getType() == Material.STONE_SWORD) {
                StorageR.addSwing(player);
            }
            if (player.getItemInHand().getType() == Material.IRON_AXE || player.getItemInHand().getType() == Material.IRON_SWORD) {
                StorageR.addSwing(player);
            }
            if (player.getItemInHand().getType() == Material.GOLD_AXE || player.getItemInHand().getType() == Material.GOLD_SWORD) {
                StorageR.addSwing(player);
            }
            if (player.getItemInHand().getType() == Material.DIAMOND_AXE || player.getItemInHand().getType() == Material.DIAMOND_SWORD) {
                StorageR.addSwing(player);
            }
        }
    }

    public static int getHealth(Player player) {
        return (int) StrictMath.ceil(damageable(player).getHealth());
    }
    public static Damageable damageable(Player player) {
        return player;
    }

}
