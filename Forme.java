package ma.lab5.ex1;

/**
 * Super-classe représentant une forme géométrique.
 */
public class Forme {
    protected String couleur;

    public Forme(String couleur) {
        this.couleur = couleur;
    }

    /**
     * Méthode générique à redéfinir dans les sous-classes.
     */
    public void dessiner() {
        System.out.println("Dessiner une forme de couleur " + couleur);
    }
}
