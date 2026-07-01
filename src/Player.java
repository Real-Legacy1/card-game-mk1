public class Player {
    public Hand hand = new Hand();
    public Player(Deck deck){
        for(int x = 0; x < 3; x++)
            hand.handArray.add(deck.draw());

    }

}
