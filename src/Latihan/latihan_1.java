package Latihan;
import java.util.Scanner;
public class latihan_1 {
    public static void main(String[] args) {
        Scanner zae = new Scanner (System.in);
        
        int[] nilai = new int[5];
        int jumlahGagal=0;
        double rata;
        String status;
        
        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Input nilai ke-"+(i+1)+" : ");
            nilai[i]=zae.nextInt();
            if (nilai[i]==0) {
                jumlahGagal++;
            }
        }
        rata=hitungRata(nilai,jumlahGagal);
        status=tentukanStatus(rata);
        System.out.println("Rata-rata :"+rata);
        System.out.println("Status : "+status);

        zae.close();
    }
    public static double hitungRata(int[] nilai,int jumlahGagal ){
        int jumlah=0;
        double rata;

        for (int i = 0; i < nilai.length; i++) {
            jumlah+=nilai[i];
        }
        rata= (double) jumlah/(nilai.length-jumlahGagal);
        return rata;
    }
    public static String tentukanStatus(double rata){
        String status;
        if (rata>=20) {
            status="Layak";
        }else status="tidak Layak";
        return status;
    }
}
