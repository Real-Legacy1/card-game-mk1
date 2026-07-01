public class Card {
    private String name;
    private CardType cardType;
    private String fileName;

    public Card(String name) {
        this.name = name;
        generateCard(name);
    }

    public String getName() {
        return name;
    }

    public CardType getCardType() {
        return cardType;
    }

    public String getFileName() {
        return fileName;
    }

    private void generateCard(String name) {
        switch (name.toLowerCase()) {
            case "crown":
                this.cardType = CardType.CROWN;
                this.fileName = "crown.png";
                break;

            case "prince":
                this.cardType = CardType.PRINCE;
                this.fileName = "prince.png";
                break;

            case "coercion":
                this.cardType = CardType.COERCION;
                this.fileName = "coercion.png";
                break;

            case "conspirator":
                this.cardType = CardType.CONSPIRATOR;
                this.fileName = "conspirator.png";
                break;

            default:
                throw new IllegalArgumentException("Unknown card name: " + name);
        }
    }

    @Override
    public String toString() {
        return name + " [" + cardType + "]";
    }
}