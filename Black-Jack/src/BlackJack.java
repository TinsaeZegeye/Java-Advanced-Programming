import java.util.ArrayList;
import java.util.Random;

public class BlackJack {
    public ArrayList<Card> deck;

    // Dealer
    Card hiddenCard;
    ArrayList<Card> dealerHand;
    int dealerSum;
    int dealerAceCount;

    // Player
    ArrayList<Card> playerHand;
    int playerSum;
    int playerAceCount;

    BlackJack(){
        startGame();
    }

    public void startGame(){
        buildDeck();
        shuffleDeck();

        // Dealer Card Initialization
        dealerSum = 0;
        dealerAceCount = 0;
        dealerHand = new ArrayList<>();

        // Dealer's Hidden Card Assignment
        hiddenCard = deck.removeLast();
        dealerSum += hiddenCard.getValue();
        dealerAceCount += hiddenCard.isAce() ? 1 : 0;

        // Dealer's Non-Hidden Card Assignment
        Card card = deck.removeLast();
        dealerSum += card.getValue();
        dealerAceCount += card.isAce() ? 1 : 0;
        dealerHand.add(card);

        // Player Card Initialization
        playerHand = new ArrayList<>();
        playerSum = 0;
        playerAceCount = 0;

        // Player Card Assignment
        for(int i = 0; i < 2; i++){
            card = deck.removeLast();
            playerSum += card.getValue();
            playerAceCount += card.isAce() ? 1 : 0;
            playerHand.add(card);
        }

        System.out.println("DEALER");
        System.out.println(hiddenCard);
        System.out.println(dealerHand);
        System.out.println(dealerSum);
        System.out.println(dealerAceCount);

        System.out.println("PLAYER");
        System.out.println(playerHand);
        System.out.println(playerSum);
        System.out.println(playerAceCount);

    }

    public void buildDeck(){
        deck = new ArrayList<Card>();

        String[] values = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K" };
        String[] types = {"H", "S", "D", "C"};

        for(String value: values){
            for(String type: types){
                Card card = new Card(value, type);
                deck.add(card);
            }
        }

        System.out.println("BUILDING DECK");
        System.out.println(deck);
    }

    public void shuffleDeck() {
        Random random = new Random();

        for(int i = 0; i < deck.size(); i++){
            int j = random.nextInt(1, deck.size());

            deck.set(j, deck.get(i));
            deck.set(i, deck.get(j));
        }

        System.out.println("SHUFFLING");
        System.out.println(deck);
    }

    public int reducePlayerAce(){
        while(playerAceCount > 0 && playerSum > 21) {
            playerSum -= 10;
            playerAceCount--;
        }

        return playerSum;
    }

    public int reduceDealerAce(){
        while(dealerAceCount > 0 && dealerSum > 21) {
            dealerSum -= 10;
            dealerAceCount--;
        }

        return dealerSum;
    }
}
