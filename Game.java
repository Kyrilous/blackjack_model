import java.util.Random;

public class Game {
    Deck deck = new Deck(4, new Random(42));
    int wins = 0;
    int losses = 0;
    int draws = 0;

    public void playRound(){
        Hand player = new Hand();
        Hand dealer = new Hand();
        player.add(deck.draw());
        dealer.add(deck.draw());
        player.add(deck.draw());
        dealer.add(deck.draw());

        if(dealer.isBlackjack() && player.isBlackjack()) {
            draws++;
            return;
        }
        
        if(dealer.isBlackjack()) {
            losses++;
            return;
        }       

        if(player.isBlackjack()) {
            wins++;
            return;
        }

        // Lets consider this method, as long as we are below 17, we'll always choose to hit. If we end up with 17 or more lets stand (Play like the dealer.)

        while(player.total() < 17) {
            player.add(deck.draw());
            if(player.isBust()){
                losses++;
                return;
            } 
            if(player.hasTwentyOne()){
                wins++;
                return;
            } 
        }

        while(dealer.total() < 17) {
            dealer.add(deck.draw());
            if(dealer.isBust()){
                wins++;
                return;
            } 
            if(dealer.hasTwentyOne()) {
                losses++;
                return;
            } 
        }
    }


}