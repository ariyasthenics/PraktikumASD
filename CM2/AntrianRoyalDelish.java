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
            System.out.println("4. Laporan Pesanan");
            System.out.println("5. Keluar");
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
                    System.out.println("Terima kasih! Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 5);   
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
}
