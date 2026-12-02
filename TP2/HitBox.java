/** Rectangle de collision défini par son coin haut-gauche et sa taille. */
public class HitBox {
    private double x;
    private double y;
    private double width;
    private double height;
    private String name;

    public HitBox(double x, double y, double width, double height, String name) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.name = name;
    }

    /** Hitbox sans nom (nommée "Unnamed"). */
    public HitBox(double x, double y, double width, double height) {
        this(x, y, width, height, "Unnamed");
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    /** Renvoie true si cette hitbox chevauche anotherHitBox. */
    public boolean intersect(HitBox anotherHitBox) {
        // Déterminer le rectangle le plus à gauche et vérifier le chevauchement en X
        HitBox leftMost = (this.x < anotherHitBox.x) ? this : anotherHitBox;
        double distanceX = Math.abs(this.x - anotherHitBox.x);
        boolean xOverlap = leftMost.width > distanceX;

        // Déterminer le rectangle le plus haut et vérifier le chevauchement en Y
        HitBox topMost = (this.y < anotherHitBox.y) ? this : anotherHitBox;
        double distanceY = Math.abs(this.y - anotherHitBox.y);
        boolean yOverlap = topMost.height > distanceY;

        // Il y a intersection si les deux conditions sont vraies
        return xOverlap && yOverlap;
    }
}
