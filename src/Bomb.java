import processing.core.PApplet;

public class Bomb extends FallingItem {

    public Bomb(float x, float speed) {
        super(x, speed);
    }

    @Override
    public void onCaught(GameStats stats) {
        stats.loseLife();
    }

    @Override
    public void onMissed(GameStats stats) {
        // Nothing happens: dodging a bomb is good.
    }

    @Override
    public void display(PApplet p) {
        p.fill(230, 50, 50);
        p.noStroke();
        p.ellipse(getX(), getY(), 24, 24);
        p.fill(30);
        p.ellipse(getX(), getY(), 10, 10);
    }
}