package Model;

import javafx.scene.Scene;

import java.util.ArrayList;
import java.util.Objects;

public class User {
    private static ArrayList<User> allUsers = new ArrayList<>();
    String password;
    String username;
    int score = 0;
    int kills = 0;
    int killsMultipleLevel = 0;
    double accuracy = 0; // equals to (kills / allShoots)
    public int allShoots = 0;


    static User loggedInUser = null;

    public static void setLoggedInUser(User loggedInUser) {
        User.loggedInUser = loggedInUser;
    }

    public static User getLoggedInUser() {
        return loggedInUser;
    }

    public User(String password, String username) {
        this.password = password;
        this.username = username;
        allUsers.add(this);
    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }

    public static ArrayList<User> getAllUsers() {
        return allUsers;
    }

    public static User getUserByName(String username) {
        for (User user : allUsers) {
            if (Objects.equals(user.getUsername(), username)) return user;
        }
        return null;
    }

    public int getScore() {
        return score;
    }

    public void setAllShoots(int allShoots) {
        this.allShoots = allShoots;
    }

    public void setKillsMultipleLevel(int killsMultipleLevel) {
        this.killsMultipleLevel = killsMultipleLevel;
    }

    public void setAccuracy(double accuracy) {
        this.accuracy = accuracy;
    }

    public int getKillsMultipleLevel() {
        return killsMultipleLevel;
    }

    public double getAccuracy() {
        return accuracy;
    }

    public int getAllShoots() {
        return allShoots;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setKills(int kills) {
        this.kills = kills;
    }

    public int getKills() {
        return kills;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void deleteUser() {
        allUsers.remove(this);
    }
}
