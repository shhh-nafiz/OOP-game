import processing.core.PApplet;

public class Basket implements Drawable {

    private float x;
    private final float y;
    private final float width = 100;
    private final float height = 20;

    public Basket(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public void moveTo(float mouseX, float screenWidth) {
        x = PApplet.constrain(mouseX, width / 2, screenWidth - width / 2);
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public float getWidth() {
        return width;
    }

    public float getHeight() {
        return height;
    }

    @Override
    public void display(PApplet p) {
        p.fill(80, 200, 255);
        p.noStroke();
        p.rect(x - width / 2, y, width, height, 8);
    }
}