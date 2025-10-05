package ex3;

import ex3.bean.Developpeur;
import ex3.bean.Manager;

import java.util.ArrayList;
import java.util.List;

public class TestPersonnes {
    public static void main(String[] args) {
        List<Personne> equipe = new ArrayList<>();
        equipe.add(new Developpeur("AICHA", 2000));
        equipe.add(new Manager("HANA", 3000));
        equipe.add(new Developpeur("HIND", 2200));

        // Affiche chaque personne via la méthode générique
        Utils.listerPersonnes(equipe);
    }
}
