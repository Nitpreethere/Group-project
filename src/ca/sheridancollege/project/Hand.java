package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.List;

public class Hand extends GroupOfCards {

    public Hand() {
        super(12); // logical cap; hands rarely exceed this
    }

    public void receive(PlayingCard c) {
        getCards().add(c);
    }

    public int value() {
        int total = 0;
        int aces = 0;
        for (Card c : getCards()) {
            PlayingCard pc = (PlayingCard) c;
            total += pc.getRank().getValue();
            if (pc.getRank() == PlayingCard.Rank.ACE) aces++;
        }
        // Reduce Aces from 11 to 1 as needed
        while (total > 21 && aces > 0) {
            total -= 10;
            aces--;
        }
        return total;
    }

    public boolean isBust() {
        return value() > 21;
    }

    public void reset() {
        getCards().clear();
    }

    public List<String> toPrettyList() {
        List<String> out = new ArrayList<>();
        for (Card c : getCards()) out.add(c.toString());
        return out;
    }
}
