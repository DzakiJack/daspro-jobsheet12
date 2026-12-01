public class PengunjungCafe07 {

    static void daftarPengunjung(int nomorMeja,String... namaPengunjung) {
        
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static int hitungTotalBelanja(int... harga) {
        int total = 0;

        for (int nilai : harga) {
            total += nilai;
        }
        return total;
    }

    public static void main(String[] args) {
        daftarPengunjung(5, "Ali", "Budi", "Citra");

        System.out.println("Total 1 argumen: Rp " + hitungTotalBelanja(15000));
        System.out.println("Total 3 argumen: Rp " + hitungTotalBelanja(15000, 20000, 10000));
        System.out.println("Total 5 argumen: Rp " + hitungTotalBelanja(15000, 20000, 10000, 12000, 18000));
    }
}