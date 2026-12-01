import java.util.Scanner;

public class RekapLaundry07 {
    static Scanner sc = new Scanner(System.in);
    static int bacaint(String pesan) {
        System.out.print(pesan);
        return Integer.parseInt(sc.nextLine().trim());
    }
    static void inputData(int[][] data, String[] layanan, String[] hari) {
        for (int i=0; i < data.length; i++) {
            System.out.println("\nLayanan: " +layanan[i]);
            for (int j=0; j < data[i].length; j++) {
                data[i][j] = bacaint("Berat cucian hari " + hari[j] + " (kg): ");
            }
        }
    }
    static void garis(int jumlahHari) {
        System.out.print("+--------------+----------+");
        for (int j=0; j < jumlahHari; j++) {
            System.out.print("----------+");
        }
        System.out.println("----------+");
    }
    static void tampilTabel(int[][] data, String[] layanan, int[] harga, String[] hari) {
        int[] totalHari = new int[hari.length];
        int totalSemua = 0;

        garis(hari.length);
        System.out.printf("| %-12s | %-8s |", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf(" %-8s |", h);
        }
        System.out.printf("%-8s |%n", "Total");
        garis(hari.length);

        for (int i = 0; i < data.length; i++) {
            System.out.printf("| %-12s | %-8s |", layanan[i], "Rp" + harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf(" %8d |", data[i][j]);
                totalHari[j] += data[i][j];
            }
            int totalLayanan = totalPerLayanan(data, i);
            totalSemua += totalLayanan;
            System.out.printf(" %8d |%n", totalLayanan);
        }
        
        garis(hari.length);
        System.out.printf("| %-12s | %-8s |", "Total/hari", "");
        for (int j=0; j < hari.length; j++) {
            System.out.printf(" %8d |", totalHari[j]);
        }
        System.out.printf(" %-8d |%n", totalSemua);
        garis(hari.length);
    }

    static int totalPerLayanan (int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi (int[][] data, String[] layanan) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan (data, i) > totalPerLayanan (data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan total berat tertinggi: " + layanan [idxMax]+ " (" + totalPerLayanan (data, idxMax) + " kg)");
    }

    static int hariTersibuk (int[][] data) {
        int jumlahHari = data[0].length;
        int idxMax = 0;
        int totalMax = -1;
        for (int j = 0; j < jumlahHari; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > totalMax) {
                totalMax = totalHari;
                idxMax = j;
            }
        }
        return idxMax;
    }

    static void tampilPendapatan (int[][] data, String[] layanan, int[] harga) {
        int totalPendapatan = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan (data, i) * harga[i];
            System.out.println(layanan[i] + ": Rp" + pendapatan);
            totalPendapatan += pendapatan;
        }
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] harga = {6000, 8000, 5000, 12000};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        int[][] data = new int[layanan.length][hari.length];

        inputData(data, layanan, hari);

        System.out.println("\n=== REKAP BERAT CUCIAN (kg) ===");
        tampilTabel(data, layanan, harga, hari);
        
        System.out.println("\n=== Total Berat per Layanan ===");
        for (int i=0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(data, i) + "kg");
        }
        System.out.println();
        tampilLayananTertinggi(data, layanan);
        int idxHari = hariTersibuk(data);
        int totalHari = 0;
        for (int i=0; i < data.length; i++) {
            totalHari += data[i][idxHari];
        }
        System.out.println("Hari tersibuk: " + hari [idxHari] + " (" + totalHari + " kg)");
        System.out.println("\n=== Pendapatan 6 Hari ===");
        tampilPendapatan (data, layanan, harga);
    }
}