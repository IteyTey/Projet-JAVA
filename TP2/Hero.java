/** Le héros du jeu : il n'en existe qu'un seul (design pattern Singleton). */
public final class Hero extends DynamicThings {

    // L'unique instance du héros (null tant qu'on ne l'a pas encore créée)
    private static volatile Hero instance = null;

    /**
     * Constructeur privé : personne d'autre que Hero ne peut faire "new Hero()".
     */
    private Hero() {
        // Héros de 32x32 px, placé en (32, 32) (juste à l'intérieur des murs), vitesse
        // nulle
        super(32, 32, 32, 32, 0, 0);
    }

    /** Renvoie l'unique héros, en le créant au premier appel. */
    public static Hero getInstance() {
        if (instance == null) {
            synchronized (Hero.class) {
                if (instance == null) {
                    instance = new Hero();
                }
            }
        }
        return instance;
    }
}
