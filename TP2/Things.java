import java.awt.Image;

/** Objet de base du jeu : une position et une taille. */
public class Things {
    protected int height;
    protected int width;
    protected int x;
    protected int y;
    protected Image image;

    public Things(int height, int width, int x, int y) {
        this.height = height;
        this.width = width;
        this.x = x;
        this.y = y;
    }

    public Things(int x, int y, Image image) {
        this.x = x;
        this.y = y;
        this.image = image;
        // Puce 3 : la taille vient de l'image
        this.width = image.getWidth(null);
        this.height = image.getHeight(null);
    }
}
