import processing.core.PApplet;

public abstract class FallingItem implements Drawable {

    private final float x;
    private float y;
    private final float speed;

    public FallingItem(float x, float speed) {
        this.x = x;
        this.y = -20;
        this.speed = speed;
    }

    public void update() {
        y += speed;
    }

    public boolean isOffScreen(float screenHeight) {
        return y > screenHeight + 20;
    }

    public boolean isCaughtBy(Basket basket) {
        return y > basket.getY() - 10
            && y < basket.getY() + basket.getHeight()
            && Math.abs(x - basket.getX()) < basket.getWidth() / 2 + 10;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public abstract void onCaught(GameStats stats);

    public abstract void onMissed(GameStats stats);

    @Override
    public abstract void display(PApplet p);
}