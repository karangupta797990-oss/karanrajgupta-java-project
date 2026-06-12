import java.util.*;
class Player {
    private String name;
    private int score;

    public Player(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}


public class GameScoreboard {

    static ArrayList<Player> players = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== GAME SCOREBOARD MENU =====");
            System.out.println("1. Add Player");
            System.out.println("2. Display Scoreboard");
            System.out.println("3. Search Player");
            System.out.println("4. Update Score");
            System.out.println("5. Delete Player");
            System.out.println("6. Sort Leaderboard");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addPlayer();
                    break;
                case 2:
                    displayPlayers();
                    break;
                case 3:
                    searchPlayer();
                    break;
                case 4:
                    updateScore();
                    break;
                case 5:
                    deletePlayer();
                    break;
                case 6:
                    sortLeaderboard();
                    break;
                case 7:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);
    }

    // Add Player
    static void addPlayer() {
        System.out.print("Enter player name: ");
        sc.nextLine(); // clear buffer
        String name = sc.nextLine();

        System.out.print("Enter score: ");
        int score = sc.nextInt();

        players.add(new Player(name, score));
        System.out.println("Player added successfully!");
    }

    // Display Players
    static void displayPlayers() {
        if (players.isEmpty()) {
            System.out.println("No players found.");
            return;
        }

        System.out.println("\nRank\tName\tScore");
        int rank = 1;
        for (Player p : players) {
            System.out.println(rank++ + "\t" + p.getName() + "\t" + p.getScore());
        }
    }

    // Search Player
    static void searchPlayer() {
        System.out.print("Enter player name to search: ");
        sc.nextLine();
        String name = sc.nextLine();

        for (Player p : players) {
            if (p.getName().equalsIgnoreCase(name)) {
                System.out.println("Player Found: " + p.getName() + " Score: " + p.getScore());
                return;
            }
        }

        System.out.println("Player not found!");
    }

    // Update Score
    static void updateScore() {
        System.out.print("Enter player name: ");
        sc.nextLine();
        String name = sc.nextLine();

        for (Player p : players) {
            if (p.getName().equalsIgnoreCase(name)) {
                System.out.print("Enter new score: ");
                int newScore = sc.nextInt();
                p.setScore(newScore);
                System.out.println("Score updated!");
                return;
            }
        }

        System.out.println("Player not found!");
    }

    // Delete Player
    static void deletePlayer() {
        System.out.print("Enter player name: ");
        sc.nextLine();
        String name = sc.nextLine();

        Iterator<Player> it = players.iterator();

        while (it.hasNext()) {
            Player p = it.next();
            if (p.getName().equalsIgnoreCase(name)) {
                it.remove();
                System.out.println("Player deleted!");
                return;
            }
        }

        System.out.println("Player not found!");
    }

    // Sort Leaderboard
    static void sortLeaderboard() {
        Collections.sort(players, new Comparator<Player>() {
            public int compare(Player p1, Player p2) {
                return p2.getScore() - p1.getScore(); // Descending
            }
        });

        System.out.println("Leaderboard sorted!");
    }
}