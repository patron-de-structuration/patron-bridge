package exemplemodifie2;

public class Rectangle extends Forme {
    Rectangle(Couleur color) {
        super(color);
    }

    public void colorier() {
        System.out.print("Rectangle filled with ");
        couleur.RemplirCouleur();
    }
}

