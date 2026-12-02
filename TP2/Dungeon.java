import java.util.ArrayList;

/** Donjon représenté par une grille de caractères ('w' = mur, ' ' = sol). */
public class Dungeon {
    protected char[][] map;
    private final int height; // nombre de lignes
    private final int width; // nombre de colonnes
    private TileManager tileManager;
    private ArrayList<Things> thingsArray;

    public ArrayList<Things> getThingsArray() {
        return thingsArray;
    }

    /** Crée un donjon vide entouré de murs. */
    public Dungeon(int height, int width, TileManager tileManager) {

        this.height = height;
        this.width = width;
        this.tileManager = tileManager;
        this.map = new char[height][width];
        this.thingsArray = new ArrayList<>();

        // Murs sur les bords, sol à l'intérieur
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (i == 0 || j == 0 || i == height - 1 || j == width - 1) {
                    map[i][j] = 'w';
                } else {
                    map[i][j] = ' ';
                }
            }
        }
    }

    /** Affiche le donjon dans la console avec le héros représenté par 'H'. */
    public void displayDungeonInConsole(HitBox hero) {
        // Conversion de la position du héros (pixels) en case de la grille
        int heroCol = (int) (hero.getX() / tileManager.getWidth());
        int heroRow = (int) (hero.getY() / tileManager.getHeight());

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (i == heroRow && j == heroCol) {
                    System.out.print('H');
                } else {
                    System.out.print(map[i][j]);
                }
            }
            System.out.println();
        }
    }

    /**
     * Crée un objet pour chaque case : Things pour le sol, SolidThings pour les
     * murs.
     */
    public void fillThingsArray() {
        int tileW = tileManager.getWidth();
        int tileH = tileManager.getHeight();

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                // Position en pixels de la case
                int y = i * tileH;
                int x = j * tileW;

                if (map[i][j] == ' ') {
                    thingsArray.add(new Things(tileH, tileW, x, y));
                } else if (map[i][j] == 'w') {
                    thingsArray.add(new SolidThings(tileH, tileW, x, y));
                }
            }
        }
    }
}
