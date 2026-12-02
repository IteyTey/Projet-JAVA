import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

/** Gère la taille (en pixels) des tuiles du donjon. */
public class TileManager {
    private int height;
    private int width;
    private Image[][] tiles;
    private BufferedImage tileSheet;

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

    private void setTiles(int width, int height, String fileName) {
        try {
            tileSheet = ImageIO.read(new File(fileName));
        } catch (Exception e) {
            e.printStackTrace();
        }
        // Combien de tuiles tiennent dans la planche ?
        int nbCols = tileSheet.getWidth() / width; // en largeur
        int nbRows = tileSheet.getHeight() / height; // en hauteur

        // On crée le tableau à la bonne taille
        tiles = new Image[nbCols][nbRows];

        // On découpe chaque tuile et on la range,n v
        for (int x = 0; x < nbCols; x++) {
            for (int y = 0; y < nbRows; y++) {
                tiles[x][y] = tileSheet.getSubimage(x * width, y * height, width, height);
            }
        }
    }s
}