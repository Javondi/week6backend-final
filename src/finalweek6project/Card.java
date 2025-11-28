package finalweek6project;

public class Card {

    private int value;   // 2–14 (Ace = 14)
    private String name; // e.g., “Ace of Hearts”

    public Card(int value, String name) {
        this.value = value;
        this.name = name;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // describe() prints the card details
    public void describe() {
        System.out.println(name + " (Value: " + value + ")");
    }
}
