package exemplemodifie1;

public class Cercle extends Forme {
    Cercle(Couleur color) {
        super(color);
    }

    public void colorier() {
        System.out.print("Circle filled with ");
        couleur.RemplirCouleur();
    }
}