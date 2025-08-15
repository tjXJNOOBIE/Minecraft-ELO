package Events;

import API.Grade;
import API.StatsR;
import API.StorageR;
import API.StorageR;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.logging.Level;

/**
 * Created by TJ on 7/17/2017.
 */
public class QuitEvent implements Listener{

    @EventHandler
    public void onQuit(PlayerQuitEvent e) {
        Player p = e.getPlayer();
        String playeruuid = p.getUniqueId().toString();
        String playername = p.getName();
        StorageR storage = new StorageR();
        storage.update(p,playername,playeruuid);
    }
}




