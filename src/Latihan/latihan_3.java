package Latihan;
import java.util.Scanner;
public class latihan_3 {//
    public static void main(String[] args) {
        Scanner zaeStr = new Scanner (System.in);
        Scanner zaeDouble = new Scanner (System.in);
        Scanner zaeChar = new Scanner (System.in);
        double kuis,uts,uas;
        double tugas[]=new double[5];
        double totalTugas=0.0,rataTugas=0.0,na;
        int jumlahMhs=0,jumlahL=0,jumlahTL=0;
        char tambah='0';
        String nama,status;
        
        do {
            totalTugas=0.0;
            System.out.print("Masukkan nama : ");
            nama=zaeStr.nextLine();
            jumlahMhs++;
            
            do {
                System.out.print("Masukkan nilai kuis : ");
                kuis=zaeDouble.nextDouble();
                if (kuis<0||kuis>100) {
                    System.out.println("Nilai tidak valid, input ulang...");
                }
            } while (kuis<0||kuis>100);
    
            do {
                System.out.print("Masukkan nilai uts  : ");
                uts=zaeDouble.nextDouble();
                if (uts<0||uts>100) {
                    System.out.println("Nilai tidak valid, input ulang...");
                }
            } while (uts<0||uts>100);
    
            do {
                System.out.print("Masukkan nilai uas  : ");
                uas=zaeDouble.nextDouble();
                if (uas<0||uas>100) {
                    System.out.println("Nilai tidak valid, input ulang...");
                }
            } while (uas<0||uas>100);
    
           
           for (int i = 0; i < tugas.length; i++) {
                do {
                    System.out.print("Masukkan tugas ke-"+(i+1)+" : ");
                    tugas[i]=zaeDouble.nextDouble();
                    if (tugas[i]<0||tugas[i]>100) {
                    System.out.println("Input tidak valid, input ulang...");
                    }
                }while (tugas[i]<0||tugas[i]>100);
                totalTugas+=tugas[i];
            } 
            rataTugas=totalTugas/tugas.length;
            na=hitungNA(kuis, uts, uas, rataTugas);
            status=tentukanStatus(na);
            if (status.equalsIgnoreCase("lulus")) {
                jumlahL++;
            }else jumlahTL++;
    
           System.out.println("rata tugas : "+rataTugas);
           System.out.println("NA : "+na);
           System.out.println("Status : "+status);

           System.out.print("Ingin tambah mahasiswa? ");
           tambah=zaeChar.next().charAt(0);
        } while (tambah=='y'||tambah=='Y');
        System.out.println("Jumlah mahasiswa : "+jumlahMhs);
        System.out.println("Jumlah mahasiswa lulus : "+jumlahL);
        System.out.println("Jumlah mahasiswa tidak lulus: "+jumlahTL);
        zaeDouble.close();
        zaeStr.close();
    }
    public static double hitungNA(double kuis,double uts,double uas,double rataTugas){
        double naKuis,naUts,naUas,naTugas,NA=0.0;
        naKuis=kuis *0.35;
        naUts=uts *0.15;
        naUas=uas *0.3;
        naTugas=rataTugas *0.2;
        NA=naKuis+naUts+naUas+naTugas;

        return NA;
    }
    public static String tentukanStatus(double na){
        String status="";
        if (na>50) {
            status="lulus";
        }else status="Tidak lulus";
        return status;
    }
}
