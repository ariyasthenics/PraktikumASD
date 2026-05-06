package TugasPertemuan12;
public class SLLMainTugas {
    public static void main(String[] args) {
        QueueKemahasiswaan antrian = new QueueKemahasiswaan();
        antrian.enqueue(new Mahasiswa("234172001", "Alvaro"));
        antrian.enqueue(new Mahasiswa("234172002", "Bimon"));
        antrian.enqueue(new Mahasiswa("234172003", "Cintia"));
        System.out.println();
        antrian.displaySize();
        antrian.peek();
        System.out.println();
        antrian.dequeue();
        System.out.println("\nSetelah satu mahasiswa dipanggil:");
        antrian.printAll();
        antrian.displaySize();
        System.out.println();
        antrian.clear();
        antrian.printAll();
    }
}