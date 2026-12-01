import java.util.Scanner;
public class TabungKerucut07 {
    public static double luasLingkaran(double r) {
        double luas = 3.14 * r * r;
        return luas;
    }
    public static double volumeTabung(double r, double t) {
        double volumeTabung = luasLingkaran(r) * t;
        return volumeTabung;
    }
    public static double luasPermukaanTabung(double r, double t) {
        double luasPermukaanTabung = (2 * luasLingkaran(r)) + (2 * 3.14 * r * t);
        return luasPermukaanTabung;
    }
    public static double volumeKerucut(double r, double t) {
        double volumeKerucut = volumeTabung(r, t) / 3;
        return volumeKerucut;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilih;

        do {
            System.out.println("\n1. Luas lingkaran");
            System.out.println("2. Volume tabung");
            System.out.println("3. Luas permukaan tabung");
            System.out.println("4. Volume kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilihan: ");
            pilih = sc.nextInt();

            if (pilih >= 1 && pilih <= 4) {
                System.out.print("Jari-jari: ");
                double r = sc.nextDouble();

                if (pilih == 1) {
                    System.out.println("Luas lingkaran: " + luasLingkaran(r));
                } else {
                    System.out.print("Tinggi: ");
                    double t = sc.nextDouble();

                    if (pilih == 2)
                        System.out.println("Volume tabung: " + volumeTabung(r, t));
                    else if (pilih == 3)
                        System.out.println("Luas permukaan tabung: " + luasPermukaanTabung(r, t));
                    else
                        System.out.println("Volume kerucut: " + volumeKerucut(r, t));
                }
            } else if (pilih != 0) {
                System.out.println("Pilihan tidak tersedia");
            }
        } while (pilih != 0);
        sc.close();
    }
}