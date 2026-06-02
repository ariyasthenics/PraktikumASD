package CM2;

public class DoubleLinkedListPesanan {
    Pesanan head;
    Pesanan tail;
    int size;

    public DoubleLinkedListPesanan() {
        head = null;
        tail = null;
        size = 0;
    }

    public boolean isEmpty() {
        return head == null;
    }

    // --- TUGAS 2B: Modifikasi addLast untuk Double Linked List ---
    public void addLast(int kodePesanan, String namaPesanan, int harga, String namaPembeli) {
        Pesanan newNode = new Pesanan(kodePesanan, namaPesanan, harga, namaPembeli);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail; //  Menghubungkan pointer 
            tail = newNode;      //  Geser tail
        }
        size++;
        System.out.println(namaPembeli + " telah memesan " + namaPesanan);
    }

    // method hapuspesanan
    public void hapusPesanan(int kodePesanan) {
        if (isEmpty()) {
            System.out.println("Daftar pesanan kosong! Tidak ada yang bisa dihapus.");
            return;
        }

        Pesanan current = head;
        boolean ditemukan = false;

        // Proses pencarian node 
        while (current != null) {
            if (current.kodePesanan == kodePesanan) {
                ditemukan = true;
                break;
            }
            current = current.next;
        }

        // Jika kode pesanan ditemukan lakukan penghapusan 
        if (ditemukan) {
            System.out.println("\nMenghapus Pesanan: [" + current.kodePesanan + "] " + current.namaPesanan + " - Rp " + current.harga);
            
            // Node yang dihapus adalah satusatunya node di list
            if (current == head && current == tail) {
                head = null;
                tail = null;
            }
            // Node yang dihapus yaitu head 
            else if (current == head) {
                head = head.next;
                head.prev = null; 
            }
            // Node yang dihapus = tail
            else if (current == tail) {
                tail = tail.prev;
                tail.next = null; // 
            }
            // Node yang dihapus ada di tengah
            else {
                current.prev.next = current.next; 
                current.next.prev = current.prev; 
            }

            size--;
            System.out.println("Pesanan dengan kode " + kodePesanan + " BERHASIL dihapus."); // [cite: 60]
        } else {
            System.out.println("Kode pesanan " + kodePesanan + " TIDAK ditemukan!"); // [cite: 60]
        }
    }

    public void print() {
        if (isEmpty()) {
            System.out.println("Belum ada pesanan!");
            return;
        }
        System.out.println("\n========================================");
        System.out.println("   LAPORAN PESANAN (URUT NAMA PESANAN)");
        System.out.println("========================================");
        System.out.printf("%-15s %-20s %-15s\n", "Kode Pesanan", "Nama Pesanan", "Harga");
        System.out.println("----------------------------------------");
        Pesanan current = head;
        int totalPendapatan = 0;
        while (current != null) {
            System.out.printf("%-15d %-20s %-15d\n",
            current.kodePesanan, current.namaPesanan, current.harga);
            totalPendapatan += current.harga;
            current = current.next;
        }
        System.out.println("========================================");
        System.out.println("Total Pendapatan: Rp " + totalPendapatan);
        System.out.println("========================================\n");
    }

    public void sortByNamaPesanan() {
        if (isEmpty() || size == 1) {
            return;
        }
        
        boolean swapped;
        do {
            swapped = false;
            Pesanan current = head;
            
            while (current != null && current.next != null) {
                if (current.namaPesanan.compareToIgnoreCase(current.next.namaPesanan) > 0) {
                    int tempKode = current.kodePesanan;
                    String tempNama = current.namaPesanan;
                    int tempHarga = current.harga;
                    String tempPembeli = current.namaPembeli;
                    
                    current.kodePesanan = current.next.kodePesanan;
                    current.namaPesanan = current.next.namaPesanan;
                    current.harga = current.next.harga;
                    current.namaPembeli = current.next.namaPembeli;
                    
                    current.next.kodePesanan = tempKode;
                    current.next.namaPesanan = tempNama;
                    current.next.harga = tempHarga;
                    current.next.namaPembeli = tempPembeli;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }
}