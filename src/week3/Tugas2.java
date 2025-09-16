package week3;

import java.util.Scanner;

public class Tugas2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input nama
        System.out.print("Masukkan Nama Anda : ");
        String nama = input.nextLine();

        System.out.println("-----------------------------");
        System.out.println("String anda : " + nama);
        System.out.println("1. charAt");
        System.out.println("2. length");
        System.out.println("3. substring(n)");
        System.out.println("4. substring(m,n)");
        System.out.println("5. contains");
        System.out.println("6. concat");
        System.out.println("7. replace");
        System.out.println("8. split");
        System.out.println("9. lowerCase");
        System.out.println("10. upperCase");
        System.out.print("Pilih menu : ");
        int menu = input.nextInt();
        input.nextLine(); // membersihkan buffer

        switch (menu) {
            case 1:
                System.out.println("-----charAt-----");
                System.out.print("Input index : ");
                int idx = input.nextInt();
                System.out.println("Hasil : " + nama.charAt(idx));
                break;
            case 2:
                System.out.println("-----length-----");
                System.out.println("Hasil : " + nama.length());
                break;
            case 3:
                System.out.println("-----substring(n)-----");
                System.out.print("Input mulai : ");
                int start = input.nextInt();
                System.out.println("Hasil : " + nama.substring(start));
                break;
            case 4:
                System.out.println("-----substring(m,n)-----");
                System.out.print("Input mulai : ");
                int m = input.nextInt();
                System.out.print("Input akhir : ");
                int n = input.nextInt();
                System.out.println("Hasil : " + nama.substring(m, n));
                break;
            case 5:
                System.out.println("-----contains-----");
                System.out.print("Input substring : ");
                String sub = input.nextLine();
                System.out.println("Hasil : " + nama.contains(sub));
                break;
            case 6:
                System.out.println("-----concat-----");
                System.out.print("Input tambahan string : ");
                String tambahan = input.nextLine();
                System.out.println("Hasil : " + nama.concat(tambahan));
                break;
            case 7:
                System.out.println("-----replace-----");
                System.out.print("Karakter lama : ");
                char lama = input.next().charAt(0);
                System.out.print("Karakter baru : ");
                char baru = input.next().charAt(0);
                System.out.println("Hasil : " + nama.replace(lama, baru));
                break;
            case 8:
                System.out.println("-----split-----");
                System.out.print("Input pemisah : ");
                String pemisah = input.nextLine();
                String[] hasil = nama.split(pemisah);
                for (String s : hasil) {
                    System.out.println(s);
                }
                break;
            case 9:
                System.out.println("-----lowerCase-----");
                System.out.println("Hasil : " + nama.toLowerCase());
                break;
            case 10:
                System.out.println("-----upperCase-----");
                System.out.println("Hasil : " + nama.toUpperCase());
                break;
            default:
                System.out.println("Pilihan tidak valid.");
        }

        input.close();
    }
}