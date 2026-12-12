package Latihan;
import java.util.Scanner;
public class latihan_2 {
    public static void main(String[] args) {
        Scanner zaeInt = new Scanner (System.in);
        Scanner zaeStr = new Scanner (System.in);

        int jumPegawai;
        String[] status=new String [5];
        int[] jamTerbanyak=new int[5];
        int hariTertinggi =0,haritertinggiNya=0;
        
        System.out.print("Input jumlah pegawai : ");
        jumPegawai=zaeInt.nextInt();
        
        int[][] jamKerja= new int[jumPegawai][5];
        String[] nama= new String[jumPegawai];
        int[] totalPerpegawai=new int [jumPegawai];

        for (int i = 0; i < jamKerja.length; i++) {
            System.out.print("Input nama pegawai ke-"+(i+1)+" : ");
            nama[i]=zaeStr.nextLine();
            for (int j = 0; j < jamKerja[i].length; j++) {
                do {
                    System.out.print("Input jam kerja hari ke-"+(j+1)+" : ");
                    jamKerja[i][j]=zaeInt.nextInt();
                    if (jamKerja[i][j]<0||jamKerja[i][j]>12) {
                        System.out.println("Input tidak valid, ulangi...");
                    }else totalPerpegawai[i]+=jamKerja[i][j];
                } while (jamKerja[i][j]<0||jamKerja[i][j]>12);
            }
            System.out.println();
        }
        for (int i = 0; i < jamKerja.length; i++) {
            jamTerbanyak[i]=cariJamTerbanyak(jamKerja[i]);
            System.out.println("Jam terbanyak dalam sehari "+nama[i]+" : "+jamTerbanyak[i]);
        }

        for (int i = 0; i < jumPegawai; i++) {
            status[i]=tentukanStatusLembur(totalPerpegawai[i]);
            System.out.println("Total jam kerja selama 5 hari : "+totalPerpegawai[i]);
            System.out.println("Status pegawai "+nama[i]+" Selama 5 hari : "+status[i]);
        }

        for (int i = 0; i < jamKerja[0].length; i++) {
            int[] totalPerHari=new int[5];
            for (int j = 0; j < jamKerja.length; j++) {
                totalPerHari[i]+=jamKerja[j][i];
            }
            System.out.println("Total hari ke-"+(i+1)+" : "+totalPerHari[i]);
            if (hariTertinggi<totalPerHari[i]) {
                hariTertinggi=totalPerHari[i];
                haritertinggiNya=i+1;
            }
            zaeInt.close();
            zaeStr.close();
        }
        System.out.println("Total jam tertinggi adalah hari ke-"+haritertinggiNya+" ,dengan total jam : "+hariTertinggi);
    }
    public static int cariJamTerbanyak(int[] jamTerbanyak){
        int terbanyak=0;
        for (int i = 0; i < jamTerbanyak.length; i++) {
            if (jamTerbanyak[i]>terbanyak) {
                terbanyak=jamTerbanyak[i];
            }
        }
        return terbanyak;
    }
    public static String tentukanStatusLembur(int totalPerPegawai){
        String status;
        if (totalPerPegawai>40) {
            status="Lembur";
        }else status="Tidak Lembur";
        return status;
    }
}
