package Jobsheet11;

import java.util.Scanner;

public class BankSampah03 {

    static Scanner zaeInt = new Scanner(System.in);

    // a. input
    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = zaeInt.nextDouble();
        }
        return setoran;
    }

    // b. print
    static void tampilSetoran(double[] setoran) {
        System.out.println("\n--- Daftar Berat Setoran Nasabah ---");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + " : " + setoran[i] + " kg");
        }
    }

    // c. hitung setoran
    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    // d. hitung saldo
    static double hitungSaldo(double beratSetoran, double hargaPerKg) {
        double saldo = beratSetoran * hargaPerKg;
        return saldo;
    }

    // e. cari nasabah terbanyakk
    static int nasabahTerbanyak(double[] setoran) {
        int idxTerbanyak = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxTerbanyak]) {
                idxTerbanyak = i;
            }
        }
        return idxTerbanyak;
    }

    public static void main(String[] args) {
        final double HARGA_PER_KG = 3000.0;

        System.out.print("Masukkan jumlah nasabah : ");
        int n = zaeInt.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0.");
            zaeInt.close();
            return;
        }

        double[] dataSetoran = inputSetoran(n);

        tampilSetoran(dataSetoran);

        double totalBerat = totalSetoran(dataSetoran);
        System.out.println("\nTotal berat setoran seluruh nasabah : " + totalBerat + " kg");

        System.out.println("\n--- Rincian Saldo Nasabah (Rp3.000/kg) ---");
        double totalSaldo = 0;
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldoNasabah = hitungSaldo(dataSetoran[i], HARGA_PER_KG);
            totalSaldo += saldoNasabah;
            System.out.println("Nasabah ke-" + (i + 1) + " : Rp" + saldoNasabah);
        }
        System.out.println("Total saldo seluruh nasabah : Rp" + totalSaldo);

        int idxMax = nasabahTerbanyak(dataSetoran);
        System.out.println("\nNasabah dengan setoran terbanyak : Nasabah ke-" + (idxMax + 1)
                + " dengan berat " + dataSetoran[idxMax] + " kg");

        zaeInt.close();
    }
}