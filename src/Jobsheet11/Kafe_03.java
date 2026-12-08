package Jobsheet11;
public class Kafe_03 {
    public static int jumlahMenu() {
        return 6;
    }
    public static void main(String[] args) {
        menu("Andi",true);
        System.out.println("Jumlah menu : "+jumlahMenu());
    }
    public static void menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang "+namaPelanggan+"!");

        if (isMember) {
            System.out.println("Anda adalah member, dapat diskon 10% untuk tiap pembelian");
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
