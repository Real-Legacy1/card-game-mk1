import java.util.ArrayList;
public class Game {
    Player p1, p2;
    Board gameBoard;
    Deck deck;
    boolean p1Active = true;
    public Game() {
        Deck deck = new Deck();
        p1 = new Player(deck);
        p2 = new Player(deck);
        gameBoard = new Board(deck, p1,p2);
    }
    public void startGame(){

    }

}
