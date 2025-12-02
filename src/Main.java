public class Main {
    public static void main(String[] args) {
        NastaveniDeskovek nastaveniDeskovek = new NastaveniDeskovek();
        Deskovka deskovka = new Deskovka("Člověče nezlob se", false, 1);
        nastaveniDeskovek.pridejDeskovku(deskovka);
        Layout l = new Layout(nastaveniDeskovek);
        l.setVisible(true);
    }
}