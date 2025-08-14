package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BlackjackGame extends Game {

    private final Scanner scanner = new Scanner(System.in);
    private final Dealer dealer = new Dealer();
    private final BlackjackPlayer player;
    private Deck deck;

    private enum RoundOutcome { PLAYER_WINS, DEALER_WINS, TIE }

    public BlackjackGame(String gameName, String playerName) {
        super(gameName);
        this.player = new BlackjackPlayer(playerName);

        ArrayList<Player> list = new ArrayList<Player>();
        list.add(player);
        list.add(dealer);
        setPlayers(list);

        deck = new Deck();
    }

    private void newRound() {
        if (deck.remaining() < 15) {
            deck = new Deck();
        }
        player.resetHand();
        dealer.resetHand();

        // initial deal: 2 each
        player.getHand().receive(deck.deal());
        dealer.getHand().receive(deck.deal());
        player.getHand().receive(deck.deal());
        dealer.getHand().receive(deck.deal());
    }

    private void showHands(boolean revealDealer) {
        System.out.println("\n--- Current Hands ---");
        System.out.println(player.getName() + ": " + player.getHand().toPrettyList()
                + " (value: " + player.getHand().value() + ")");
        if (revealDealer) {
            System.out.println("Dealer: " + dealer.getHand().toPrettyList()
                    + " (value: " + dealer.getHand().value() + ")");
        } else {
            List<String> dealerCards = dealer.getHand().toPrettyList();
            String shown = dealerCards.isEmpty() ? "[]" : "[" + dealerCards.get(0) + ", HIDDEN]";
            System.out.println("Dealer: " + shown);
        }
    }

    private boolean askHitOrStand() {
        while (true) {
            System.out.print("Choose action: [H]it or [S]tand? ");
            String in = scanner.nextLine().trim().toLowerCase();
            if (in.startsWith("h")) return true;
            if (in.startsWith("s")) return false;
            System.out.println("Please type H or S.");
        }
    }

    private boolean askReplay() {
        while (true) {
            System.out.print("Play another round? [Y/N] ");
            String in = scanner.nextLine().trim().toLowerCase();
            if (in.startsWith("y")) return true;
            if (in.startsWith("n")) return false;
            System.out.println("Please type Y or N.");
        }
    }

    private void showPoints() {
        System.out.println("Points — " + player.getName() + ": " + player.getPoints()
                + " | Dealer: " + dealer.getPoints());
    }

    private void showRoundOutcome(RoundOutcome outcome, int pv, int dv) {
        if (outcome == RoundOutcome.PLAYER_WINS) {
            System.out.println("\nYou win this round!");
        } else if (outcome == RoundOutcome.DEALER_WINS) {
            System.out.println("\nDealer wins this round.");
        } else if (outcome == RoundOutcome.TIE) {
            System.out.println("\nThis round is a tie.");
        }
        System.out.println("Your value: " + pv + " | Dealer value: " + dv);
    }

    @Override
    public void play() {
        System.out.println("Welcome to " + getName() + ", " + player.getName() + "!");

        boolean keepPlaying = true;
        while (keepPlaying && !player.isEliminated() && !dealer.isEliminated()) {
            newRound();
            showHands(false);

            // Player turn
            boolean playerBusted = false;
            while (true) {
                if (player.getHand().isBust()) {
                    playerBusted = true;
                    break;
                }
                boolean hit = askHitOrStand();
                if (hit) {
                    player.getHand().receive(deck.deal());
                    showHands(false);
                } else {
                    break; // stand
                }
            }

            // Dealer plays & resolve
            if (!playerBusted) {
                dealer.play(deck);
            }
            showHands(true);

            int pv = player.getHand().value();
            int dv = dealer.getHand().value();

            RoundOutcome outcome;
            if (playerBusted) {
                outcome = RoundOutcome.DEALER_WINS;
                player.losePoint();
            } else if (dealer.getHand().isBust()) {
                outcome = RoundOutcome.PLAYER_WINS;
                dealer.losePoint();
            } else if (pv > dv) {
                outcome = RoundOutcome.PLAYER_WINS;
                dealer.losePoint();
            } else if (dv > pv) {
                outcome = RoundOutcome.DEALER_WINS;
                player.losePoint();
            } else {
                outcome = RoundOutcome.TIE;
            }

            showRoundOutcome(outcome, pv, dv);
            showPoints();

            if (player.isEliminated() || dealer.isEliminated()) break;
            keepPlaying = askReplay();
        }

        declareWinner();
    }

    @Override
    public void declareWinner() {
        System.out.println("\n=== GAME OVER ===");
        if (player.isEliminated() && dealer.isEliminated()) {
            System.out.println("Both eliminated. It's a draw.");
        } else if (dealer.isEliminated()) {
            System.out.println(player.getName() + " is the final winner!");
        } else if (player.isEliminated()) {
            System.out.println("Dealer is the final winner.");
        } else {
            System.out.println("No winner determined.");
        }
    }
}
