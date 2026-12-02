/** Objet animé qui se déplace avec une vitesse. */
public class DynamicThings extends AnimatedThings {
    private double speedX; // vitesse horizontale
    private double speedY; // vitesse verticale

    public DynamicThings(int height, int width, int x, int y, double speedX, double speedY) {
        super(height, width, x, y);
        this.speedX = speedX;
        this.speedY = speedY;
    }
}
