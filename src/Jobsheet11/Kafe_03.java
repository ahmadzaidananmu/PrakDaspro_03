package Jobsheet11;
import java.util.Scanner;
public class Kafe_03 {

    public static int jumlahMenu() {
        return 6;
    }

    public static void main(String[] args) {
        Scanner zaeStr = new Scanner (System.in);
        Scanner zaeInt = new Scanner (System.in);
        String nama,isMember;
        int jamKunjung;
        System.out.print("Nama : ");
        nama=zaeStr.nextLine();
        System.out.print("Member? (y/t): ");
        isMember=zaeStr.nextLine();
        System.out.print("jam kunjung : ");
        jamKunjung=zaeInt.nextInt();

        menu(nama,isMember,jamKunjung);

        System.out.print("Masukkan nomor menu : ");
        int pilihanMenu=zaeInt.nextInt();
        System.out.print("Jumlah item dipesan : ");
        int banyakItem=zaeInt.nextInt();

        int totalBayar=hitungTotalHarga03(pilihanMenu, banyakItem);
        System.out.println("Total harga pesanan anda : "+totalBayar);
        System.out.println("Jumlah menu : "+jumlahMenu());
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

}
