public class GameStats {
    private static final int START_LIVES = 3;
    private static final int MAX_LIVES = 5;

    private int score;
    private int lives;

    public GameStats() {
        reset();
    }

    public int getScore() {
        return score;
    }

    public int getLives() {
        return lives;
    }

    public boolean isGameOver() {
        return lives <= 0;
    }

    public void addScore(int points) {
        if (points > 0) {
            score += points;
        }
    }

    public void loseLife() {
        if (lives > 0) {
            lives--;
        }
    }

    public void addLife() {
        if (lives < MAX_LIVES) {
            lives++;
        }
    }

    public void reset() {
        score = 0;
        lives = START_LIVES;
    }
}
