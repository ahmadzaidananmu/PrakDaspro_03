package Jobsheet11;

import java.util.Scanner;

public class HitungBalokTanpaFungsi03 {
    public static void main(String[] args) {
        Scanner zaeInt = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.print("Masukkan panjang : ");
        p = zaeInt.nextInt();
        System.out.print("Masukkan lebar : ");
        l = zaeInt.nextInt();
        System.out.print("Masukkan tinggi : ");
        t = zaeInt.nextInt();

        L = p * l;
        System.out.println("Luas persegi panjang adalah " + L);
        vol = p * l * t;
        System.out.println("Volume balok adalah " + vol);

        zaeInt.close();
    }
}