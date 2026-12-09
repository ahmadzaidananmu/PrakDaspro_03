package Jobsheet11;
import java.util.Scanner;
public class Kafe_03 {

    public static void main(String[] args) {
        Scanner zaeStr = new Scanner (System.in);
        Scanner zaeInt = new Scanner (System.in);
        String nama,isMember;
        int jamKunjung,totalBayar=0;
        System.out.print("Nama : ");
        nama=zaeStr.nextLine();
        System.out.print("Member? (y/t): ");
        isMember=zaeStr.nextLine();
        System.out.print("jam kunjung : ");
        jamKunjung=zaeInt.nextInt();
        
        menu(nama,isMember,jamKunjung);
        
        System.out.print("Berapa menu yang ingin dipesan: ");
        int jumlahMenu=zaeInt.nextInt();
        
        
        for (int i = 0; i < jumlahMenu; i++) {   
            int bayar;  
            int pilihanMenu=0;               
            do {
                System.out.print("Masukkan nomor menu ke-"+(i+1)+" : ");
                pilihanMenu=zaeInt.nextInt();
                if (pilihanMenu<1||pilihanMenu>6) {
                    System.out.println("Menu tidak tersedia,input ulang..");
                }
            } while (pilihanMenu<1||pilihanMenu>6);                     
            System.out.print("Jumlah menu ke-"+(i+1)+" dipesan : ");
            int banyakItem=zaeInt.nextInt();
            
            bayar=hitungTotalHarga03(pilihanMenu, banyakItem);
            totalBayar+=bayar;
        }
        System.out.print("Masukkan kode promo : ");
        String kodePromo = zaeStr.nextLine();
        
        boolean statusMember = isMember.equalsIgnoreCase("y");
        
        int nominalDiskon = hitungDiskon(totalBayar, kodePromo, statusMember);
        int totalAkhir = totalBayar - nominalDiskon;

        System.out.println("Total harga pesanan anda : " + totalBayar);
        System.out.println("Besar diskon             : " + nominalDiskon);
        System.out.println("Total yang harus dibayar : " + totalAkhir);
        zaeInt.close();
        zaeStr.close();
    }

    public static int hitungTotalHarga03(int pilihanMenu,int banyakItem){
        int hargaItems[]={15_000,20_000,22_000,12_000,10_000,18_000};
        
        int hargaTotal=hargaItems[pilihanMenu-1]*banyakItem;
        return  hargaTotal;
    }

    public static void menu(String namaPelanggan, String isMember, int jamKunjung) {
        System.out.println("Selamat datang "+namaPelanggan+"!");

        if (isMember.equalsIgnoreCase("y")) {
            System.out.println("Anda adalah member, dapat diskon 10% untuk tiap pembelian");
        }
        if (jamKunjung>=14&&jamKunjung<=16) {
            System.out.println("Happy hour, diskon 20% untuk mminuman");
        }

        System.out.println("===========MENU KAFE ZAE==========");
        System.out.println("1. Kopi ireng\t---\tRp.15,000");
        System.out.println("2. Cappuchina\t---\tRp.20,000");
        System.out.println("3. Latte\t---\tRp.22,000");
        System.out.println("4. Teh tarik\t---\tRp.12,000");
        System.out.println("5. Roti bakar\t---\tRp.10,000");
        System.out.println("6. Mie goyeng\t---\tRp.18,000");
        System.out.println("==================================");
        System.out.println("Silahkan pilih menu yang ingin dipesan");
    }
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persenDiskon = 0;

        if (kodePromo.equals("DISKON50")) {
            persenDiskon += 50;
        } else if (kodePromo.equals("DISKON30")) {
            persenDiskon += 30;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            persenDiskon += 10;
        }
        int diskon = (total * persenDiskon) / 100;
        return diskon;
    }
    
}
