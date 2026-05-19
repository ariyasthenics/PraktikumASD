package CM2;

public class Pembeli {
    String namaPembeli;
    String noHp;
    int noAntrian;
    Pembeli next;
    Pembeli prev;
    
    public Pembeli(int noAntrian, String namaPembeli, String noHp) {
        this.noAntrian = noAntrian;
        this.namaPembeli = namaPembeli;
        this.noHp = noHp;
        this.next = null;
        this.prev = null;
    }
}