import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

import java.net.URL;
import java.util.ResourceBundle;

public class GameController implements Initializable {

    @FXML
    private ImageView dealerCard1;

    @FXML
    private ImageView dealerCard2;

    @FXML
    private HBox dealerHbox;

    @FXML
    private Button hitButton;

    @FXML
    private ImageView playerCard1;

    @FXML
    private ImageView playerCard2;

    @FXML
    private HBox playerHbox;

    @FXML
    private Button stayButton;

    @FXML
    private Text message;

    @FXML
    private Button playAgain;

    @FXML
    private VBox vbox;

    private BlackJack blackJack;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        blackJack = new BlackJack();
        newGame();
    }

    public void newGame(){
        blackJack = new BlackJack();
        resetView();
        loadingInitialCards();
    }

    public void loadingInitialCards() {

        try {
            // Dealer's Initial Card
            vbox.setVisible(false);
            dealerCard1.setImage(new Image("cards/BACK.png"));
            dealerCard2.setImage(new Image(blackJack.dealerHand.getFirst().getImagePath()));

            // Player's Initial Card
            playerCard1.setImage(new Image(blackJack.playerHand.get(0).getImagePath()));
            playerCard2.setImage(new Image(blackJack.playerHand.get(1).getImagePath()));

            Pane dealerSpacer = new Pane();
            dealerSpacer.setPrefHeight(150);
            dealerSpacer.setPrefWidth(13);

            Pane playerSpacer = new Pane();
            playerSpacer.setPrefHeight(150);
            playerSpacer.setPrefWidth(13);

            dealerHbox.getChildren().addAll(dealerCard1, dealerSpacer, dealerCard2);
            playerHbox.getChildren().addAll(playerCard1, playerSpacer, playerCard2);

        } catch(Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Hit Button Click Handler
    @FXML
    void handleHit(ActionEvent event) {
        System.out.println("Hit Button Clicked!");

        Card card = blackJack.deck.removeLast();
        blackJack.playerSum += card.getValue();
        blackJack.playerAceCount = card.isAce() ? 1 : 0;
        blackJack.playerHand.add(card);

        addPlayerCard(card);

        if(blackJack.reducePlayerAce() > 21) {
            hitButton.setDisable(true);
        }
    }

    void addPlayerCard(Card card) {
        ImageView image = new ImageView( new Image(card.getImagePath()));
        image.setFitWidth(127);
        image.setFitHeight(150);
        image.setPreserveRatio(true);

        Pane spacer = new Pane();
        spacer.setPrefWidth(13);
        spacer.setPrefHeight(150);

        playerHbox.getChildren().addAll(spacer, image);

        System.out.println("PLAYER");
        System.out.println(blackJack.playerHand);
        System.out.println(blackJack.playerSum);
        System.out.println(blackJack.playerAceCount);
    }

    // Stay Button Click Handler
    @FXML
    void handleStay(ActionEvent event) {
        System.out.println("Stay Button Clicked!");

        hitButton.setDisable(true);
        stayButton.setDisable(true);

        while(blackJack.dealerSum < 17) {
            Card card = blackJack.deck.removeLast();

            blackJack.dealerSum += card.getValue();
            blackJack.dealerAceCount += card.isAce() ? 1 : 0;
            blackJack.dealerHand.add(card);

            addDealerCard(card);
        }

        dealerCard1.setImage(new Image(blackJack.hiddenCard.getImagePath()));
        determineWinner();
    }

    void addDealerCard(Card card) {
        ImageView image = new ImageView(new Image(card.getImagePath()));
        image.setFitWidth(127);
        image.setFitHeight(150);
        image.setPreserveRatio(true);

        Pane spacer = new Pane();
        spacer.setPrefWidth(13);
        spacer.setPrefHeight(150);

        dealerHbox.getChildren().addAll(spacer, image);

        System.out.println("DEALER");
        System.out.println(blackJack.dealerHand);
        System.out.println(blackJack.dealerSum);
        System.out.println(blackJack.dealerAceCount);
    }

    void determineWinner() {
        String mes = "";

        blackJack.dealerSum = blackJack.reduceDealerAce();
        System.out.println("DEALER");
        System.out.println(blackJack.dealerSum);

        if(blackJack.playerSum > 21) {
            mes = "Player Lose!";
        } else if(blackJack.dealerSum > 21) {
            mes = "Player Win!";
        } else if(blackJack.playerSum > blackJack.dealerSum) {
            mes = "Player Win!";
        } else if(blackJack.playerSum < blackJack.dealerSum) {
            mes = "Player Lose!";
        } else {
            mes = "Tie!";
        }

        printMessage(mes);

    }

    void printMessage(String mes) {
        vbox.setVisible(true);
        message.setText(mes);
    }

    void resetView() {
        playerHbox.getChildren().clear();
        dealerHbox.getChildren().clear();

        vbox.setVisible(false);
        hitButton.setDisable(false);
        stayButton.setDisable(false);
        playAgain.setDisable(false);
    }

    @FXML
    void handlePlayAgain(ActionEvent event) {
        playAgain.setDisable(true);
        newGame();
    }
}