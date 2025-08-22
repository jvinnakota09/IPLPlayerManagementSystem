package controller;

import java.util.ArrayList;
import java.util.List;
import model.Player;
import view.PlayerView;

public class PlayerController {
    private List<Player> players = new ArrayList<>();
    private PlayerView view = new PlayerView();

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void updatePlayerStats(int id, int runs, int wickets) {
        for (Player player : players) {
            if (player.getId() == id) {
                player.setRuns(runs);
                player.setWickets(wickets);
            }
        }
    }

    public void displayAllPlayers() {
        for (Player player : players) {
            view.printPlayerDetails(player);
        }
    }

    public void displayTopScorer() {
        Player top = null;
        for (Player player : players) {
            if (top == null || player.getRuns() > top.getRuns()) {
                top = player;
            }
        }
        System.out.println("🏆 Top Scorer:");
        view.printPlayerDetails(top);
    }

    public void displayTopWicketTaker() {
        Player top = null;
        for (Player player : players) {
            if (top == null || player.getWickets() > top.getWickets()) {
                top = player;
            }
        }
        System.out.println("🏆 Top Wicket-Taker:");
        view.printPlayerDetails(top);
    }
}
