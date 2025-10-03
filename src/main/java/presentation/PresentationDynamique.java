package presentation;

import dao.ICalcul;
import metier.IGestion;

import java.io.File;
import java.lang.reflect.Method;
import java.util.Scanner;

public class PresentationDynamique {
    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(new File("config.txt"));
            String daoClassName = scanner.next();
            Class cDao = Class.forName(daoClassName);
            ICalcul dao = (ICalcul) cDao.getConstructor().newInstance();

            String metierClassName = "metier.Gestion";
            Class cMetier = Class.forName(metierClassName);
            IGestion metier = (IGestion) cMetier.getConstructor().newInstance();

            Method setCalcul = cMetier.getDeclaredMethod("setCalcul", ICalcul.class);
            setCalcul.invoke(metier, dao);

            System.out.println("Resultat : " + metier.calcul());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}