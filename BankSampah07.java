import java.util.Scanner;
public class BankSampah07 {
    static Scanner sc = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }
    static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== Data Setoran ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }
    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }
    static double hitungSaldo(double berat, double hargaPerKG) {
        double saldo = berat * hargaPerKG;
        return saldo;
    }
    static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }
    public static void main(String[] args) {
        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0");
            return;
        }
        double[] setoran = inputSetoran(n);
        tampilSetoran(setoran);
        System.out.println("\nTotal setoran seluruh nasabah: " + totalSetoran(setoran) + " kg");
        System.out.println("\n=== Saldo Tiap Nasabah (Rp3.000 per kg) ===");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], 3000);
            System.out.println("Nasabah ke-" + (i + 1) + ": Rp" + (int) saldo);
        }
        int idx = nasabahTerbanyak(setoran);
        System.out.println("\nSetoran terbanyak: nasabah ke-" + (idx + 1)
                + " dengan berat " + setoran[idx] + " kg");
        sc.close();
    }
}