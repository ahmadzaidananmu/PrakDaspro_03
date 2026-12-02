package Jobsheet10;
import java.util.Scanner;
public class TugasMandiri_03 {
    public static void main(String[] args) {
        Scanner zae = new Scanner (System.in);
        int survei[][]=new int [10][6];
        
        for (int i = 0; i < survei.length; i++) {//INPUT DATA
            System.out.println("===Responden "+(i+1)+"===");
            for (int j = 0; j < survei[i].length; j++) {
                System.out.print("Masukkan data "+(j+1)+" (1-5) : ");
                survei[i][j]=zae.nextInt();
            }
            System.out.println();
        }
        for (int i = 0; i < survei.length; i++) {//RATA PER BARIS
            double ratResAw=0,ratResAk;
            for (int j = 0; j < survei[i].length; j++) {
                ratResAw+=survei[i][j];
            }
            ratResAk=ratResAw/survei[i].length;
            System.out.println("Rata-rata data responden "+(i+1)+" : "+ratResAk);
        }
        System.out.println("/////////////////////////////////////");
        
        for (int i = 0; i < survei[0].length; i++) {//RATA PER KOLOM 
            double ratPerAw=0,ratPerAk;
            for (int j = 0; j < survei.length; j++) {
                ratPerAw+=survei[j][i];
            }
            ratPerAk=ratPerAw/survei.length;
            System.out.println("Rata-rata data pertanyaan "+(i+1)+" : "+ratPerAk);
        }
        System.out.println("/////////////////////////////////////");
        
        double rataKeseluruhanAw=0,rataKeseluruhanAk;
        int jumlah=0;
        for (int i = 0; i < survei.length; i++) {
            for (int j = 0; j < survei[i].length; j++) {//RATA SEMUA
                rataKeseluruhanAw+=survei[i][j];
                jumlah++;
            }
        }
        rataKeseluruhanAk=rataKeseluruhanAw/jumlah;
        System.out.println("Rata-rata Keseluruhan : "+rataKeseluruhanAk);
        zae.close();
    }
}
