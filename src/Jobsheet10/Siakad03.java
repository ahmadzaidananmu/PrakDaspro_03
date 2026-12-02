package Jobsheet10;
import java.util.Scanner;
public class Siakad03 {
    public static void main(String[] args) {
        Scanner zae = new Scanner (System.in);
        int baris=0,kolom=0;
        System.out.print("Jumlah Mahasiswa : ");
        baris=zae.nextInt();
        System.out.print("Jumlah matkul : ");
        kolom=zae.nextInt();
        int nilai[][]= new int[baris][kolom];

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Input nilai mahasiswa ke-"+(i+1));
            double totalPerSiswa=0;
            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai matkul "+(j+1)+" : ");
                nilai[i][j]=zae.nextInt();
                totalPerSiswa+=nilai[i][j];
            }
            System.out.println("Nilai rata-rata :"+totalPerSiswa/nilai[i].length);
        }
        System.out.println("\n==================================");
        System.out.println("Rata-rata nilai tiap matkul : ");

        for (int i = 0; i < nilai[0].length; i++) {
            double totalPerMatkul=0;
            for (int j = 0; j < nilai.length; j++) {
                totalPerMatkul+=nilai[j][i];
            }
            System.out.println("Mata kuliah "+(i+1)+" : "+totalPerMatkul/nilai.length);
        }
        zae.close();
    }
}
