package Jobsheet10;
import java.util.Scanner;
public class BioskopWithScanner03 {
    public static void main(String[] args) {
        Scanner zae = new Scanner (System.in);
        int baris,kolom;
        String nama,pilihan="n";
        String penonton[][] =new String [4][2];
        
        int menu;
        do {
            System.out.println("=================================");
            System.out.println("Menu : \n1. Input data penonton\n2. Tampilkan data penonton\n3. Exit");
            System.out.print("Masukkan pilihan menu : ");
            menu=zae.nextInt();
            zae.nextLine();
            
            if (menu==1) {
                System.out.print("Masukkan nama: ");
                nama=zae.nextLine();
                boolean gantiKursi=false;
                do {
                    do {
                        System.out.print("Masukkan baris: ");
                        baris=zae.nextInt();
                        if (baris<1||baris>penonton.length) {
                            System.out.println("Error, input ulang...");
                        }
                    } while (baris<1||baris>penonton.length);
                    do {
                        System.out.print("Masukkan kolom: ");
                        kolom=zae.nextInt();
                        if (kolom<1||kolom>penonton.length) {
                            System.out.println("Error, input ulang...");
                        }
                    } while (kolom<1||kolom>penonton.length);
                    zae.nextLine();
                    if (penonton[baris-1][kolom-1]==null) {
                        penonton[baris-1][kolom-1]=nama;
                        gantiKursi=false;
                    }else {
                        System.out.println("Kursi sudah dipilih, pilih kursi ulang...");
                        gantiKursi=true;
                    }
                } while (gantiKursi==true);
                
            }else if (menu==2) {
                for (int i = 0; i < penonton.length; i++) {
                    for (int j = 0; j < penonton[i].length; j++) {
                        if (penonton[i][j]==null) {
                            penonton[i][j]="***";
                        }
                        System.out.print(penonton[i][j]+"  ///  ");
                        
                    }
                    System.out.println();
                }

            }else if (menu==3)break;
            else System.out.println("kode menu salah");
            
            System.out.print("Kembali ke menu? (y/n) : ");
            pilihan=zae.nextLine();
            }while (pilihan.equalsIgnoreCase("y"));
            zae.close();
    }
}
