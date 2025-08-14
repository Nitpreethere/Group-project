package ca.sheridancollege.project;

import java.util.ArrayList;

public class Deck extends GroupOfCards {

    public Deck() {
        super(52);
        build();
        shuffle();
    }

    private void build() {
        getCards().clear();
        for (PlayingCard.Suit s : PlayingCard.Suit.values()) {
            for (PlayingCard.Rank r : PlayingCard.Rank.values()) {
                getCards().add(new PlayingCard(s, r));
            }
        }
    }

    public PlayingCard deal() {
        ArrayList<Card> cards = getCards();
        if (cards.isEmpty()) return null;
        return (PlayingCard) cards.remove(cards.size() - 1);
    }

    public int remaining() {
        return getCards().size();
    }
}
