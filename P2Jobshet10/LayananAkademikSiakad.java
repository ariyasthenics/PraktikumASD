import java.util.Scanner;
public class LayananAkademikSiakad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AntrianLayanan antrian = new AntrianLayanan(10);
        int pilih;

        do {
            System.out.println("\n== Menu Antrian Layanan Akademik ==");
            System.out.println("1. Tambah mahasiswa ke antrian");
            System.out.println("2. Layani mahasiswa");
            System.out.println("3. Lihat mahasiswa terdepan");
            System.out.println("4. Lihat semua antrian");
            System.out.println("5. Jumlah mahasiswa dalam antrian");
            System.out.println("6. cek antrian paling belakang");
            System.out.println("7. Lihat 2 antrian terdepan");
            System.out.println("8. Layani 2 mahasiswa");
            System.out.println("9. Kosongkan antrian");
            System.out.println("10. Jumlah sudah KRS");
            System.out.println("11. Jumlah belum KRS");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = sc.nextInt();sc.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("NIM   : ");
                    String nim = sc.nextLine();
                    System.out.print("Nama  : ");
                    String nama = sc.nextLine();
                    System.out.print("Prodi : ");
                    String prodi = sc.nextLine();
                    System.out.print("Kelas : ");
                    String kelas = sc.nextLine();

                    Mahasiswa16 mhs = new Mahasiswa16(nim, nama, prodi, kelas);
                    antrian.tambahAntrian(mhs);
                    break;

                case 2:
                    Mahasiswa16 dilayani = antrian.layaniMahasiswa(); // FIX
                    if (dilayani != null) {
                        System.out.println("Melayani mahasiswa:");
                        dilayani.tampilkanData();
                    }
                    break;
                case 3:
                    antrian.lihatTerdepan();
                    break;
                case 4:
                    antrian.tampilkanSemua();
                    break;
                case 5:
                    System.out.println("Jumlah dalam antrian: " + antrian.getJumlahAntrian());
                    break;
                case 6:
                    antrian.lihatAkhir();
                    break;
                case 7:
                    antrian.lihat2Terdepan();
                    break;
                case 8:
                    antrian.layaniDuaMahasiswa();
                    break;
                case 9:
                    antrian.clear();
                    break;
                case 10:
                    System.out.println("Sudah KRS: " + antrian.getSudahKRS());
                    break;
                case 11:
                    System.out.println("Belum KRS: " + antrian.getBelumKRS());
                    break;
                case 0:
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid");
            }
        } while (pilih != 0);
        sc.close();
    }
}