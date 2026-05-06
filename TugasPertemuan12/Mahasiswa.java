package TugasPertemuan12;
public class Mahasiswa {
    String nim, nama;
    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }
    public String toString() {
        return "NIM: " + nim + " | Nama: " + nama;
    }
}