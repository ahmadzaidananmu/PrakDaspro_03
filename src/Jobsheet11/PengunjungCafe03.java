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
    }
}