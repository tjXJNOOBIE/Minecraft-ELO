package API;

import org.apache.commons.lang.mutable.MutableInt;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Level;

public class StorageR {
    private static Map<UUID, MutableInt> players;
    public static Map kills = new HashMap();
    public static Map deaths = new HashMap();
    public static Map played = new HashMap();
    public static Map wins = new HashMap();
    public static Map streak = new HashMap();
    public static Map losses = new HashMap();
    public static Map bowhits = new HashMap();
    public static Map bowmisses = new HashMap();
    public static Map swings = new HashMap();
    public static Map swinghits = new HashMap();
    public static Map dmgtaken = new HashMap();
    public static Map dmggiven = new HashMap();
    public static Map chest = new HashMap();
    public static Map grade = new HashMap();

    public StorageR() {
        players = new HashMap<>();
    }

    public void add(Player player) {
        kills.put(player.getName(), 0);
        played.put(player.getName(), 0);
        wins.put(player.getName(), 0);
        streak.put(player.getName(), 0);
        losses.put(player.getName(), 0);
        deaths.put(player.getName(), 0);
        bowhits.put(player.getName(), 0);
        bowmisses.put(player.getName(), 0);
        swings.put(player.getName(), 0);
        swinghits.put(player.getName(), 0);
        dmgtaken.put(player.getName(), 0);
        dmggiven.put(player.getName(), 0);
        chest.put(player.getName(), 0);
        grade.put(player.getName(), 0);

    }

    public void remove(Player player) {
        kills.remove(player.getName());
        played.remove(player.getName());
        wins.remove(player.getName());
        losses.remove(player.getName());
        deaths.remove(player.getName());
        bowhits.remove(player.getName());
        bowmisses.remove(player.getName());
        swings.remove(player.getName());
        swinghits.remove(player.getName());
        dmggiven.remove(player.getName());
        dmgtaken.remove(player.getName());
        chest.remove(player.getName());
        grade.remove(player.getName());

    }

    public void addKill(Player player) {
        kills.put(player.getName(), (int) getKills(player) + 1);
    }

    public void addDeaths(Player player) {
        deaths.put(player.getName(), (int) getDeaths(player) + 1);
    }

    public void addLosses(Player player) {
        losses.put(player.getName(), (int) getLosses(player) + 1);
    }

    public void addPlayed(Player player) {
        played.put(player.getName(), (int) getPlayed(player) + 1);
    }

    public void addStreak(Player player) {
        streak.put(player.getName(), (int) getStreak(player) + 1);
    }

    public void addWins(Player player) {
        wins.put(player.getName(), (int) getWins(player) + 1);
    }

    public void addBowMiss(Player player) {
        bowmisses.put(player.getName(), (int) getBowMisses(player) + 1);
    }

    public void addBowHit(Player player) {
        bowhits.put(player.getName(), (int) getBowHits(player) + 1);
    }

    public void addSwing(Player player) {
        swings.put(player.getName(), (int) getSwings(player) + 1);
    }

    public void addSwingHit(Player player) {
        swinghits.put(player.getName(), (int) getSwingHits(player) + 1);
    }

    public void addDmgTaken(Player player, int i) {
        dmgtaken.put(player.getName(), (int) getDmgTaken(player) + i);
    }

    public void addDmgGiven(Player player, Integer i) {
        dmggiven.put(player.getName(), (int) getDmgGiven(player) + i);
    }

    public void addChestsOpen(Player player) {
        chest.put(player.getName(), (int) getChestOpened(player) + 1);
    }

    public void addGradePoints(Player player, int d) {
        grade.put(player.getName(), (int) getGradePoints(player) + d);
    }
    public void removeGradePoints(Player player, int d) {
        grade.put(player.getName(), (int) getGradePoints(player) - d);
    }

    public Object getKills(Player player) {
        return kills.get(player.getName());
    }

    public Object getGradePoints(Player player) {
        return grade.get(player.getName());
    }

    public Object getDeaths(Player player) {
        return deaths.get(player.getName());
    }

    public Object getPlayed(Player player) {
        return played.get(player.getName());
    }

