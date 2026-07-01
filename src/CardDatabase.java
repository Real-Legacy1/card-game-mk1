import java.util.HashMap;
import java.util.Map;

public class CardDatabase {
    private static final Map<String, Card> cards = new HashMap<>();

    static {
        cards.put("crown", new Card("Crown", CardType.CROWN));
        cards.put("prince", new Card("Prince", CardType.PRINCE));
        cards.put("coercion", new Card("Coercion", CardType.COERCION));
        cards.put("conspirator", new Card("Conspirator", CardType.CONSPIRATOR));
    }

    public static Card createCard(String name) {
        Card card = cards.get(name.toLowerCase());

        if (card == null) {
            throw new IllegalArgumentException("Card not found: " + name);
        }

        return new Card(card.getName(), card.getType());
    }
}