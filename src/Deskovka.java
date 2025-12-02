public class Deskovka {
    private String nazevHry;
    private boolean koupeno;
    private int oblibenost;

    public Deskovka(String nazevHry, boolean koupeno, int oblibenost) {
        this.nazevHry = nazevHry;
        this.koupeno = koupeno;
        this.oblibenost = oblibenost;
    }

    public Deskovka(String nazevHry) {
        this(nazevHry, false, 1);
    }

    public String getNazevHry() {
        return nazevHry;
    }

    public void setNazevHry(String nazevHry) {
        this.nazevHry = nazevHry;
    }

    public boolean isKoupeno() {
        return koupeno;
    }

    public void setKoupeno(boolean koupeno) {
        this.koupeno = koupeno;
    }

    public int getOblibenost() {
        return oblibenost;
    }

    public void setOblibenost(int oblibenost) {
        this.oblibenost = oblibenost;
    }
}