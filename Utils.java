package ex3;

import java.util.List;

public class Utils {
    /**
     * Liste toute liste d'objets Personne ou sous‐classe.
     * @param personnes liste de Personne (ou sous-classes)
     */
    public static void listerPersonnes(List<? extends Personne> personnes) {
        for (Personne p : personnes) {
            p.affiche();
        }
    }
}
