package Jobsheet11;

import java.util.Scanner;

public class RekapLaundry03 {

    static Scanner zaeInt = new Scanner (System.in);
    static Scanner zaeStr = new Scanner (System.in);

    // input
    static void inputData(int[][] data, String[] layanan) {
        System.out.println("\n=== INPUT DATA BERAT CUCIAN (kg) ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Layanan: " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Hari ke-" + (j+1) + " (kg): ");
                data[i][j] = zaeInt.nextInt();
            }
        }
    }

    // print
    static void tampilTabel(int[][] data, String[] layanan, int[] harga) {
        System.out.println("\n=== TABEL REKAP BERAT CUCIAN (kg) ===");
        System.out.print("Layanan\t\tHarga/kg\t");
        for (int j = 0; j < data[0].length; j++) {
            System.out.print("Hari ke-" + (j + 1) + "\t");
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            String tabLayanan = (layanan[i].length()<8)?"\t\t" :"\t";
            String tabHarga = (harga[i] >= 10000) ? "\t" : "\t\t";
            System.out.print(layanan[i]+tabLayanan+"Rp."+harga[i]+tabHarga);
            for (int j = 0; j < data[i].length; j++) {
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

        System.out.println("Total pendapatan selama "+data[0].length+" hari : Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah layanan : ");
        int jumlahLayanan = zaeInt.nextInt();
        System.out.print("Masukkan jumlah hari    : ");
        int jumlahHari = zaeInt.nextInt();

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        int[][] data = new int[jumlahLayanan][jumlahHari];

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + "       : ");
            layanan[i] = zaeStr.nextLine();
            System.out.print("Harga/kg layanan ke-" + (i + 1) + "   : ");
            harga[i] = zaeInt.nextInt();
        }

        inputData(data, layanan);

        tampilTabel(data, layanan, harga);

        System.out.println("\n=== TOTAL BERAT PER LAYANAN (" + jumlahHari + " HARI) ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("  " + layanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }

        tampilLayananTerbanyak(data, layanan);

        int idxSibuk = hariTersibuk(data);
        int totalHariSibuk = 0;
        for (int i = 0; i < data.length; i++) {
            totalHariSibuk += data[i][idxSibuk];
        }
        System.out.println("Hari tersibuk                        : Hari ke-" + (idxSibuk + 1)
                + " (" + totalHariSibuk + " kg)");

        tampilPendapatan(data, layanan, harga);

        zaeInt.close();
        zaeStr.close(); 
    }
}