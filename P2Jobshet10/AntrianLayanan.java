public class AntrianLayanan {
    Mahasiswa16[] data;
    int front, rear, size, max;
    int jumlahDiproses;
    int maksDilayani;
    public AntrianLayanan(int max) {
        this.max = max;
        this.data = new Mahasiswa16[max];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }
    public boolean isEmpty() {
        return size == 0;
    }
    public boolean isFull() {
        return size == max;
    }
    public void tambahAntrian(Mahasiswa16 mhs) {
        if (isFull()) {
            System.out.println("Antrian penuh, tidak dapat menambah mahasiswa");
            return;
        }
        rear = (rear + 1) % max;
        data[rear] = mhs;
        size++;
        System.out.println(mhs.nama + " berhasil masuk ke antrian.");
    }
    public Mahasiswa16 layaniMahasiswa() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
            return null;
        }
        Mahasiswa16 mhs = data[front];
        front = (front + 1) % max;
        size--;
        return mhs;
    }
    public void lihatTerdepan() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
        } else {
            System.out.println("Mahasiswa terdepan:");
            System.out.println("NIM - NAMA - PRODI - KELAS");
            data[front].tampilkanData();
        }
    }
    public void tampilkanSemua() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
            return;
        }
        System.out.println("Data mahasiswa dalam antrian:");
        System.out.println("NIM - NAMA - PRODI - KELAS");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % max;
            System.out.print((i + 1) + ". ");
            data[index].tampilkanData();
        }
    }
    public int getJumlahAntrian() {
        return size;
    }
    public void lihatAkhir() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
        } else {
            System.out.println("Mahasiswa paling belakang:");
            System.out.println("NIM - NAMA - PRODI - KELAS");
            data[rear].tampilkanData();
        }
    }
    public void clear() {
        front = 0;
        rear = -1;
        size = 0;
        System.out.println("Antrian berhasil dikosongkan.");
    }
    public void layaniDuaMahasiswa() {
        if (size < 2) {
            System.out.println("Antrian kurang dari 2 mahasiswa!");
            return;
        }
        System.out.println("Melayani 2 mahasiswa:");
        for (int i = 0; i < 2; i++) {
            Mahasiswa16 mhs = data[front];
            front = (front + 1) % max;
            size--;
            jumlahDiproses++;
            mhs.tampilkanData();
        }
    }
     public void lihat2Terdepan() {
        if (size == 0) {
            System.out.println("Antrian kosong");
        } else if (size == 1) {
            data[front].tampilkanData();
        } else {
            System.out.println("2 Mahasiswa terdepan:");
            data[front].tampilkanData();
            data[(front + 1) % max].tampilkanData();
        }
    }
    public int getBelumKRS() {
        return size;
    }
    public int getSudahKRS() {
        return jumlahDiproses;
    }
}