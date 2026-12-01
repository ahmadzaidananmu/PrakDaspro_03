package Jobsheet10;
import java.util.Scanner;
public class BioskopWithScanner03 {
    public static void main(String[] args) {
        Scanner zae = new Scanner (System.in);
        int baris,kolom;
        String nama,pilihan;
        String penonton[][] =new String [4][2];

        while (true) {
            System.out.print("Masukkan nama: ");
            nama=zae.nextLine();
            System.out.print("Masukkan baris: ");
            baris=zae.nextInt();
            System.out.print("Masukkan kolom: ");
            kolom=zae.nextInt();
            zae.nextLine();
            
            penonton[baris-1][kolom-1]=nama;
            
            System.out.print("input penonton lain? (y/n) : ");
            pilihan=zae.nextLine();
            
            if (pilihan.equalsIgnoreCase("n")) {
                break;
            }
        }
    zae.close();
    }
}
