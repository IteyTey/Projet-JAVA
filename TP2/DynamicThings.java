
import java.awt.Image;

/** Objet animé qui se déplace avec une vitesse. */
public class DynamicThings extends AnimatedThings {
    private double speedX; // vitesse horizontale
    private double speedY; // vitesse verticale

    public DynamicThings(int x, int y, Image image) {
        super(x, y, image);
        // speedX et speedY valent 0 par défaut (la signature imposée ne les contient
        // pas)
    }

    public DynamicThings(int height, int width, int x, int y, double speedX, double speedY) {
        super(height, width, x, y);
        this.speedX = speedX;
        this.speedY = speedY;
    }

    public void MoveIfPossible(double x, double y, Dungeon dungeon) {
        // Hitbox à la position future (this.x = position actuelle, x = déplacement)
        HitBox future = new HitBox(this.x + x, this.y + y, width, height);

        for (Things thing : dungeon.getThingsArray()) {
            if (thing instanceof SolidThings) {
                if (future.intersect(((SolidThings) thing).hitBox)) {
                    return; // collision avec un élément solide : pas de déplacement
                }
            }
        }

        // Pas de collision : on se déplace, et la hitbox suit
        this.x = (int) (this.x + x);
        this.y = (int) (this.y + y);
        hitBox = new HitBox(this.x, this.y, width, height, "Solid");
    }
}
