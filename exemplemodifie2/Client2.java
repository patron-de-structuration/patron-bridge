package exemplemodifie2;

public class Client2 {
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

        Forme t1 = new Triangle(new CouleurRouge());
        t1.colorier();

        Forme t2 = new Triangle(new CouleurBleu());
        t2.colorier();
        
        // changement de couleur
        C1 = C2;
        C1.colorier();
    }
}