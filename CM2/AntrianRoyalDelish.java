package CM2;
import java.util.Scanner;

public class AntrianRoyalDelish {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DoubleLinkedListPembeli antrianPembeli = new DoubleLinkedListPembeli();
        DoubleLinkedListPesanan daftarPesanan = new DoubleLinkedListPesanan();
        int pilihan;
        
        do {
            System.out.println("\n========================================");
            System.out.println("   SISTEM ANTRIAN ROYAL DELISH    ");
            System.out.println("==========================================");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Cetak Antrian");
            System.out.println("3. Hapus Antrian dan Pesan");
            System.out.println("4. Laporan Pesanan (Urut Nama)");
            System.out.println("5. Hitung Total Pendapatan");
            System.out.println("6. Hapus Pesanan Tertentu (by Kode)");
            System.out.println("7. Cari Pembeli (by Nama)");  // <-- MENU BARU L3
            System.out.println("8. Urutkan Antrian Pembeli"); // <-- MENU BARU L3
            System.out.println("9. Keluar");
            System.out.println("==========================================");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine();
            
            switch (pilihan) {
                case 1:
                    tambahAntrian(sc, antrianPembeli);
                    break;
                case 2:
                    antrianPembeli.print();
                    break;
                case 3:
                    hapusAntrianDanPesan(sc, antrianPembeli, daftarPesanan);
                    break;
                case 4:
                    daftarPesanan.sortByNamaPesanan();
                    daftarPesanan.print();
                    break;
                case 5:
                    hitungTotalPendapatan(daftarPesanan);
                    break;
                case 6:
                    System.out.print("\nMasukkan Kode Pesanan yang ingin dihapus: ");
                    int kodeHapus = sc.nextInt();
                    sc.nextLine();
                    daftarPesanan.hapusPesanan(kodeHapus);
                    break;
                case 7:
                    System.out.print("\nMasukkan nama pembeli yang dicari: ");
                    String namaCari = sc.nextLine();
                    antrianPembeli.cariPembeli(namaCari);
                    break;
                case 8: 
                    antrianPembeli.sortAntrian();
                    antrianPembeli.print(); // Cetak otomatis setelah diurutkan
                    break;
                case 9:
                    System.out.println("Terima kasih! Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 9);   
        sc.close();
    }
    
    public static void tambahAntrian(Scanner sc, DoubleLinkedListPembeli antrianPembeli) {
        System.out.println("\n=== TAMBAH ANTRIAN ===");
        System.out.print("Nama Pembeli: ");
        String nama = sc.nextLine();
        System.out.print("No HP: ");
        String noHp = sc.nextLine();   
        antrianPembeli.addLast(nama, noHp);
    }
    
    public static void hapusAntrianDanPesan(Scanner sc, DoubleLinkedListPembeli antrianPembeli, DoubleLinkedListPesanan daftarPesanan) {
        if (antrianPembeli.isEmpty()) {
            System.out.println("Antrian kosong! Tidak ada yang bisa dihapus.");
            return;
        }
        System.out.println("\n=== HAPUS ANTRIAN DAN PESAN ===");
        Pembeli pembeli = antrianPembeli.removeFirst();
        if (pembeli != null) {
            System.out.println("Pembeli: " + pembeli.namaPembeli);
            System.out.println("\n--- Input Pesanan ---");
            System.out.print("Kode Pesanan: ");
            int kodePesanan = sc.nextInt();
            sc.nextLine();
            System.out.print("Nama Pesanan: ");
            String namaPesanan = sc.nextLine();
            System.out.print("Harga: ");
            int harga = sc.nextInt();
            sc.nextLine(); 
            daftarPesanan.addLast(kodePesanan, namaPesanan, harga, pembeli.namaPembeli);
        }
    }

    public static void hitungTotalPendapatan(DoubleLinkedListPesanan daftarPesanan) {
        if (daftarPesanan.isEmpty()) {
            System.out.println("Belum ada pendapatan. Daftar pesanan kosong!");
            return;
        }
        Pesanan current = daftarPesanan.head;
        int total = 0;
        while (current != null) {
            total += current.harga;
            current = current.next;
        }
        System.out.println("\n========================================");
        System.out.println("TOTAL PENDAPATAN SAAT INI: Rp " + total);
        System.out.println("========================================");
    }
}
