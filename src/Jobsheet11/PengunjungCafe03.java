package Jobsheet11;

public class PengunjungCafe03 {

    static void daftarPengunjung(int nomorMeja,String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
       for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static void main(String[] args) {
        String tamu[]={"ali","baba","cece"};
        daftarPengunjung(1,tamu);

        int total1 = hitungTotalBelanja(15_000);
        int total3 = hitungTotalBelanja(15_000, 20_000, 12_000);
        int total5 = hitungTotalBelanja(15_000, 20_000, 22_000, 12_000, 10_000);

        System.out.println("Total belanja (1 item) : " + total1);
        System.out.println("Total belanja (3 item) : " + total3);
        System.out.println("Total belanja (5 item) : " + total5);
    }
    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }
}