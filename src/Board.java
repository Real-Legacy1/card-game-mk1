import java.util.ArrayList;

public class Board {
    Deck deck;
    Player p1, p2;

    // Cards currently played on the board
    ArrayList<Card> p1Cards = new ArrayList<>();
    ArrayList<Card> p2Cards = new ArrayList<>();

    ArrayList<Card> discardPile = new ArrayList<>();

    boolean gameWon = false;

    public Board(Deck deck, Player p1, Player p2) {
        this.deck = deck;
        this.p1 = p1;
        this.p2 = p2;
    }

    public void addCardP1(String cardName, CardType ct) {
        Card c = CardDatabase.createCard(cardName);
        p1Cards.add(c);
    }

    public void addCardP2(String cardName) {
        Card c = CardDatabase.createCard(cardName);
        p2Cards.add(c);
    }

    // Remove a card from Player 1's board area
    public Card removeCardP1(String cardName) {
        for (int x = 0; x < p1Cards.size(); x++) {
            if (p1Cards.get(x).getName().equals(cardName)) {
                return p1Cards.remove(x);
            }
        }

        return null;
    }

    // Remove a card from Player 2's board area
    public Card removeCardP2(String cardName) {
        for (int x = 0; x < p2Cards.size(); x++) {
            if (p2Cards.get(x).getName().equals(cardName)) {
                return p2Cards.remove(x);
            }
        }

        return null;
    }

    // Player 1 plays a card from hand onto their side of the board
    public void p1PlayCardFromHand(String cardName) {
        for (int x = 0; x < p1.hand.handArray.size(); x++) {
            if (p1.hand.handArray.get(x).getName().equals(cardName)) {
                Card playedCard = p1.hand.handArray.remove(x);
                p1Cards.add(playedCard);
                return;
            }
        }
    }

    // Player 2 plays a card from hand onto their side of the board
    public void p2PlayCardFromHand(String cardName) {
        for (int x = 0; x < p2.hand.handArray.size(); x++) {
            if (p2.hand.handArray.get(x).getName().equals(cardName)) {
                Card playedCard = p2.hand.handArray.remove(x);
                p2Cards.add(playedCard);
                return;
            }
        }
    }

    // Player 1 steals a random card from Player 2's BOARD, not hand
    public void p1stealRandomCard() {
        if (p2Cards.isEmpty()) {
            return;
        }

        int rand = (int)(Math.random() * p2Cards.size());

        Card stolenCard = p2Cards.remove(rand);
        p1Cards.add(stolenCard);
    }

    // Player 2 steals a random card from Player 1's BOARD, not hand
    public void p2stealRandomCard() {
        if (p1Cards.isEmpty()) {
            return;
        }

        int rand = (int)(Math.random() * p1Cards.size());

        Card stolenCard = p1Cards.remove(rand);
        p2Cards.add(stolenCard);
    }

    // Discard card from Player 1's board
    public void discardP1BoardCard(String cardName) {
        Card removedCard = removeCardP1(cardName);

        if (removedCard != null) {
            discardPile.add(removedCard);
        }
    }

    // Discard card from Player 2's board
    public void discardP2BoardCard(String cardName) {
        Card removedCard = removeCardP2(cardName);

        if (removedCard != null) {
            discardPile.add(removedCard);
        }
    }

    public void showP1BoardCards() {
        System.out.println("Player 1 board cards:");

        for (int x = 0; x < p1Cards.size(); x++) {
            System.out.println(x + ": " + p1Cards.get(x).getName());
        }
    }

    public void showP2BoardCards() {
        System.out.println("Player 2 board cards:");

        for (int x = 0; x < p2Cards.size(); x++) {
            System.out.println(x + ": " + p2Cards.get(x).getName());
        }
    }
}