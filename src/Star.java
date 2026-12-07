import processing.core.PApplet;

public class Star extends FallingItem {

    public Star(float x, float speed) {
        super(x, speed);
    }

    @Override
    public void onCaught(GameStats stats) {
        stats.addScore(1);
    }

    @Override
    public void onMissed(GameStats stats) {
        stats.loseLife();
    }

    @Override
    public void display(PApplet p) {
        p.fill(255, 215, 0);
        p.noStroke();
        p.ellipse(getX(), getY(), 24, 24);
    }
}