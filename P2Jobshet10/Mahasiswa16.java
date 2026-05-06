public class Mahasiswa16 {
    String nim, nama, prodi, kelas;
    public Mahasiswa16(String nim, String nama, String prodi, String kelas)  {
        this.nim = nim;
        this.nama = nama;
        this.prodi = prodi;
        this.kelas = kelas;
    }
    public void tampilkanData() {
        System.out.println(nim + " - " + nama + " - " + prodi + " - " + kelas);
    }
}