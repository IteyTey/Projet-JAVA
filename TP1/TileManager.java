/** Gère la taille (en pixels) des tuiles du donjon. */
public class TileManager {
    private int height;
    private int width;

    public TileManager(int height, int width) {
        this.height = height;
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }
}
