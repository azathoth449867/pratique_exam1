package gestionloisirs;

public class Abri {
    private String identifiant;
    private static int cnt = 0;
    private int ouverture;
    private int fermeture;
    private int nbToilette;


    public String getIdentifiant() {
        return identifiant;
    }

    private void setIdentifiant(){
        this.identifiant = "ABRI" + cnt;
    }

    public static int getCnt() {
        return cnt;
    }

    public int getOuverture() {
        return ouverture;
    }

    public void setOuverture(int ouverture) {
        this.ouverture = ouverture <= 23 && ouverture >= 0 ? ouverture : ouverture % 23;
    }

    public int getFermeture() {
        return fermeture;
    }

    public void setFermeture(int fermeture) {
        this.fermeture = fermeture <= 23 && fermeture >= 0 ? fermeture : fermeture % 23;
    }

    public int getNbToilette() {
        return nbToilette;
    }

    public void setNbToilette(int nbToilette) {
        this.nbToilette = nbToilette < 0 ? 0 : nbToilette;
    }

    public Abri(int ouverture, int fermeture, int nbToilette){
        setOuverture(ouverture);
        setFermeture(fermeture);
        setNbToilette(nbToilette);
        Abri.cnt++;
        setIdentifiant();
    }
}
