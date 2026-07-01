public class Card {
    private final String name;
    private final CardType cardType;


    public Card(String name, CardType cardType) {
        this.name = name;
        this.cardType = cardType;
    }

    public String getName() {
        return name;
    }

    public CardType getType() {
        return cardType;
    }

    public String getImagePath() {
        return "";
    }

    public String getDescription() {
        return "";
    }

    @Override
    public String toString() {
        return name + " [" + cardType + "]";
    }
}