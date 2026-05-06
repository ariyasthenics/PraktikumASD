package Pertemuan12;
public class Mahasiswa16 {
    String nama, nim, kelas;
    double ipk;
    public Mahasiswa16() {}
    public Mahasiswa16(String nama, String nim, String kelas, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.kelas = kelas;
        this.ipk = ipk;
    }
    public void tampilInformasi() {
        System.out.println(nama + " | " + nim + " | " + kelas + " | " + ipk);
    }
}