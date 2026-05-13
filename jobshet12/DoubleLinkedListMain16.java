package jobshet12;
import java.util.Scanner;
public class DoubleLinkedListMain16 {
    public static Mahasiswa16 inputMahasiswa(Scanner scan) {
        System.out.print("NIM   : ");
        String nim = scan.nextLine();
        System.out.print("Nama  : ");
        String nama = scan.nextLine();
        System.out.print("Kelas : ");
        String kelas = scan.nextLine();
        System.out.print("IPK   : ");
        double ipk = scan.nextDouble();
        scan.nextLine();
        return new Mahasiswa16(nim, nama, kelas, ipk);
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        DoubleLinkedList16 list16 = new DoubleLinkedList16();
        int pilihan;
        do {
            System.out.println("\n===== MENU DOUBLE LINKED LIST =====");
            System.out.println("1. Tambah data di awal");
            System.out.println("2. Tambah data di akhir");
            System.out.println("3. Sisipkan data di tengah (setelah NIM)");
            System.out.println("4. Hapus data di awal");
            System.out.println("5. Hapus data di akhir");
            System.out.println("6. Tampilkan data");
            System.out.println("7. tampilkan data terbalik dari tail ke head");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu : ");
            pilihan = scan.nextInt();
            scan.nextLine();
            switch (pilihan) {
                case 1:
                    Mahasiswa16 mhsAwal = inputMahasiswa(scan);
                    list16.addFirst(mhsAwal); 
                    break;
                case 2:
                    Mahasiswa16 mhsAkhir = inputMahasiswa(scan);
                    list16.addLast(mhsAkhir);
                    break;
                case 3:
                    System.out.print("Masukkan NIM target: ");
                    String keyNim = scan.nextLine();
                    System.out.println("Masukkan data baru: ");
                    Mahasiswa16 dataBaru = inputMahasiswa(scan);
                    list16.insertAfter(keyNim, dataBaru); 
                    break;
                case 4:
                    list16.removeFirst(); 
                    break;
                case 5:
                    list16.removeLast(); 
                    break;
                case 6:
                    list16.print();
                    break;
                case 7:
                    System.out.println("daftar mahasiswa terbalik");
                    list16.printReverse();
                    break;
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Menu tidak valid.");
            }
        } while (pilihan != 0);
        scan.close();
    }
}