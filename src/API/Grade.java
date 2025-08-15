package API;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandExecutor;
import org.bukkit.entity.Player;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Created by TJ on 7/1/2017.
 */
public class Grade {

    public static int fminus = 100;
    public static int f = 200;
    public static int fplus = 300;
    public static int dminus = 400;
    public static int d = 500;
    public static int dplus = 600;
    public static int cminus = 700;
    public static int c = 800;
    public static int cplus = 900;
    public static int bminus = 1000;
    public static int b = 1100;
    public static int bplus = 1200;
    public static int aminus = 1300;
    public static int a = 1400;
    public static int aplus = 1500;
    public static int e = 1700;

    public static boolean playerDoesntExists(String uuid) {
        try {

            ResultSet rs = MySQL.getResult("SELECT * FROM rating WHERE UUID='" + uuid + "'");
            if (rs.next()) {
                return rs.getString("UUID") == null;
            }
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    public static boolean playerExists(String uuid) {
        try {

            ResultSet rs = MySQL.getResult("SELECT * FROM rating WHERE UUID='" + uuid + "'");
            if (rs.next()) {
                return rs.getString("UUID") != null;
            }
            return true;
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static int getGradePoints(String usernameORuuid, String colunm) {
        Integer i = Integer.valueOf(0);
        try {

            ResultSet rs = MySQL.getSecondResult("SELECT * FROM rating WHERE "+colunm+"='" + usernameORuuid + "'");
            if ((rs.next()) && (Integer.valueOf(rs.getInt("ELO")) != null)) {
            }
            i = (rs.getInt("ELO"));
            while (rs.next()) {
                i = rs.getInt("ELO");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }


        return i;
    }

    public static void userExists() {

    }

    public static int getPlacementMatches(String usernameORuuid, String colunm) {
        int i = 0;
        try {

            ResultSet rs = MySQL.getSecondResult("SELECT * FROM rating WHERE "+colunm+"='" + usernameORuuid + "'");
            if ((rs.next()) && (Integer.valueOf(rs.getInt("PLACEMENTS")) != null)) {
            }
            i = (rs.getInt("PLACEMENTS"));
            while (rs.next()) {
                i = rs.getInt("PLACEMENTS");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }


        return i;
    }

    public static int getTillNextRank(String usernameORuuid, String colunm) {
        Integer i = Integer.valueOf(0);
        try {

            ResultSet rs = MySQL.getSecondResult("SELECT * FROM rating WHERE "+colunm+"='" + usernameORuuid + "'");
            if ((rs.next()) && (Integer.valueOf(rs.getInt("TILLNEXTRANK")) != null)) {
            }
            i = (rs.getInt("TILLNEXTRANK"));
            while (rs.next()) {
                i = rs.getInt("TILLNEXTRANK");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }


        return i;
    }
    public static int getPoints(String usernameORuuid, String colunm) {
        Integer i = Integer.valueOf(0);
        try {

            ResultSet rs = MySQL.getSecondResult("SELECT * FROM rating WHERE "+colunm+"='" + usernameORuuid + "'");
            if ((rs.next()) && (Integer.valueOf(rs.getInt("POINTS")) != null)) {
            }
            i = (rs.getInt("POINTS"));
            while (rs.next()) {
                i = rs.getInt("POINTS");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }


        return i;
    }

    public static void createPlayer(String username, String uuid) {
        Player p = Bukkit.getPlayer(username);
        String playeruuid = p.getUniqueId().toString();
        if (playerDoesntExists(playeruuid) == true) {
            MySQL.update("INSERT INTO rating (UUID, USERNAME, ELO, PLACEMENTS) VALUES ('" + uuid + "','" + username + "',600,10);");
        } else {
            if (playerExists(playeruuid) == true) {
                return;
            }
        }
    }

    public static void setGrade(String uuid, String grade) {
        MySQL.updateSG("UPDATE rating SET GRADE='" + grade + "' WHERE UUID='" + uuid + "'");

    }
    public static void setPlacements(String uuid, int placement) {
        MySQL.updateSG("UPDATE rating SET PLACEMENTS='" + placement + "' WHERE UUID='" + uuid + "'");

    }
    public static void setPoints(String uuid, int points) {
        MySQL.updateSG("UPDATE rating SET ELO='" + points + "' WHERE UUID='" + uuid + "'");

    }
    public static void setTillNextRank(String uuid, int tillnext) {
        MySQL.updateSG("UPDATE rating SET TILLNEXTRANK='" + tillnext + "' WHERE UUID='" + uuid + "'");

    }
    public static void addGradeElo( String uuid, int elo) {
        setPoints(uuid,  Integer.valueOf(getGradePoints(uuid, "UUID")) + elo);
    }
    public static void subtractGradeElo(String uuid, int elo) {
        setPoints(uuid, Integer.valueOf(getGradePoints(uuid, "UUID")) - elo);
    }


    public static String getGrade(String usernameORuuid, String colunm){

        String grade = "";
        if(getGradePoints(usernameORuuid,colunm) >= 100){
            grade = "§oF-";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 200){
            grade = "§oF";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 300){
            grade = "§oF+";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 400){
            grade = "§oD-";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 500){
            grade = "§oD";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 600){
            grade = "§oD+";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 700){
            grade = "§oC-";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 800){
            grade = "§oC";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 900){
            grade = "§oC+";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 1000){
            grade = "§oB-";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 1100){
            grade = "§oB";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 1200){
            grade = "§oB+";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 1300){
            grade = "§oA-";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 1400){
            grade = "§oA";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 1500){
            grade = "§oA+";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 1700){
            grade = "§oE";
        }
        return grade;
    }

    public static String getTillNextBar(String usernameORuuid, String colunm){

        String till = "";

        if(getTillNextRank(usernameORuuid,colunm) >= 100){
            return till = "§8[§4::::::::::::::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 95){
            return till = "§8[§a:::§4:::::::::::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 90){
            return till = "§8[§a::::§4::::::::::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 85){
            return till = "§8[§a:::::§4:::::::::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 80){
            return till = "§8[§a::::::§4::::::::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 75){
            return  till = "§8[§a:::::::§4:::::::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 60){
            return  till = "§8[§a::::::::§4::::::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 55){
            return  till = "§8[§a:::::::::§4:::::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 50){
            return  till = "§8[§a::::::::::§4::::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 45){
            return   till = "§8[§a:::::::::::§4:::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 40){
            return  till = "§8[§a::::::::::::§4::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 35){
            return   till = "§8[§a:::::::::::::§4:::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 30){
            return  till = "§8[§a::::::::::::::§4::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 25){
            return  till = "§8[§a:::::::::::::::§4:::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 20){
            return till = "§8[§a::::::::::::::::§4::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 15){
            return  till = "§8[§a:::::::::::::::::§4:::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 10){
            return  till = "§8[§a::::::::::::::::::§4::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 5){
            return  till = "§8[§a:::::::::::::::::::§4:§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) == 1){
            return till = "§8[§a::::::::::::::::::::§8]";
        }

        return "§4Error Getting Bar";
    }

    public void runQuit(Player p){

    }
}