package Events;

import API.Grade;
import API.StorageR;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import net.minecraft.server.v1_8_R3.PacketPlayOutNamedEntitySpawn;
import net.minecraft.server.v1_8_R3.PacketPlayOutPlayerInfo;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_8_R3.util.CraftChatMessage;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import java.util.ArrayList;

/**
 * Created by TJ on 7/17/2017.
 */
public class JoinEvent implements Listener {

    public static ArrayList<Player> ingame = new ArrayList<>();
    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        Player player = e.getPlayer();
        String playername = player.getName();
        String playeruuid = player.getUniqueId().toString();
        StorageR StorageR=new StorageR();
        ingame.add(player);
        Grade.createPlayer(playername,playeruuid);
        StorageR.add(player);

    }
}
