package Jobsheet11;

import java.util.Scanner;

public class TabungKerucut03 {

    static double luasLingkaran(double r) {
        return 22/7 * r * r;
    }

    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }

    static double luasPermukaanTabung(double r, double t) {
        return 2 * luasLingkaran(r) + 2 * 22/7 * r * t;
    }

    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3.0;
    }

    public static void main(String[] args) {
        Scanner zaeInt = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== KALKULATOR TABUNG & KERUCUT ===");
            System.out.println("1. Luas Lingkaran");
            System.out.println("2. Volume Tabung");
            System.out.println("3. Luas Permukaan Tabung");
            System.out.println("4. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = zaeInt.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan jari-jari (r): ");
                    double r1 = zaeInt.nextDouble();
                    System.out.println("Luas Lingkaran = " + luasLingkaran(r1));
                    break;
                case 2:
                    System.out.print("Masukkan jari-jari (r): ");
                    double r2 = zaeInt.nextDouble();
                    System.out.print("Masukkan tinggi (t): ");
                    double t2 = zaeInt.nextDouble();
                    System.out.println("Volume Tabung = " + volumeTabung(r2, t2));
                    break;
                case 3:
                    System.out.print("Masukkan jari-jari (r): ");
                    double r3 = zaeInt.nextDouble();
                    System.out.print("Masukkan tinggi (t): ");
                    double t3 = zaeInt.nextDouble();
                    System.out.println("Luas Permukaan Tabung = " + luasPermukaanTabung(r3, t3));
                    break;
                case 4:
                    System.out.print("Masukkan jari-jari (r): ");
                    double r4 = zaeInt.nextDouble();
                    System.out.print("Masukkan tinggi (t): ");
                    double t4 = zaeInt.nextDouble();
                    System.out.println("Volume Kerucut = " + volumeKerucut(r4, t4));
                    break;
                case 0:
                    System.out.println("Program selesai. Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid, silakan coba lagi.");
            }
        } while (pilihan != 0);

        zaeInt.close();
    }
}
