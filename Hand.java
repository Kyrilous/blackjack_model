import java.util.List;
import java.util.ArrayList;

public class Hand {
    private final List<Card> cards = new ArrayList<>();

    public void add(Card card){
        cards.add(card);
    }

    public int total() {
        int total = 0;
        int aces = 0;

        for(Card c : cards){
            total += c.getValue();
            if(c.isAce()){
                aces++;
            }
        }

        while(total > 21 && aces > 0){
            total -= 10;
            aces--;
        }

        return total;

    }

    public boolean isBlackjack() {
        return cards.size() == 2 && total() == 21;
    }

    public boolean hasTwentyOne() {
        return total() == 21;
    }

    public boolean isBust() {
        return total() > 21;
    }

    public Card getFirstCard() {
        return cards.get(0);
    }

    @Override
    public String toString() {
        return cards + " (" + total() + ")";
    }
}
