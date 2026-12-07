import processing.core.PApplet;

public class Heart extends FallingItem {

    public Heart(float x, float speed) {
        super(x, speed);
    }

    @Override
    public void onCaught(GameStats stats) {
        stats.addLife();
    }

    @Override
    public void onMissed(GameStats stats) {
        // Nothing happens if you miss a heart.
    }

    @Override
    public void display(PApplet p) {
        p.fill(255, 105, 180);
        p.noStroke();
        p.ellipse(getX() - 6, getY() - 3, 14, 14);
        p.ellipse(getX() + 6, getY() - 3, 14, 14);
        p.triangle(getX() - 12, getY(), getX() + 12, getY(), getX(), getY() + 14);
    }
}