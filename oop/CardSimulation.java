import java.util.*;

// Card class
class Card {
    String face;
    String suit;

    public Card(String face, String suit) {
        this.face = face;
        this.suit = suit;
    }

    public String toString() {
        return face + " of " + suit;
    }
}

// Main class
public class CardSimulation {

    static String[] faces = {
        "Ace", "Deuce", "Three", "Four", "Five", "Six",
        "Seven", "Eight", "Nine", "Ten", "Jack", "Queen", "King"
    };

    static String[] suits = {
        "Hearts", "Diamonds", "Clubs", "Spades"
    };

    // Create deck
    public static Card[] createDeck() {
        Card[] deck = new Card[52];
        int k = 0;

        for (int i = 0; i < suits.length; i++) {
            for (int j = 0; j < faces.length; j++) {
                deck[k++] = new Card(faces[j], suits[i]);
            }
        }
        return deck;
    }

    // Shuffle method
    public static void shuffle(Card[] deck) {
        Random rand = new Random();

        for (int i = 0; i < deck.length; i++) {
            int j = rand.nextInt(deck.length);

            Card temp = deck[i];
            deck[i] = deck[j];
            deck[j] = temp;
        }
    }

    // Deal method
    public static void deal(Card[] deck, int n) {
        System.out.println("Dealt Cards:");
        for (int i = 0; i < n; i++) {
            System.out.println(deck[i]);
        }
    }

    public static void main(String[] args) {

        Card[] deck = createDeck();

        shuffle(deck);

        deal(deck, 5); // deal 5 cards
    }
}