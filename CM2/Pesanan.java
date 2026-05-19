package CM2;

public class Pesanan {
    int kodePesanan;
    String namaPesanan;
    int harga;
    String namaPembeli;
    Pesanan next;
    Pesanan prev;
    
    public Pesanan(int kodePesanan, String namaPesanan, int harga, String namaPembeli) {
        this.kodePesanan = kodePesanan;
        this.namaPesanan = namaPesanan;
        this.harga = harga;
        this.namaPembeli = namaPembeli;
        this.next = null;
        this.prev = null;
    }
}
