package Jobsheet11;

import java.util.Scanner;

public class RekapLaundry03 {

    static Scanner zaeInt = new Scanner(System.in);
    static String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

    // input
    static void inputData(int[][] data, String[] layanan) {
        System.out.println("\n=== INPUT DATA BERAT CUCIAN (kg) ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Layanan: " + layanan[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.print("  Hari " + hari[j] + " (kg): ");
                data[i][j] = zaeInt.nextInt();
            }
        }
    }

    // print
    static void tampilTabel(int[][] data, String[] layanan, int[] harga) {
        System.out.println("\n=== TABEL REKAP BERAT CUCIAN (kg) ===");
        System.out.print("Layanan\t\tHarga/kg\t");
        for (String h : hari) {
            System.out.print(h+"\t");
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            String tabLayanan = (layanan[i].length()<8)?"\t\t" :"\t";
            String tabHarga = (harga[i] >= 10000) ? "\t" : "\t\t";
            System.out.print(layanan[i]+tabLayanan+"Rp."+harga[i]+tabHarga);
            for (int j = 0; j < hari.length; j++) {
                System.out.print(data[i][j]+"\t");
            }
            System.out.println();
        }
    }

    // totalPerLayanan
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    //menampilkan layanan dengan total berat cucian tertinggi
    static void tampilLayananTerbanyak(int[][] data, String[] layanan) {
        int idxMax = 0;
        int maxTotal = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int totalSaatIni = totalPerLayanan(data, i);
            if (totalSaatIni > maxTotal) {
                maxTotal = totalSaatIni;
                idxMax = i;
            }
        }

        System.out.println("\nLayanan dengan total berat tertinggi : " + layanan[idxMax]
                + " (" + maxTotal + " kg)");
    }

    // hariTersibuk
    static int hariTersibuk(int[][] data) {
        int jumlahHari = data[0].length;
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int i = 0; i < data.length; i++) {
            maxBeratHari += data[i][0];
        }

        for (int j = 1; j < jumlahHari; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }

        return idxHariMax;
    }

    // pendapatan
    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        System.out.println("\n=== PENDAPATAN PER LAYANAN & TOTAL ===");
        long totalPendapatan = 0;

        for (int i = 0; i < layanan.length; i++) {
            int totalKg = totalPerLayanan(data, i);
            long pendapatanLayanan = (long) totalKg * harga[i];
            totalPendapatan += pendapatanLayanan;
            System.out.println("  " + layanan[i] + " (" + totalKg + " kg x Rp" + harga[i]
                    + ") = Rp" + pendapatanLayanan);
        }

        System.out.println("Total pendapatan selama 6 hari : Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] harga = {6000, 8000, 5000, 12000};
        int[][] data = {
            {12, 15, 10, 18, 20, 25},
            {20, 18, 22, 15, 30, 35},
            {8, 5, 10, 7, 6, 12},
            {3, 6, 2, 5, 8, 10}
        };

        System.out.print("Input ulang data berat cucian? (y/t): ");
        String jawab = zaeInt.next();
        if (jawab.equalsIgnoreCase("y")) {
            inputData(data, layanan);
        }

        tampilTabel(data, layanan, harga);

        System.out.println("\n=== TOTAL BERAT PER LAYANAN (6 HARI) ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("  " + layanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }

        tampilLayananTerbanyak(data, layanan);

        int idxSibuk = hariTersibuk(data);
        int totalHariSibuk = 0;
        for (int i = 0; i < data.length; i++) {
            totalHariSibuk += data[i][idxSibuk];
        }
        System.out.println("Hari tersibuk                        : " + hari[idxSibuk]
                + " (" + totalHariSibuk + " kg)");

        tampilPendapatan(data, layanan, harga);

        zaeInt.close();
    }
}