import zero.Color;
import zero.GameApp;
import zero.ui.Button;
import zero.ui.Column;
import zero.ui.Row;

public class Main extends GameApp {

    private int ticker;
    private int secret;
    private int tries;
    private boolean done;
    private String message;

    private void newGame() {
        secret = 0;
        tries = 0;
        done = false;
        message = "Pick a number from 1 to 10.";
    }

    private void guess(int n) {
        if (done) {
            return;
        }
        if (secret == 0) {
            secret = (ticker % 10) + 1;
        }
        tries++;
        if (n < secret) {
            message = n + " is too low. Go higher!";
        } else if (n > secret) {
            message = n + " is too high. Go lower!";
        } else {
            done = true;
            message = "You got it in " + tries + " tries! Click New game.";
        }
    }

    private Button numberButton(int n) {
        Button b = new Button("" + n);
        b.onClick(() -> guess(n));
        return b;
    }

    @Override
    public void settings() {
        size(500, 200);
        title("Guessing Game");
    }

    @Override
    public void setup() {
        newGame();

        Row top = new Row(numberButton(1), numberButton(2), numberButton(3),
                numberButton(4), numberButton(5));
        Row bottom = new Row(numberButton(6), numberButton(7), numberButton(8),
                numberButton(9), numberButton(10));

        Button newButton = new Button("New game");
        newButton.onClick(() -> newGame());

        controls(new Column(8, top, bottom, newButton));
    }

    @Override
    public void update(double seconds) {
        ticker++;
    }

    @Override
    public void draw() {
        background(Color.WHITE);
        fill(Color.BLACK);
        textSize(22);
        textCentered(message, width() / 2, height() / 2);
    }
}