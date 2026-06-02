package CM2;

public class DoubleLinkedListPembeli {
    Pembeli head;
    Pembeli tail;
    int size;
    int counterAntrian;

    public DoubleLinkedListPembeli() {
        head = null;
        tail = null;
        size = 0;
        counterAntrian = 1;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void addLast(String namaPembeli, String noHp) {
        Pembeli newNode = new Pembeli(counterAntrian, namaPembeli, noHp);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
        counterAntrian++;
        System.out.println("Pembeli " + namaPembeli + " ditambahkan dengan No. Antrian: " + newNode.noAntrian);
    }

    // Sequential Search untuk Mencari Pembeli 
    public void cariPembeli(String nama) {
        if (isEmpty()) {
            System.out.println("Antrian kosong! Tidak dapat melakukan pencarian.");
            return;
        }

        Pembeli current = head;
        boolean ditemukan = false;

        System.out.println("\n--- Hasil Pencarian Pembeli ---");
        while (current != null) {
            // Mencari kesamaan nama 
            if (current.namaPembeli.equalsIgnoreCase(nama)) {
                System.out.println("Data Ditemukan!");
                System.out.println("No. Antrian : " + current.noAntrian);
                System.out.println("Nama Pembeli: " + current.namaPembeli);
                System.out.println("No. HP       : " + current.noHp);
                System.out.println("---------------------------------");
                ditemukan = true;
            }
            current = current.next;
        }

        if (!ditemukan) {
            System.out.println("Pembeli dengan nama \"" + nama + "\" tidak ditemukan!");
        }
    }

    // Manual Sort Menggunakan Selection Sort -
    public void sortAntrian() {
        if (isEmpty() || size == 1) {
            System.out.println("Antrian dikondisikan sudah terurut (kosong atau hanya 1 data).");
            return;
        }

        Pembeli start = head;

        // Selection Sort pada Double Linked List
        while (start != null) {
            Pembeli minNode = start;
            Pembeli kursor = start.next;

            // Cari pembeli dengan nama terkecil 
            while (kursor != null) {
                if (kursor.namaPembeli.compareToIgnoreCase(minNode.namaPembeli) < 0) {
                    minNode = kursor;
                }
                kursor = kursor.next;
            }

            // Jika ditemukan node yang lebih kecil, lakukan swap data nilai di dalamnya
            if (minNode != start) {
                int tempNoAntrian = start.noAntrian;
                String tempNama = start.namaPembeli;
                String tempNoHp = start.noHp;

                start.noAntrian = minNode.noAntrian;
                start.namaPembeli = minNode.namaPembeli;
                start.noHp = minNode.noHp;

                minNode.noAntrian = tempNoAntrian;
                minNode.namaPembeli = tempNama;
                minNode.noHp = tempNoHp;
            }
            start = start.next;
        }
        System.out.println("Antrian pembeli BERHASIL diurutkan berdasarkan nama secara ascending!");
    }

    public void print() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
            return;
        }
        System.out.println("\n========================================");
        System.out.println("       DAFTAR ANTRIAN PEMBELI");
        System.out.println("========================================");
        System.out.printf("%-15s %-20s %-15s\n", "No Antrian", "Nama", "No HP");
        System.out.println("----------------------------------------");
        Pembeli current = head;
        while (current != null) {
            System.out.printf("%-15d %-20s %-15s\n", 
            current.noAntrian, current.namaPembeli, current.noHp);
            current = current.next;
        }
        System.out.println("========================================\n");
    }
    
    public Pembeli removeFirst() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
            return null;
        }
        Pembeli temp = head;
        System.out.println(temp.namaPembeli + " dengan nomor antrian " + temp.noAntrian + " telah dihapus dari antrian.");
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        size--;
        return temp;
    }
}