import processing.core.PApplet;

public class GoldenStar extends Star {

    public GoldenStar(float x, float speed) {
        super(x, speed);
    }

    @Override
    public void onCaught(GameStats stats) {
        stats.addScore(5);
    }

    @Override
    public void display(PApplet p) {
        p.fill(255, 140, 0);
        p.stroke(255);
        p.strokeWeight(2);
        p.ellipse(getX(), getY(), 30, 30);
        p.noStroke();
    }
}