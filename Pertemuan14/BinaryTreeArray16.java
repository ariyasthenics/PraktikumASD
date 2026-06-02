package Pertemuan14;

public class BinaryTreeArray16 {
    Mahasiswa16[] dataMahasiswa;
    int idxLast;

    public BinaryTreeArray16() {
        this.dataMahasiswa = new Mahasiswa16[10];
        this.idxLast = -1; 
    }

    void populateData(Mahasiswa16 dataMhs[], int idxLast) {
        this.dataMahasiswa = dataMhs;
        this.idxLast = idxLast;
    }

    // Method add() untuk memasukkan data ke dalam array binary tree
    public void add(Mahasiswa16 data) {
        if (idxLast >= dataMahasiswa.length - 1) {
            System.out.println("Tree Array sudah penuh, tidak dapat menambah data.");
            return;
        }
        
        idxLast++;
        dataMahasiswa[idxLast] = data;
        System.out.println("Berhasil menambahkan " + data.nama + " di indeks ke-" + idxLast);
    }
    void traverseInOrder(int idxStart) {
        if (idxStart <= idxLast) { // [cite: 422]
            if (dataMahasiswa[idxStart] != null) { // [cite: 423]
                traverseInOrder(2 * idxStart + 1); // Left Child [cite: 424]
                dataMahasiswa[idxStart].tampilInformasi(); // Root/Parent [cite: 425]
                traverseInOrder(2 * idxStart + 2); // Right Child [cite: 426]
            }
        }
    }

    // Method traversePreOrder() berbasis indeks array
    public void traversePreOrder(int idxStart) {
        if (idxStart <= idxLast) {
            if (dataMahasiswa[idxStart] != null) {
                // 1. Tampilkan informasi Node saat ini (Root/Parent) terlebih dahulu
                dataMahasiswa[idxStart].tampilInformasi();
                
                // 2. Menuju ke Left Child: rumus (2 * indeks + 1)
                traversePreOrder(2 * idxStart + 1);
                
                // 3. Menuju ke Right Child: rumus (2 * indeks + 2)
                traversePreOrder(2 * idxStart + 2);
            }
        }
    }
}