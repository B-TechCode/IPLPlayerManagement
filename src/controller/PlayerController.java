package controller;

import model.Player;
import view.PlayerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PlayerController {
    private final List<Player> playerList = new ArrayList<>();
    private final PlayerView view = new PlayerView();
    private final Scanner scanner = new Scanner(System.in);
    private int nextId = 1;

    public void start() {
        int choice;
        do {
            view.showMenu();
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // clear invalid input
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {
                case 1 -> addPlayer();
                case 2 -> view.showPlayers(playerList);
                case 3 -> updateStats();
                case 4 -> view.showTopPlayer("Scorer", getTopScorer());
                case 5 -> view.showTopPlayer("Wicket-Taker", getTopWicketTaker());
                case 6 -> view.showMessage("Exiting...");
                default -> view.showMessage("Invalid choice.");
            }
        } while (choice != 6);
    }

    private void addPlayer() {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Team: ");
        String team = scanner.nextLine();
        System.out.print("Role: ");
        String role = scanner.nextLine();

        int runs = readInt("Runs: ");
        int wickets = readInt("Wickets: ");

        Player player = new Player(nextId++, name, team, role, runs, wickets);
        playerList.add(player);
        view.showMessage("Player added successfully!");
    }

    private void updateStats() {
        int id = readInt("Enter Player ID to update: ");
        Player player = findPlayerById(id);
        if (player == null) {
            view.showMessage("Player not found.");
            return;
        }

        int newRuns = readInt("New Runs: ");
        int newWickets = readInt("New Wickets: ");
        player.setRuns(newRuns);
        player.setWickets(newWickets);

        view.showMessage("Stats updated.");
    }

    private Player getTopScorer() {
        return playerList.stream()
                .max((p1, p2) -> Integer.compare(p1.getRuns(), p2.getRuns()))
                .orElse(null);
    }

    private Player getTopWicketTaker() {
        return playerList.stream()
                .max((p1, p2) -> Integer.compare(p1.getWickets(), p2.getWickets()))
                .orElse(null);
    }

    private Player findPlayerById(int id) {
        return playerList.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    private int readInt(String message) {
        int value;
        while (true) {
            System.out.print(message);
            if (scanner.hasNextInt()) {
                value = scanner.nextInt();
                scanner.nextLine(); // consume newline
                break;
            } else {
                System.out.println("Please enter a valid number.");
                scanner.next(); // clear invalid
            }
        }
        return value;
    }
}
