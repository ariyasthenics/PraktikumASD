package Pertemuan14;

import Pertemuan12.Node00;

public class BinaryTree16 {
        Node16 root;
        public BinaryTree16() {
            root = null;
        }
        public boolean isEmpty() {
            return root == null;
        }
        public void add(Mahasiswa16 mahasiswa) {
            Node16 newNode = new Node16(mahasiswa);
            if (isEmpty()) {
                root = newNode;
            } else {
                Node16 current = root;
                Node16 parent = null;
                while (true) {
                    parent = current;
                    if (mahasiswa.ipk < current.mahasiswa.ipk) {
                        current = current.left;
                        if (current == null) {
                            parent.left = newNode;
                            return;
                        }
                    } else {
                        current = current.right;
                        if (current == null) {
                            parent.right = newNode;
                            return;
                        }
                    }
                }
            }
        }
        boolean find(double ipk) {
            boolean result = false;
            Node16 current = root;
            while (current != null) {
                if (current.mahasiswa.ipk == ipk) {
                    result = true;
                    break;
                }else if (ipk > current.mahasiswa.ipk) {
                    current = current.right;
                }else{
                    current = current.left;
                }
            }
            return result;
        }
        void traversePreOrder(Node16 node) {
            if (node != null) {
                node.mahasiswa.tampilInformasi();
                traversePreOrder(node.left);
                traversePreOrder(node.right);
            }
        }
        void traverseInOrder(Node16 node) {
            if (node !=null) {
                traverseInOrder(node.left);
                node.mahasiswa.tampilInformasi();
                traverseInOrder(node.right);
            }
        }
        void traversePostOrder(Node16 node) {
            if (node !=null) {
                traversePostOrder(node.left);
                traversePostOrder(node.right);
                node.mahasiswa.tampilInformasi();
            }
        
        }
        Node16 getSuccessor(Node16 del) {
            Node16 successor = del.right;
            Node16 successorParent = del;
            while (successor.left !=null) {
                successorParent = successor;
                successor = successor.left;
            }
            if (successor != del.right) {
                successorParent.left = successor.right;
                successor.right = del.right;
            }
            return successor;
        }
        void delete(double ipk){
            if (isEmpty()) {
                System.out.println("Binary tree kosong");
                return;
            }
            //cari node (current) yang akan dihapus
            Node16 parent = root;
            Node16 current = root;
            boolean isLeftChild = false;
            while (current != null) {
                if(current.mahasiswa.ipk == ipk){
                    break;
                }else if (ipk < current.mahasiswa.ipk){
                    parent = current;
                    current = current.left;
                    isLeftChild = true;
                }else if(ipk > current.mahasiswa.ipk){
                    parent = current;
                    current = current.right;
                    isLeftChild = false;
                }
            }
            //penghapusan
            if (current == null) {
                System.out.println("Data tidak ditemukan");
                return;
            }else{
                //jika tidak ada anak (leaf), maka node dihapus
                if (current.left == null && current.right == null) {
                    if (current == root) {
                        root = null;
                    }else{
                        if(isLeftChild) {
                            parent.left = null;
                        }else{
                            parent.right = null;
                        }
                    }
                }else if(current.left == null) {//jika hanya punya 1 anak (kanan)
                    if (current == root) {
                        root = current.right;
                    }else{
                        if(isLeftChild) {
                            parent.left = current.right;
                        }else{
                            parent.right = current.right;
                        }
                    }
                }else if (current.right == null) {
                    if (current == root) {
                        root = current.left;
                    }else{
                        if (isLeftChild) {
                            parent.left = current.left;
                        } else {
                            parent.right = current.left;
                        }
                    }
                } else { // jika punya 2 anak
                    Node16 successor = getSuccessor(current);
                    System.out.println("Jika 2 anak, current = ");
                    successor.mahasiswa.tampilInformasi();
                    if (current == root) {
                        root = successor;

                    } else {
                        if (isLeftChild) {
                            parent.left = successor;
                        } else {
                            parent.right = successor;
                        }
                    }
                    successor.left = current.left;
                    
                }
            }
        }
        // Menambahkan node baru secara rekursif
        public void addRekursif(Mahasiswa16 mahasiswa) {
            root = addRekursifHelper(root, mahasiswa);
        }
        private Node16 addRekursifHelper(Node16 current, Mahasiswa16 mahasiswa) {
            if (current == null) {
                return new Node16(mahasiswa);
            }

            if (mahasiswa.ipk < current.mahasiswa.ipk) {
                current.left = addRekursifHelper(current.left, mahasiswa);
            } 
            else if (mahasiswa.ipk > current.mahasiswa.ipk) {
                current.right = addRekursifHelper(current.right, mahasiswa);
            }
            return current;
        }

        // Mencari dan menampilkan data Mahasiswa dengan IPK Terkecil
        public void cariMinIPK() {
            if (isEmpty()) {
                System.out.println("Tree kosong, tidak ada data IPK terkecil.");
                return;
            }
            Node16 current = root;
            while (current.left != null) {
                current = current.left;
            }
            System.out.println("Mahasiswa dengan IPK Terkecil:");
            current.mahasiswa.tampilInformasi();
        }
        // Mencari dan menampilkan data Mahasiswa dengan IPK Terbesar
        public void cariMaxIPK() {
            if (isEmpty()) {
                System.out.println("Tree kosong, tidak ada data IPK terbesar.");
                return;
            }
        Node16 current = root;
        while (current.right != null) {
            current = current.right;
        }
        System.out.println("Mahasiswa dengan IPK Terbesar:");
        current.mahasiswa.tampilInformasi();
    }
    
    // Menampilkan data mahasiswa dengan IPK di atas batas tertentu
    public void tampilMahasiswaIPKdiAtas(double ipkBatas) {
        if (isEmpty()) {
            System.out.println("Tree kosong, tidak ada data untuk dievaluasi.");
            return;
        }
        System.out.println("Daftar Mahasiswa dengan IPK di atas " + ipkBatas + ":");
        tampilIPKdiAtasHelper(root, ipkBatas);
    }

    private void tampilIPKdiAtasHelper(Node16 node, double ipkBatas) {
        if (node != null) {
            // 1. Telusuri sub-tree kiri terlebih dahulu
            tampilIPKdiAtasHelper(node.left, ipkBatas);
            
            // 2. Cek kondisi pada node saat ini (Root/Parent)
            if (node.mahasiswa.ipk > ipkBatas) {
                node.mahasiswa.tampilInformasi();
            }
            
            // 3. Telusuri sub-tree kanan
            tampilIPKdiAtasHelper(node.right, ipkBatas);
        }
    }
}