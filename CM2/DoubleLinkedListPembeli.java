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
