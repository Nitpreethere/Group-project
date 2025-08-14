package ca.sheridancollege.project;

public class Dealer extends BlackjackPlayer {

    public Dealer() {
        super("Dealer");
    }

    /** Dealer hits until hand value >= 17. */
    public void play(Deck deck) {
        while (getHand().value() < 17) {
            getHand().receive(deck.deal());
        }
    }
}
