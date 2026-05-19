package CM22;

import java.util.Scanner;

class Pembeli {
    int noAntrian;
    String namaPembeli;
    String noHp;

    Pembeli prev, next;

    Pembeli(int noAntrian, String namaPembeli, String noHp) {
        this.noAntrian = noAntrian;
        this.namaPembeli = namaPembeli;
        this.noHp = noHp;
    }
}

class Pesanan {
    int kodePesanan;
    String namaPesanan;
    int harga;

    Pesanan prev, next;

    Pesanan(int kodePesanan, String namaPesanan, int harga) {
        this.kodePesanan = kodePesanan;
        this.namaPesanan = namaPesanan;
        this.harga = harga;
    }
}

class DLLPembeli {
    Pembeli head, tail;
    int nomor = 1;

    boolean isEmpty() {
        return head == null;
    }

    void tambahAntrian(String nama, String hp) {
        Pembeli baru = new Pembeli(nomor++, nama, hp);

        if (isEmpty()) {
            head = tail = baru;
        } else {
            tail.next = baru;
            baru.prev = tail;
            tail = baru;
        }

        System.out.println("Antrian berhasil ditambahkan");
    }

    Pembeli hapusAntrian() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
            return null;
        }

        Pembeli keluar = head;

        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }

        return keluar;
    }

    void cetakAntrian() {
        if (isEmpty()) {
            System.out.println("Belum ada antrian");
            return;
        }

        Pembeli current = head;

        System.out.println("\n=== DAFTAR ANTRIAN ===");
        while (current != null) {
            System.out.println(
                    "No: " + current.noAntrian +
                    " | Nama: " + current.namaPembeli +
                    " | HP: " + current.noHp);
            current = current.next;
        }
    }
}

class DLLPesanan {
    Pesanan head, tail;

    boolean isEmpty() {
        return head == null;
    }

    void tambahPesanan(int kode, String nama, int harga) {
        Pesanan baru = new Pesanan(kode, nama, harga);

        if (isEmpty()) {
            head = tail = baru;
        } else {
            tail.next = baru;
            baru.prev = tail;
            tail = baru;
        }

        sortNamaPesanan();
    }

    void sortNamaPesanan() {
        if (head == null) {
            return;
        }

        for (Pesanan i = head; i != null; i = i.next) {
            for (Pesanan j = i.next; j != null; j = j.next) {

                if (i.namaPesanan.compareToIgnoreCase(j.namaPesanan) > 0) {

                    int tempKode = i.kodePesanan;
                    String tempNama = i.namaPesanan;
                    int tempHarga = i.harga;

                    i.kodePesanan = j.kodePesanan;
                    i.namaPesanan = j.namaPesanan;
                    i.harga = j.harga;

                    j.kodePesanan = tempKode;
                    j.namaPesanan = tempNama;
                    j.harga = tempHarga;
                }
            }
        }
    }

    void tampilPesanan() {
        if (isEmpty()) {
            System.out.println("Belum ada pesanan");
            return;
        }

        int total = 0;
        Pesanan current = head;

        System.out.println("\n=== LAPORAN PESANAN ===");

        while (current != null) {
            System.out.println(
                    "Kode: " + current.kodePesanan +
                    " | Menu: " + current.namaPesanan +
                    " | Harga: " + current.harga);

            total += current.harga;
            current = current.next;
        }

        System.out.println("Total Pendapatan: " + total);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DLLPembeli antrian = new DLLPembeli();
        DLLPesanan pesanan = new DLLPesanan();

        int pilih;

        do {
            System.out.println("\n===== ROYAL DELISH =====");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Cetak Antrian");
            System.out.println("3. Hapus Antrian & Input Pesanan");
            System.out.println("4. Laporan Pesanan");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {

                case 1:
                    System.out.print("Nama Pembeli : ");
                    String nama = sc.nextLine();

                    System.out.print("No HP : ");
                    String hp = sc.nextLine();

                    antrian.tambahAntrian(nama, hp);
                    break;

                case 2:
                    antrian.cetakAntrian();
                    break;

                case 3:
                    Pembeli p = antrian.hapusAntrian();

                    if (p != null) {
                        System.out.println("\nPembeli dipanggil:");
                        System.out.println("No Antrian : " + p.noAntrian);
                        System.out.println("Nama : " + p.namaPembeli);

                        System.out.print("Kode Pesanan : ");
                        int kode = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Nama Pesanan : ");
                        String menu = sc.nextLine();

                        System.out.print("Harga : ");
                        int harga = sc.nextInt();

                        pesanan.tambahPesanan(kode, menu, harga);

                        System.out.println("Pesanan berhasil ditambahkan");
                    }
                    break;

                case 4:
                    pesanan.tampilPesanan();
                    break;

                case 5:
                    System.out.println("Program selesai");
                    break;

                default:
                    System.out.println("Menu tidak tersedia");
            }

        } while (pilih != 5);
    }
}