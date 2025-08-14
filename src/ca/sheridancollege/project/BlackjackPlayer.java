package ca.sheridancollege.project;

public class BlackjackPlayer extends Player {

    private final Hand hand = new Hand();
    private int points = 4; // per deliverable

    public BlackjackPlayer(String name) {
        super(name);
    }

    public Hand getHand() { return hand; }

    public int getPoints() { return points; }

    public void losePoint() {
        if (points > 0) points--;
    }

    public boolean isEliminated() {
        return points <= 0;
    }

    public void resetHand() {
        hand.reset();
    }

    @Override
    public void play() {
        // Human gameplay is driven from the Game loop (console prompts)
    }
}
