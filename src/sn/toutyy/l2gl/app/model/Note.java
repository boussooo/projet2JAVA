package sn.toutyy.l2gl.app.model;


import java.util.Objects;



public class Note {

    private final Etudiant etudiant;
    private final Module module;
    private double valeur;

    public Note(Etudiant etudiant, Module module, double valeur) {

        if (etudiant == null || module == null) {
            throw new IllegalArgumentException("Etudiant et module obligatoires");
        }

        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("Note invalide");
        }

        this.etudiant = etudiant;
        this.module = module;
        this.valeur = valeur;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public Module getModule() {
        return module;
    }

    public double getValeur() {
        return valeur;
    }

    public void setValeur(double valeur) {

        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("Note invalide");
        }

        this.valeur = valeur;
    }

    public boolean estValidee() {
        return valeur >= 10;
    }

    public String mention() {

        if (valeur < 10) return "Ajourné";
        if (valeur < 12) return "Passable";
        if (valeur < 14) return "Assez bien";
        if (valeur < 16) return "Bien";

        return "Très bien";
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (!(o instanceof Note)) return false;

        Note n = (Note) o;

        return Objects.equals(etudiant.getMatricule(), n.etudiant.getMatricule())
                && Objects.equals(module.getCode(), n.module.getCode());
    }

    @Override
    public int hashCode() {
        return Objects.hash(etudiant.getMatricule(), module.getCode());
    }
}