package Praktikum14;

import java.util.ArrayList;
import java.util.Collections;

public class SortingDemo {
    public static void main(String[] args) {
        ArrayList<String> daftarSiswa = new ArrayList<>(); 
        daftarSiswa.add("Zainab"); 
        daftarSiswa.add("Andi"); 
        daftarSiswa.add("Rara"); 

        System.out.println("Sebelum diurutkan: " + daftarSiswa);
        
        // Melakukan pengurutan data String
        Collections.sort(daftarSiswa); 
        
        System.out.println("Setelah diurutkan: " + daftarSiswa); 
    }
}