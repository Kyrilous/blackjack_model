import java.util.Random;

public class Game {
    Deck deck = new Deck(4, new Random(42));

    public void playRound(){
        Hand player = new Hand();
        Hand dealer = new Hand();
        player.add(deck.draw());
        dealer.add(deck.draw());
        player.add(deck.draw());
        dealer.add(deck.draw());

    
    }


}