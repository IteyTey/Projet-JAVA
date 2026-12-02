import java.awt.Image;

/** Objet solide : possède une hitbox pour gérer les collisions. */
public class SolidThings extends Things {
    protected HitBox hitBox;

    public SolidThings(int x, int y, Image image) {
        super(x, y, image);
        // La hitbox couvre exactement la zone de l'objet
        this.hitBox = new HitBox(x, y, width, height, "Solid");
    }

    public SolidThings(int height, int width, int x, int y) {
        super(height, width, x, y);
        this.hitBox = new HitBox(x, y, width, height, "Solid");
    }
}
