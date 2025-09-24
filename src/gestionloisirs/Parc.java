package gestionloisirs;

public class Parc {
    private Abri abri;
    private Surveillant surveillant;
    private int superficie;
    private  int eclairageF;
    private  int eclairageO;
    private boolean fontaine;


    public Abri getAbri() {
        return abri;
    }

    private void setAbri(Abri abri) {
        this.abri = abri;
    }

    public Surveillant getSurveillant() {
        return surveillant;
    }

    private void setSurveillant(Surveillant surveillant) {
        this.surveillant = surveillant;
    }

    public int getSuperficie() {
        return superficie;
    }

    public void setSuperficie(int superficie) {
        this.superficie = superficie;
    }

    public int getEclairageF() {
        return eclairageF;
    }

    public void setEclairageF(int eclairageF) {
        this.eclairageF = eclairageF <= 23 && eclairageF >= 0 ? eclairageF : eclairageF % 23;
    }

    public int getEclairageO() {
        return eclairageO;
    }

    public void setEclairageO(int eclairageO) {
        this.eclairageO = eclairageO <= 23 && eclairageO >= 0 ? eclairageO : eclairageO % 23;
    }

    public boolean isFontaine() {
        return fontaine;
    }

    public void setFontaine(boolean fontaine) {
        this.fontaine = fontaine;
    }

    public Parc(Surveillant surveillant, Abri abri, int superficie, int eclairageO,int eclairageF, boolean fontaine){
        setAbri(abri);
        setSurveillant(surveillant);
        setEclairageF(eclairageF);
        setEclairageO(eclairageO);
        this.fontaine = fontaine;
    }
}