    public Object getLosses(Player player) {
        return losses.get(player.getName());
    }

    public Object getStreak(Player player) {
        return streak.get(player.getName());
    }

    public Object getWins(Player player) {
        return wins.get(player.getName());
    }

    public Object getBowMisses(Player player) {
        return bowmisses.get(player.getName());
    }

    public Object getBowHits(Player player) {
        return bowhits.get(player.getName());
    }

    public Object getSwings(Player player) {
        return swings.get(player.getName());
    }

    public Object getSwingHits(Player player) {
        return swinghits.get(player.getName());
    }

    private Object getDmgTaken(Player player) {
        return dmgtaken.get(player.getName());
    }

    public Object getDmgGiven(Player player) {
        return dmggiven.get(player.getName());
    }

    public Object getChestOpened(Player player) {
        return chest.get(player.getName());
    }


    public void update(Player p, String playername, String playeruuid) {
        Bukkit.getLogger().log(Level.INFO,p.getName() + " updated with " +getGradePoints(p));
        Grade.addGradeElo(playeruuid,(int)getGradePoints(p));
        Grade.setGrade(playeruuid,Grade.getGrade(playeruuid,"UUID"));
        if((int)getWins(p) == 0){
            Bukkit.getLogger().log(Level.INFO,p.getName()+" has left with 0 wins");
        }
        if((int)getGradePoints(p) == 0){
            Bukkit.getLogger().log(Level.INFO,p.getName()+" has left with 0 grade points");
        }
        if((int)getSwings(p) == 0){
            Bukkit.getLogger().log(Level.INFO,p.getName()+" has left with 0 swings");
        }
        if((int)getSwingHits(p) == 0){
            Bukkit.getLogger().log(Level.INFO,p.getName()+" has left with 0 swing hits");
        }
        if((int)getKills(p) == 0){
            Bukkit.getLogger().log(Level.INFO,p.getName()+" has left with 0 kills");
        }
        if((int)getLosses(p) == 0){
            Bukkit.getLogger().log(Level.INFO,p.getName()+" has left with 0 losses");
        }
        if((int)getDeaths(p) == 0){
            Bukkit.getLogger().log(Level.INFO,p.getName()+" has left with 0 deaths");
        }
        if((int)getPlayed(p) == 0){
            Bukkit.getLogger().log(Level.INFO,p.getName()+" has left with 0 played");
        }
        if((int)getBowMisses(p) == 0 || (int)getBowHits(p) == 0){
            Bukkit.getLogger().log(Level.INFO,p.getName()+" has left with 0 bow misses");
        }
        if((int)getSwings(p) == 0 || (int)getSwingHits(p) == 0){
            Bukkit.getLogger().log(Level.INFO,p.getName()+" has left with 0 played");
        }



        if((int)getWins(p)>0) {
            StatsR.addWins(playername, playeruuid, (int) getWins(p));
            Bukkit.getLogger().log(Level.INFO,p.getName()+"updated with " + getWins(p));

        }
        if((int)getBowMisses(p)>0 ||(int)getBowHits(p)>0) {
            int bowrate = (int)(((int)StatsR.getBowMisses(p.getName(), p.getUniqueId().toString(),"UUID") * 100.0f) / (int)StatsR.getBowHits(p.getName(), p.getUniqueId().toString(),"UUID"));
            StatsR.setBowAccuracy(playername,playeruuid,bowrate);

            Bukkit.getLogger().log(Level.INFO,p.getName()+"updated with " + getWins(p));

        }
        if((int)getSwings(p)>0 ||(int)getSwingHits(p)>0) {
            int swingrate = (int)(((int)StatsR.getSwingHits(p.getName(), p.getUniqueId().toString(),"UUID") * 100.0f) / (int)StatsR.getSwingsMisses(p.getName(), p.getUniqueId().toString(),"UUID"));
            StatsR.setSwingAccuracy(playername,playeruuid,swingrate);

            Bukkit.getLogger().log(Level.INFO,p.getName()+"updated with " + getWins(p));

        }
        if((int)getSwingHits(p)>0) {
            StatsR.setSwingHits(playername,playeruuid,StatsR.getSwingHits(playername,playeruuid,"UUID") +(int)getSwingHits(p));
            Bukkit.getLogger().log(Level.INFO,p.getName()+"updated with " + getSwingHits(p));
        }
        if((int)getSwings(p)>0) {
            StatsR.setSwingMisses(playername,playeruuid,StatsR.getSwingsMisses(playername,playeruuid,"UUID") +(int)getSwings(p));
            Bukkit.getLogger().log(Level.INFO,p.getName()+"updated with " + getSwings(p));
        }


        if((int)getBowMisses(p)>0) {
            StatsR.setBowMisses(playername,playeruuid,StatsR.getBowHits(playername,playeruuid,"UUID") + (int) getBowMisses(p));
            Bukkit.getLogger().log(Level.INFO,p.getName()+"updated with " + getSwingHits(p));
        }
        if((int)getBowHits(p)>0) {
            StatsR.setBowHits(playername,playeruuid,StatsR.getBowHits(playername,playeruuid,"UUID") + (int) getBowHits(p));
            Bukkit.getLogger().log(Level.INFO,p.getName()+"updated with " + getSwings(p));
        }


        if((int)getLosses(p)>0) {
            StatsR.addLosses(playername,playeruuid,(int)getLosses(p));
            Bukkit.getLogger().log(Level.INFO,p.getName()+"updated with " + getLosses(p));

        }
        if((int)getKills(p)>0) {
            StatsR.addKills(playername,playeruuid,(int)getKills(p));
            Bukkit.getLogger().log(Level.INFO,p.getName()+"updated with " + getKills(p));

        }
        if((int)getDeaths(p)>0) {
            StatsR.addDeaths(playername,playeruuid,(int) getDeaths(p));
            Bukkit.getLogger().log(Level.INFO,p.getName()+"updated with " + getDeaths(p));

        }
        if((int)getPlayed(p)>0) {
            StatsR.addGamesPlayed(playername,playeruuid,(int) getPlayed(p));
            Bukkit.getLogger().log(Level.INFO,p.getName()+"updated with " + getPlayed(p));

        }

        if((int)getStreak(p) > StatsR.getKillstreak(playername,playeruuid,"UUID")){
            StatsR.setKillstreak(playername,playeruuid,(int) getStreak(p));
            Bukkit.getLogger().log(Level.INFO,p.getName()+"updated with " + getStreak(p));

        }
        if(Grade.getGradePoints(playeruuid,"UUID")<=Grade.fminus){
            Grade.setTillNextRank(playeruuid,Grade.f-Grade.getGradePoints(playeruuid,"UUID"));
            return;
        }
        if(Grade.getGradePoints(playeruuid,"UUID")<=Grade.f){
            Grade.setTillNextRank(playeruuid,Grade.f-Grade.getGradePoints(playeruuid,"UUID"));
            return;
        }
        if(Grade.getGradePoints(playeruuid,"UUID")<=Grade.fplus){
            Grade.setTillNextRank(playeruuid,Grade.fplus-Grade.getGradePoints(playeruuid,"UUID"));
            return;
        }
        if(Grade.getGradePoints(playeruuid,"UUID")<=Grade.dminus){
            Grade.setTillNextRank(playeruuid,Grade.dminus-Grade.getGradePoints(playeruuid,"UUID"));
            return;
        }
        if(Grade.getGradePoints(playeruuid,"UUID")<=Grade.d){
            Grade.setTillNextRank(playeruuid,Grade.d-Grade.getGradePoints(playeruuid,"UUID"));
            return;
        }
        if(Grade.getGradePoints(playeruuid,"UUID")<=Grade.dplus){
            Grade.setTillNextRank(playeruuid,Grade.dplus-Grade.getGradePoints(playeruuid,"UUID"));
            return;
        }
        if(Grade.getGradePoints(playeruuid,"UUID")<=Grade.cminus){
            Grade.setTillNextRank(playeruuid,Grade.cminus-Grade.getGradePoints(playeruuid,"UUID"));
            return;
        }
        if(Grade.getGradePoints(playeruuid,"UUID")<=Grade.c){
            Grade.setTillNextRank(playeruuid,Grade.c-Grade.getGradePoints(playeruuid,"UUID"));
            return;
        }
        if(Grade.getGradePoints(playeruuid,"UUID")<=Grade.cplus){
            Grade.setTillNextRank(playeruuid,Grade.cplus-Grade.getGradePoints(playeruuid,"UUID"));
            return;
        }
        if(Grade.getGradePoints(playeruuid,"UUID")<=Grade.bminus){
            Grade.setTillNextRank(playeruuid,Grade.bminus-Grade.getGradePoints(playeruuid,"UUID"));
            return;
        }
        if(Grade.getGradePoints(playeruuid,"UUID")<=Grade.b){
            Grade.setTillNextRank(playeruuid,Grade.b-Grade.getGradePoints(playeruuid,"UUID"));
            return;
        }
        if(Grade.getGradePoints(playeruuid,"UUID")<=Grade.bplus){
            Grade.setTillNextRank(playeruuid,Grade.bplus-Grade.getGradePoints(playeruuid,"UUID"));
            return;
        }
        if(Grade.getGradePoints(playeruuid,"UUID")<=Grade.aminus){
            Grade.setTillNextRank(playeruuid,Grade.aminus-Grade.getGradePoints(playeruuid,"UUID"));
            return;
        }
        if(Grade.getGradePoints(playeruuid,"UUID")<=Grade.a){
            Grade.setTillNextRank(playeruuid,Grade.a-Grade.getGradePoints(playeruuid,"UUID"));
            return;
        }
        if(Grade.getGradePoints(playeruuid,"UUID")<=Grade.aplus){
            Grade.setTillNextRank(playeruuid,Grade.aplus-Grade.getGradePoints(playeruuid,"UUID"));
            return;
        }
        if(Grade.getGradePoints(playeruuid,"UUID")<=Grade.e){
            Grade.setTillNextRank(playeruuid,Grade.e-Grade.getGradePoints(playeruuid,"UUID"));
            return;
        }
        remove(p);
    }

