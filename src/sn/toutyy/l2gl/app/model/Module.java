package sn.toutyy.l2gl.app.model;


import java.util.Objects;



public class Module implements Affichable, Identifiable {

    private final String code;
    private final String libelle;

    public Module(String code, String libelle) {

        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Code invalide");
        }

        if (libelle == null || libelle.trim().isEmpty()) {
            throw new IllegalArgumentException("Libelle invalide");
        }

        this.code = code.trim();
        this.libelle = libelle.trim();
    }

    public String getCode() {
        return code;
    }

    public String getLibelle() {
        return libelle;
    }

    @Override
    public String afficher() {
        return code + " - " + libelle;
    }

    @Override
    public String identifiant() {
        return code;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (!(o instanceof Module)) return false;

        Module m = (Module) o;

        return Objects.equals(code, m.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}