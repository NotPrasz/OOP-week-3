package week3;

import java.util.Scanner;

public class Tutorial {
    public static void main(String[] args) {
        int input;
        Scanner scanner = new Scanner(System.in);

        String[][] matkulIF = {
            {"Matematika Diskrit", 
             "Dasar-dasar Komputer", 
             "Pemrograman Berorientasi Objek"},
            {"Riset Operasi", 
             "Jaringan Komputer", 
             "Aljabar Linear"}
        };

        String[][] matkulIS = {
            {"Sistem Database"},
            {"Administrasi Database"}
        };

        System.out.println("Pilih kategori mata kuliah : ");
        System.out.println("1. Informatika\n2. Computer Engineering\n3. Information System");
        System.out.print("Pilihan : ");
        input = scanner.nextInt();

        switch(input) {
            case 1: System.out.println("Daftar mata kuliah IF : ");
                    show(matkulIF); break;
            case 2: System.out.println("Daftar mata kuliah CE : ");
                    show(matkulIF); break;
            case 3: System.out.println("Daftar mata kuliah IS : ");
                    show(matkulIS); break;
            default: System.out.println("Pilihan tidak valid");
        }
    }

    public static void show(String[][] matkul) {
        for (String[] eachMatkul : matkul) {
            for (String each : eachMatkul) {
                System.out.println(" - " + each);
            }
        }
    }
}
