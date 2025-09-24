package gestionloisirs;

public class Surveillant {
    private String nom;
    private String prenom;
    private int anciennete;
    public static final double TAUX_HORAIRE = 17.0;


    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public int getAnciennete() {
        return anciennete;
    }

    public void setAnciennete(int anciennete) {
        this.anciennete = anciennete < 0 ? 0 : anciennete;
    }

    public Surveillant(String prenom, String nom){
        setAnciennete(0);
        this.prenom = prenom;
        this.nom = nom;
    }
    public Surveillant(String prenom, String nom, int anciennete){
        setAnciennete(anciennete);
        this.prenom = prenom;
        this.nom = nom;
    }
    public double salaireAvecAugmentation(){
        return TAUX_HORAIRE + 1.25 * (anciennete <= 12 ? anciennete : 12);
    }
}
