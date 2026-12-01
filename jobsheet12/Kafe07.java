package jobsheet12;

import java.util.Scanner;

public class Kafe07 {
    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");
        if (isMember) {
            System.out.println("Anda adalah member, dpatkan diskon 10% untuk setiap pembelian!");
        }

        if ( 14 <= jamKunjung && 16 >= jamKunjung) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }
        
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.print("Silahkan pilih menu yang Anda inginkan.");
    }

    public static int hitungTotalHarga07(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;

        return hargaTotal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nama : ");
        String nama = sc.next();
        System.out.print("Apakah kamu member(true/false)? ");
        boolean member = sc.nextBoolean();
        System.out.print("Berkunjung jam : ");
        int jam = sc.nextInt();

        Menu(nama, member, jam);

        int totalHarga = 0;
        while (true) {

            System.out.print("Masukkan nomor menu (0 untuk selesai): ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu == 0) {
                break;
            }

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }

            System.out.print("Masukkan jumlah pesanan: ");
            int banyakItem = sc.nextInt();

            totalHarga += hitungTotalHarga07(pilihanMenu, banyakItem);
        }

        System.out.println("Total harga untuk pesanan Anda: Rp" + totalHarga);
    }
    
}
