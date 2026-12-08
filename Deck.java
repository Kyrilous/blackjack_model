import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;



public class Deck {
    private final List<Card> cards = new ArrayList<>();
    private final Random random;

    public Deck(int numDecks, Random random) {
        this.random = random;
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};
        int[] values = {2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10, 11};

        for(int d = 0; d < numDecks; d++){
            for(int suit = 0; suit < 4; suit++){
                for(int i = 0; i < ranks.length; i++){
                    cards.add(new Card(ranks[i], values[i]));
                }
            }
        }
        shuffle();
    }

    public void shuffle() {
        Collections.shuffle(cards, random);
    }

    public Card draw() {
        return cards.remove(cards.size() - 1);
    }

    public int cardsLeft() {
        return cards.size();
    }
}
