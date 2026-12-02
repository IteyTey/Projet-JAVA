/** Objet solide : possède une hitbox pour gérer les collisions. */
public class SolidThings extends Things {
    protected HitBox HitBox;

    public SolidThings(int height, int width, int x, int y) {
        super(height, width, x, y);
        // La hitbox couvre exactement la zone de l'objet
        this.HitBox = new HitBox(x, y, width, height, "Solid");
    }
}
