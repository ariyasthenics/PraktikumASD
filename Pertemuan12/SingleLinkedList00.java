package Pertemuan12;

import org.w3c.dom.Node;

public class SingleLinkedList00 {
    Node00 head;
    Node00 tail;
    public boolean isEmpty() {
        return (head == null);
    }
    public void print() {
        if (!isEmpty()) {
            Node00 temp = head;
            System.out.println("isi linked List:\t");
            while (temp != null) {
                temp.data.tampilInformasi();
                temp = temp.next;
            }
            System.out.println("");
        } else {
            System.out.println("Linked List Kosong");
            }
    }
    public void addFirst(Mahasiswa16 input) {
        Node00 ndinput = new Node00(input, null);
        if (isEmpty()) {
            head = ndinput;
            tail = ndinput;
        } else {
            ndinput.next = head;
            head = ndinput;
        }
    }
    public void addLast(Mahasiswa16 input) {
        Node00 ndinput = new Node00(input, null);
        if (isEmpty()) {
            head = ndinput;
            tail = ndinput;
        } else {
            tail.next = ndinput;
            tail = ndinput;
        }
    }
    public void insertAfter(String key, Mahasiswa16 input) {
        Node00 ndinput = new Node00(input, null);
        Node00 temp = head;
        do {
            if (temp.data.nama.equalsIgnoreCase(key)) {
                ndinput.next = temp.next;
                temp.next = ndinput;
                if (ndinput.next == null) {
                    tail = ndinput;
                }
                break;
            }
            temp = temp.next;
        } while (temp != null);   
    }   
    public void insertAt(int index, Mahasiswa16 input) {
        if (index < 0) {
            System.out.println("indeks salah");
        } else if (index == 0) {
            addFirst(input);
        } else {
            Node00 temp = head;
            for (int i = 0; i < index - 1; i++) {
                temp = temp.next;
        }
        temp.next = new Node00(input, temp.next);
        if (temp.next.next == null) {
            tail = temp.next;
            }
        }
    }
    public void getData(int index) {
        Node00 temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }
        temp.data.tampilInformasi();
    }
    public int indeksOf(String key) {
        Node00 temp = head;
        int index = 0;
        while (temp != null && !temp.data.nama.equalsIgnoreCase(key)) {
            temp = temp.next;
            index++;
        }
        if (temp == null ) {
            return -1;
        } else {
            return index;
        }
    }
    public void removeFirst() {
        if (isEmpty()) {
            System.out.println("Linked List masih Kosong, tidak dapat dihapus!");
        } else if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
        }
    }
    public void removeLast() {
        if (isEmpty()) {
            System.out.println("Linked List masih Kosong, tidak dapat dihapus!");
        } else if (head == tail) {
            head = tail = null;
        } else {
            Node00 temp = head;
            while (temp.next != tail) {
                temp = temp.next;
            }
            temp.next = null;
            tail = temp;
        }
    }
    public void remove(String key) {
        if (isEmpty()) {
            System.out.println("Linked List masih Kosong, tidak dapat dihapus!");
        } else {
            Node00 temp = head;
            while (temp != null) {
                if ((temp.data.nama.equalsIgnoreCase(key)) && (temp == head)) {
                    this.removeFirst();
                    break;
                } else if (temp.next.data.nama.equalsIgnoreCase(key)) {
                    temp.next = temp.next.next;
                    if (temp.next == null) {
                        tail = temp;
                    }
                    break;
                }
                temp = temp.next;
            }
        }
    }
    public void removeAt(int index) {
        if (index == 0) {
            removeFirst();
        } else {
            Node00 temp = head;
            for (int i = 0; i < index - 1; i++) {
                temp = temp.next;
            }
            temp.next = temp.next.next;
            if (temp.next == null) {
                tail = temp;
            }
        }
    }
}
