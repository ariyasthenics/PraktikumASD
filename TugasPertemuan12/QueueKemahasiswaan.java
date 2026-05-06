package TugasPertemuan12;
public class QueueKemahasiswaan {
    Node head, tail;
    int size;

    public QueueKemahasiswaan() {
        head = tail = null;
        size = 0;
    }
    public boolean isEmpty() {
        return head == null;
    }
    public boolean isFull() {
        return false; 
    }
    public void clear() {
        head = tail = null;
        size = 0;
        System.out.println("Antrian telah dikosongkan.");
    }
    public void enqueue(Mahasiswa mhs) {
        Node newNode = new Node(mhs);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
        System.out.println(mhs.nama + " berhasil masuk antrian.");
    }
    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Antrian kosong, tidak ada yang dipanggil.");
        } else {
            System.out.println("Memanggil antrian: " + head.data.toString());
            head = head.next;
            size--;
            if (head == null) {
                tail = null;
            }
        }
    }
    public void peek() {
        if (!isEmpty()) {
            System.out.println("Antrian Terdepan: " + head.data.toString());
            System.out.println("Antrian Terakhir: " + tail.data.toString());
        } else {
            System.out.println("Antrian kosong.");
        }
    }
    public void displaySize() {
        System.out.println("Jumlah mahasiswa dalam antrian: " + size);
    }
    public void printAll() {
        if (isEmpty()) {
            System.out.println("Antrian Kosong.");
            return;
        }
        Node temp = head;
        System.out.println("--- Daftar Antrian Saat Ini ---");
        while (temp != null) {
            System.out.println(temp.data.toString());
            temp = temp.next;
        }
    }
}