package main;

import controller.PlayerController;
import model.Player;

public class Main {
    public static void main(String[] args) {
        PlayerController controller = new PlayerController();

        controller.addPlayer(new Player(1, "Virat Kohli", "RCB", "Batsman", 640, 0));
        controller.addPlayer(new Player(2, "Jasprit Bumrah", "MI", "Bowler", 120, 21));
        controller.addPlayer(new Player(3, "MS Dhoni", "CSK", "Wicketkeeper", 350, 2));

        controller.displayAllPlayers();
        controller.displayTopScorer();
        controller.displayTopWicketTaker();
    }
}
