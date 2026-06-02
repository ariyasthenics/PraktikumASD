package CM2;

public class Pesanan {
    int kodePesanan;
    String namaPesanan;
    int harga;
    String namaPembeli;
    Pesanan next;
    Pesanan prev; // <-- Pointer prev untuk Double Linked List
    
    public Pesanan(int kodePesanan, String namaPesanan, int harga, String namaPembeli) {
        this.kodePesanan = kodePesanan;
        this.namaPesanan = namaPesanan;
        this.harga = harga;
        this.namaPembeli = namaPembeli;
        this.next = null;
        this.prev = null; // Diinisialisasi dengan null 
    }
}