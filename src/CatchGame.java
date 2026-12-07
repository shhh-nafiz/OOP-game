import processing.core.PApplet;
import java.util.ArrayList;

public class CatchGame extends PApplet {

    private Basket basket;
    private final GameStats stats = new GameStats();

    
    private final ArrayList<FallingItem> items = new ArrayList<>();

    public static void main(String[] args) {
        PApplet.main("CatchGame");
    }

    public void settings() {
        size(500, 700);
    }

    public void setup() {
        basket = new Basket(width / 2f, height - 60);
        textAlign(CENTER, CENTER);
    }

    public void draw() {
        background(20, 24, 48);

        if (stats.isGameOver()) {
            showGameOver();
            return;
        }

        basket.moveTo(mouseX, width);
        spawnItems();
        updateItems();
        basket.display(this);   
        drawScore();
    }

    
    private void spawnItems() {
        if (frameCount % 30 != 0) {
            return;
        }
        float x = random(20, width - 20);
        float speed = random(2, 4) + stats.getScore() * 0.05f;
        float roll = random(1);

        FallingItem item;          
        if (roll < 0.22f) {
            item = new Bomb(x, speed);               
        } else if (roll < 0.30f) {
            item = new Heart(x, speed);             
        } else if (roll < 0.38f) {
            item = new GoldenStar(x, speed + 1);     
        } else {
            item = new Star(x, speed);               
        }
        items.add(item);
    }

    
    private void updateItems() {
        for (int i = items.size() - 1; i >= 0; i--) {
            FallingItem item = items.get(i);

            item.update();
            item.display(this);

            if (item.isCaughtBy(basket)) {
                item.onCaught(stats);
                items.remove(i);
            } else if (item.isOffScreen(height)) {
                item.onMissed(stats);
                items.remove(i);
            }
        }
    }

    private void drawScore() {
        fill(255);
        textSize(22);
        text("Score: " + stats.getScore(), 80, 30);
        text("Lives: " + stats.getLives(), width - 80, 30);
    }

    private void showGameOver() {
        fill(255);
        textSize(40);
        text("GAME OVER", width / 2f, height / 2f - 30);
        textSize(24);
        text("Final score: " + stats.getScore(), width / 2f, height / 2f + 15);
        text("Click to play again", width / 2f, height / 2f + 55);
    }

    public void mousePressed() {
        if (stats.isGameOver()) {
            items.clear();
            stats.reset();
        }
    }
}