    public static Map<String, String> getStatsR(String uuid){
        Map<String, String> StatsR = new HashMap<String, String>();

        MySQL.connect();

        try
        {
            Statement statement = MySQL.connection.createStatement();
            ResultSet ServerSQLRAW = statement.executeQuery("SELECT * FROM `rating` WHERE `UUID` = '"+ uuid + "';");
            if(ServerSQLRAW.next()) {
                StatsR.put("LOSSES","" + ServerSQLRAW.getInt("LOSSES"));
                StatsR.put("WINS","" + ServerSQLRAW.getInt("WINS"));
                StatsR.put("DEATHS","" + ServerSQLRAW.getInt("DEATHS"));
                StatsR.put("KILLS","" + ServerSQLRAW.getInt("KILLS"));
                StatsR.put("WINRATE","" + ServerSQLRAW.getInt("WINRATE"));
                StatsR.put("WINS","" + ServerSQLRAW.getInt("WINS"));
                StatsR.put("KDR","" + ServerSQLRAW.getDouble("KDR"));
                StatsR.put("POINTS","" + ServerSQLRAW.getInt("POINTS"));
                StatsR.put("DMGTAKEN","" + ServerSQLRAW.getInt("DMGTAKEN"));
                StatsR.put("PLAYED", "" + ServerSQLRAW.getInt("PLAYED"));
                StatsR.put("DMGGIVEN","" + ServerSQLRAW.getInt("DMGGIVEN"));
                StatsR.put("BOWACCURACY","" + ServerSQLRAW.getInt("BOWACCURACY"));
                StatsR.put("RANK","" + ServerSQLRAW.getInt("RANK"));

            }
        }
        catch (SQLException error)
        {
            Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
            String ConnectionRefusedError = error.toString();

            ConnectionRefusedError = ConnectionRefusedError.split(":")[0];

            Bukkit.getLogger().warning("Hey DEVS - " + ConnectionRefusedError);
            if (ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception") {
                Bukkit.getLogger().warning("CONNECTION REFUSED DETECTED!");
                StatsR.clear();
                StatsR = getStatsR(uuid);

            }
        }


        return StatsR;
    }
}




