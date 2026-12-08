public class Card {
    private final String rank;
    private final String value;

    public Card(String rank, int value) {
        this.rank = rank;
        this.value = value; 
    }

    public String getRank() {
        return rank;
    }

    public String getValue() {
        return value;
    }

    public boolean isAce() {
        return rank.equals("Ace");
    }

    @Override
    public String toString() {
        return rank;
    }
}
