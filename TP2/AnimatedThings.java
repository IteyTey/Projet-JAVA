import java.awt.Image;

/** Objet solide pouvant être animé. */
public class AnimatedThings extends SolidThings {

    public AnimatedThings(int x, int y, Image image) {
        super(x, y, image);
    }

    public AnimatedThings(int height, int width, int x, int y) {
        super(height, width, x, y);
    }
}
