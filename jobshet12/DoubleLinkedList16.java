package jobshet12;
public class DoubleLinkedList16 {
    Node16 head;
    Node16 tail;

    public DoubleLinkedList16() {
        head = null;
        tail = null;
    }
    public boolean isEmpty() {
        return head == null;
    }
    public void addFirst(Mahasiswa16 data) {
        Node16 newNode16 = new Node16(data);
        if (isEmpty()) {
            head = tail = newNode16;;
        } else {
            newNode16.next = head;
            head.prev = newNode16;
            head = newNode16;
        }
    }
    public void addLast(Mahasiswa16 data) {
        Node16 newNode16 = new Node16(data);
        if (isEmpty()) {
            head = tail = newNode16;
        } else {
            tail.next = newNode16;
            newNode16.prev = tail;
            tail = newNode16;
        }
    }
    public void insertAfter(String keyNim, Mahasiswa16 data) {
        Node16 current = head;
        while (current !=null && !current.data.nim.equals(keyNim)) {
            current = current.next;
        }
        if (current == null) {
            System.out.println("Data dengan NIM " + keyNim + " tidak ditemukan. ");
            return;
        }

        Node16 newNode16 = new Node16(data);
        // jika current adalah tail node baru di tambahkan di akhir
        if (current == tail) {
            newNode16.prev = current;
            current.next = newNode16;
            tail = newNode16;
        } else {
            newNode16.prev = current;
            newNode16.next = current.next;
            current.next.prev = newNode16;
            current.next = newNode16;
        }
        System.out.println("Data berhasil disisipkan setelah nim " + keyNim);
    }
    public void print() {
        if (isEmpty()) {
            System.out.println("Linked list masih kosong");
            return;
        }
        Node16 current = head ;
        while (current != null) {
            current.data.tampil();
            current = current.next;
        }
    }
    public void printReverse() {
        if (isEmpty()) {
            System.out.println("Linked List masih kosong");
            return;
        }
        System.out.println("Menampilkan data dari Belakang (Tail ke Head):");
        Node16 current = tail; 
        current.data.tampil();
        System.out.println("--------------------");
        current = current.prev;
    }
    public void removeFirst() {
        if (isEmpty()) {
            System.out.println("Linked List kosong.");
            return;
        } 
        Mahasiswa16 dihapus = head.data; 
        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        System.out.println("Data yang berhasil dihapus:");
        dihapus.tampil(); 
        }
        public void removeLast() {
            if (isEmpty()) {
                System.out.println("Linked List kosong.");
                return;
            }
            Mahasiswa16 dihapus = tail.data; 
            if (head == tail) {
                head = tail = null;
            } else {
                tail = tail.prev;
                tail.next = null;
            } 
            System.out.println("Data yang berhasil dihapus:");
            dihapus.tampil();
        }
    }