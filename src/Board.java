import java.util.ArrayList;
public class Board {
    Deck deck;
    Player p1, p2;
    ArrayList<Card> p1Cards = new ArrayList<Card>();
    ArrayList<Card> p2Cards = new ArrayList<Card>();
    ArrayList<Card> discardPile = new ArrayList<Card>();

    boolean gameWon = false;
    public Board(Deck deck, Player p1, Player p2){
       this.deck = deck;
       this.p1 =p1;
       this.p2 =p2;
    }
    public void addCardP1( String cardName){
        Card c = new Card(cardName);
        p1Cards.add(c);
    }
    public void addCardP2( String cardName){
        Card c = new Card(cardName);
        p2Cards.add(c);
    }
    public void removeCardP1(String cardName){
        for(int x = 0; x<p1Cards.size(); x++){
            if(p1Cards.get(x).getName().equals(cardName)){
                p1Cards.remove(x);
            }
        }
    }
    public void removeCardP2(String cardName){
        for(int x = 0; x<p2Cards.size(); x++){
            if(p2Cards.get(x).getName().equals(cardName)){
                p2Cards.remove(x);
            }
        }
    }
    public void p1stealRandomCard(){
        int x = p2Cards.size();
        int rand = (int)(Math.random() * x);
        if(!p2.hand.handArray.isEmpty()){
            String cardName = p2.hand.handArray.get(x).getName();
            removeCardP2(cardName);
            addCardP1(cardName);
        }
    }

    public void p2stealRandomCard(){
        int x = p1Cards.size();
        int rand = (int)(Math.random() * x);
        if(!p1.hand.handArray.isEmpty()){
            String cardName = p1.hand.handArray.get(x).getName();
            removeCardP1(cardName);
            addCardP2(cardName);
        }
    }




}
