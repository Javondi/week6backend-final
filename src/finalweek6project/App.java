package finalweek6project;

public class App {

    public static void main(String[] args) {

        Deck deck = new Deck();
        deck.shuffle();

        Player player1 = new Player("Player 1");
        Player player2 = new Player("Player 2");

        // Deal 52 cards — alternating players
        for (int i = 0; i < 52; i++) {
            if (i % 2 == 0) {
                player1.draw(deck);
            } else {
                player2.draw(deck);
            }
        }

        // Game play (26 rounds)
        for (int i = 0; i < 26; i++) {

            Card card1 = player1.flip();
            Card card2 = player2.flip();

            System.out.println("\nRound " + (i + 1));
            System.out.print(player1.getName() + " flips: ");
            card1.describe();

            System.out.print(player2.getName() + " flips: ");
            card2.describe();

            if (card1.getValue() > card2.getValue()) {
                System.out.println("→ Player 1 wins the round!");
                player1.incrementScore();
            } else if (card2.getValue() > card1.getValue()) {
                System.out.println("→ Player 2 wins the round!");
                player2.incrementScore();
            } else {
                System.out.println("→ Tie! No points awarded.");
            }

            System.out.println("Current Score → Player 1: " + player1.getScore()
                    + " | Player 2: " + player2.getScore());
        }

        // Final results
        System.out.println("\n===== FINAL RESULTS =====");
        System.out.println("Player 1 Score: " + player1.getScore());
        System.out.println("Player 2 Score: " + player2.getScore());

        if (player1.getScore() > player2.getScore()) {
            System.out.println("Winner: Player 1!");
        } else if (player2.getScore() > player1.getScore()) {
            System.out.println("Winner: Player 2!");
        } else {
            System.out.println("The game is a DRAW!");
        }
    }
}
