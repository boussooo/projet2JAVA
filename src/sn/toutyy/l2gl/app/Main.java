package sn.toutyy.l2gl.app;


import sn.toutyy.l2gl.app.model.*;
import sn.toutyy.l2gl.app.model.Module;

public class Main {

    public static void main(String[] args) {

        Etudiant e1 = new Etudiant("Ali", "ali@mail.com", "2024-001");
        Etudiant e2 = new Etudiant("Sara", "sara@mail.com", "2024-002");

        Module m1 = new Module("ALG1", "Algorithmique");

        Note n1 = new Note(e1, m1, 15);
        Note n2 = new Note(e2, m1, 8);

        System.out.println(e1.carte());

        Affichable[] elements = {e1, m1};

        for (Affichable a : elements) {
            System.out.println(a.afficher());
        }

        System.out.println(n1.mention());
        System.out.println(n2.mention());

        Duo<Module, Double> d = new Duo<>(m1, 15.0);
        System.out.println(d);

        Etudiant[] tab = {e1, e2};

        System.out.println(TableauxUtils.indexOf(tab, e2));

        Registre<Etudiant> registre = new Registre<>(10);

        registre.ajouter(e1);
        registre.ajouter(e2);

        System.out.println(registre.chercherParId("2024-001").getNom());
    }
}