package exemplemodifie1;

public class Client1 {
    public static void main(String[] args) {
        // rectangle de couleur rouge
        Forme s1 = new Rectangle(new CouleurRouge());
        s1.colorier();

        // cercle de couleur rouge
        Forme C1 = new Cercle(new CouleurRouge());
        C1.colorier();

        // rectangle de couleur Bleu
        Forme s2 = new Rectangle(new CouleurBleu());
        s2.colorier();

        // cercle de couleur Bleu
        Forme C2 = new Cercle(new CouleurBleu());
        C2.colorier();

        Forme s3 = new Rectangle(new CouleurVert());
        s3.colorier();

        Forme c3 = new Cercle(new CouleurVert());
        c3.colorier();

        // changement de couleur
        C1 = C2;
        C1.colorier();
    }
}