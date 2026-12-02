/** Tests des collisions et de l'affichage du donjon. */
public class Test {
    public static void main(String[] args) {
        // Test des intersections de hitbox
        HitBox box1 = new HitBox(0, 0, 50, 50, "Boite 1");
        HitBox box2 = new HitBox(25, 25, 50, 50, "Boite 2 (Collision)");
        HitBox box3 = new HitBox(100, 100, 20, 20, "Boite 3 (Loin)");

        System.out.println("Test box1 vs box2 (attendu: true)  -> " + box1.intersect(box2));
        System.out.println("Test box2 vs box1 (attendu: true)  -> " + box2.intersect(box1));
        System.out.println("Test box1 vs box3 (attendu: false) -> " + box1.intersect(box3));

        // Test de l'affichage : donjon 10x20 avec des tuiles de 32x32 px
        TileManager tm = new TileManager(32, 32);
        Dungeon dungeon = new Dungeon(10, 20, tm);
        HitBox hero = new HitBox(160, 256, 32, 32, "Hero");

        dungeon.displayDungeonInConsole(hero);
    }
}
