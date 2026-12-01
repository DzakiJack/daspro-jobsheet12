import java.util.Scanner;

public class HitungBalok07Fungsi {

    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;    
        return Luas;
    }

    static int hitungVolume(int pjg, int lb, int t) {
        int Volume = pjg * lb * t;    
        return Volume;
    }

    public static int hitungLuasPermukaanBalok(
        int p, int l, int t) {

        int luasPermukaan = 2 * (
            hitungLuas(p, l) +
            hitungLuas(p, t) +
            hitungLuas(l, t)
        );

        return luasPermukaan;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol, lP;

        System.out.print("Masukkan panjang");
        p = input.nextInt();
        System.out.print("Masukkan lebar");
        l = input.nextInt();
        System.out.print("Masukkan tinggi");
        t = input.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas persegi panjang adalah " + L);
        vol = hitungVolume(p, l, t);
        System.out.println("Volume balok adalah " + vol);
        lP = hitungLuasPermukaanBalok(p, l, t);
        System.out.println("Luas permukaan balok adalah " + lP);
        
        input.close();
    }
}
