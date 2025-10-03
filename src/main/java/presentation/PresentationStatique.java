package presentation;

import dao.ClasseV1;
import dao.ClasseV2;
import dao.ICalcul;
import metier.Gestion;
import metier.IGestion;

public class PresentationStatique {
    public static void main(String[] args) {
        ICalcul calcul=new ClasseV2();
        IGestion gestion=new Gestion();
        ((Gestion)gestion).setCalcul(calcul);

        double result=gestion.calcul();
        System.out.println("Résultat injection statique ="+result);
    }
}
