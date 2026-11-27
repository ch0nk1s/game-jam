import zero.App;
import zero.ui.Button;
import zero.ui.Column;
import zero.ui.Label;
import zero.ui.TextField;

public class Main extends App {

    private int secret;
    private int tries;
    private boolean done;

    private Label message;
    private TextField input;

    private void newGame() {
        secret = (int) (Math.random() * 100) + 1;
        tries = 0;
        done = false;
    }

    private void guess() {
        if (done) {
            message.setText("You already won! Click New game.");
            return;
        }

        int g;
        try {
            g = Integer.parseInt(input.getText().trim());
        } catch (NumberFormatException e) {
            message.setText("Please type a whole number.");
            return;
        }
        input.setText("");
        tries++;

        if (g < secret) {
            message.setText(g + " is too low. Go higher!");
        } else if (g > secret) {
            message.setText(g + " is too high. Go lower!");
        } else {
            done = true;
            message.setText("You got it in " + tries + " tries! Click New game.");
        }
    }

    @Override
    public void settings() {
        size(400, 300);
        title("Guessing Game");
    }

    @Override
    public void setup() {
        padding(20);
        newGame();

        Label heading = new Label("Guess my number (1-100)");
        message = new Label("Type a number and click Guess.");
        input = new TextField();
        input.setPromptText("Your guess");

        Button guessButton = new Button("Guess");
        guessButton.onClick(() -> guess());

        Button newButton = new Button("New game");
        newButton.onClick(() -> {
            newGame();
            input.setText("");
            message.setText("New number picked. Take a guess!");
        });

        show(new Column(12, heading, input, guessButton, message, newButton));
    }
}