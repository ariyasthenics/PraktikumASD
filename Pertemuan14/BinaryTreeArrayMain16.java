package Pertemuan14;

public class BinaryTreeArrayMain16 {
    public static void main(String[] args) {
        // Membuat objek tree array baru (kondisi awal kosong, idxLast = -1)
        BinaryTreeArray16 bta = new BinaryTreeArray16();

        System.out.println("--- Pengujian Tugas 4 (Method add) ---");
        // Mengisi data satu per satu memanfaatkan method add() yang baru dibuat
        bta.add(new Mahasiswa16("244160121", "Ali", "A", 3.57));  
        bta.add(new Mahasiswa16("244160185", "Candra", "C", 3.41)); 
        bta.add(new Mahasiswa16("244160221", "Badar", "B", 3.75));  
        bta.add(new Mahasiswa16("244160220", "Dewi", "B", 3.35));   
        bta.add(new Mahasiswa16("244160131", "Devi", "A", 3.48));   
        bta.add(new Mahasiswa16("244160205", "Ehsan", "D", 3.61));   
        bta.add(new Mahasiswa16("244160170", "Fizi", "B", 3.86));   

        // Melakukan penelusuran secara In-Order
        System.out.println("\nInorder Traversal Mahasiswa: ");
        bta.traverseInOrder(0);

        // Melakukan penelusuran secara Pre-Order (Tugas 4)
        System.out.println("\nPreOrder Traversal Mahasiswa: ");
        bta.traversePreOrder(0);
    }
}