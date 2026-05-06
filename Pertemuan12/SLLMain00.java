package Pertemuan12;
public class SLLMain00 {
    public static void main(String[] args) {
        SingleLinkedList00 sll = new SingleLinkedList00();
        Mahasiswa16 mhs1 = new Mahasiswa16("Alvaro", "23212202", "3C", 4.0);
        Mahasiswa16 mhs2 = new Mahasiswa16("Cintia", "22212202", "3C", 3.5);
        Mahasiswa16 mhs3 = new Mahasiswa16("Bimon", "23212201", "2B", 3.8);
        Mahasiswa16 mhs4 = new Mahasiswa16("Dirga", "23212205", "2B", 3.6);
        sll.addLast(mhs1); 
        sll.addLast(mhs2); 
        sll.addLast(mhs3); 
        sll.addLast(mhs4);
        System.out.println("data index 1 : ");
        sll.getData(1);
        System.out.println("data mahasiswa an Bimon berada pada index : " + sll.indeksOf("Bimon"));
        System.out.println();
        sll.removeFirst(); 
        sll.removeLast();
        sll.print();
        sll.removeAt(0);
        sll.print();
    }
}