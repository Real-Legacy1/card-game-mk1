import java.util.ArrayList;

public class Deck {
    ArrayList<Card> cardlist = new ArrayList<>();
    public Deck(){

    }
    public Card draw(){
        int size = cardlist.size();
        int random =  (int)(Math.random() * size);
        Card returnCard = cardlist.get(random);
        cardlist.remove(returnCard);
        return returnCard;
    }
}
