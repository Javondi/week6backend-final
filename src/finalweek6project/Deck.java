package finalweek6project;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {

    private List<Card> cards = new ArrayList<>();

    public Deck() {
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] names = {"", "", "Two", "Three", "Four", "Five", "Six", "Seven", 
                          "Eight", "Nine", "Ten", "Jack", "Queen", "King", "Ace"};

        // Create 52 cards
        for (String suit : suits) {
            for (int i = 2; i <= 14; i++) {
                String cardName = names[i] + " of " + suit;
                cards.add(new Card(i, cardName));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public Card draw() {
        return cards.remove(0); // removes and returns top card
    }
}
