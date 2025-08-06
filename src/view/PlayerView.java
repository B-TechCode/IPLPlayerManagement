package view;

import model.Player;

import java.util.List;

public class PlayerView {

    public void showMenu() {
        System.out.println("\n--- IPL Player Management ---");
        System.out.println("1. Add Player");
        System.out.println("2. View All Players");
        System.out.println("3. Update Stats");
        System.out.println("4. View Top Scorer");
        System.out.println("5. View Top Wicket-Taker");
        System.out.println("6. Exit");
        System.out.print("Enter choice: ");
    }

    public void showPlayers(List<Player> players) {
        if (players.isEmpty()) {
            System.out.println("No players found.");
        } else {
            for (Player p : players) {
                System.out.println(p);
            }
        }
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }

    public void showTopPlayer(String type, Player player) {
        if (player != null) {
            System.out.println("Top " + type + ": " + player.getName() + " | " +
                    (type.equals("Scorer") ? "Runs: " + player.getRuns() : "Wickets: " + player.getWickets()));
        } else {
            System.out.println("No players found.");
        }
    }
}
