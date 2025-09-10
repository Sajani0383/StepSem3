import java.util.Scanner;
public class P6 {
    static String getComputerChoice() {
        int choice = (int) (Math.random() * 3);
        if (choice == 0) return "rock";
        else if (choice == 1) return "paper";
        else return "scissors";
    }
    static int findWinner(String user, String comp) {
        if (user.equals(comp)) return 0;
        if ((user.equals("rock") && comp.equals("scissors")) ||
            (user.equals("paper") && comp.equals("rock")) ||
            (user.equals("scissors") && comp.equals("paper")))
            return 1;
        return -1;
    }
    static String[][] calculateStats(int userWins, int compWins, int totalGames) {
        String[][] stats = new String[2][3];
        stats[0][0] = "Player";
        stats[0][1] = String.valueOf(userWins);
        stats[0][2] = String.format("%.2f", (userWins * 100.0 / totalGames)) + "%";
        stats[1][0] = "Computer";
        stats[1][1] = String.valueOf(compWins);
        stats[1][2] = String.format("%.2f", (compWins * 100.0 / totalGames)) + "%";
        return stats;
    }
    static void displayResults(String[][] gameResults, String[][] stats, int games) {
        System.out.printf("%-10s %-12s %-12s %-10s\n", "Game", "Player", "Computer", "Winner");
        for (int i = 0; i < games; i++) {
            System.out.printf("%-10d %-12s %-12s %-10s\n",
                    i + 1, gameResults[i][0], gameResults[i][1], gameResults[i][2]);
        }
        System.out.println("\nFinal Stats:");
        System.out.printf("%-10s %-12s %-12s\n", "Name", "Wins", "Win %");
        for (int i = 0; i < stats.length; i++) {
            System.out.printf("%-10s %-12s %-12s\n", stats[i][0], stats[i][1], stats[i][2]);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of games: ");
        int games = sc.nextInt();
        sc.nextLine();
        String[][] gameResults = new String[games][3];
        int userWins = 0, compWins = 0;
        for (int i = 0; i < games; i++) {
            System.out.print("Enter your choice (rock/paper/scissors): ");
            String user = sc.nextLine().toLowerCase();
            String comp = getComputerChoice();
            int result = findWinner(user, comp);
            gameResults[i][0] = user;
            gameResults[i][1] = comp;

            if (result == 1) {
                gameResults[i][2] = "Player";
                userWins++;
            } else if (result == -1) {
                gameResults[i][2] = "Computer";
                compWins++;
            } else {
                gameResults[i][2] = "Draw";
            }
        }
        String[][] stats = calculateStats(userWins, compWins, games);
        displayResults(gameResults, stats, games);
    }
}
