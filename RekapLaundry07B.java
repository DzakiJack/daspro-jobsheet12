import java.util.Scanner;

public class RekapLaundry07B {
    static Scanner sc = new Scanner(System.in);

    static int bacaInt(String pesan) {
        System.out.print(pesan);
        return Integer.parseInt(sc.nextLine().trim());
    }
    static int bacaPositif(String pesan) {
        int nilai = bacaInt(pesan);
        while (nilai <= 0) {
            System.out.println("Nilai harus lebih dari 0");
            nilai = bacaInt(pesan);
        }
        return nilai;
    }
    static String[] buatNamaHari(int jumlahHari) {
        String[] hari = new String[jumlahHari];
        for (int i = 0; i < jumlahHari; i++) {
            hari[i] = "Hari ke-" + (i + 1);
        }
        return hari;
    }
    static void inputData(int[][] data, String[] layanan, String[] hari) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nLayanan: " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                data[i][j] = bacaInt("Berat cucian " + hari[j] + " (kg): ");
            }
        }
    }
    static int lebarNama(String[] layanan) {
        int lebar = "Total/hari".length();
        for (String nama : layanan) {
            if (nama.length() > lebar) {
                lebar = nama.length();
            }
        }
        return lebar;
    }
    static void garis(int lebarNama, int jumlahHari) {
        System.out.print("+" + "-".repeat(lebarNama + 2) + "+------------+");
        for (int j = 0; j < jumlahHari; j++) {
            System.out.print("------------+");
        }
        System.out.println("------------+");
    }
    static void tampilTabel(int[][] data, String[] layanan, int[] harga, String[] hari) {
        int w = lebarNama(layanan);
        String fNama = "| %-" + w + "s | %-10s |";
        int[] totalHari = new int[hari.length];
        int totalSemua = 0;

        garis(w, hari.length);
        System.out.printf(fNama, "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf(" %-10s |", h);
        }
        System.out.printf(" %-10s |%n", "Total");
        garis(w, hari.length);

        for (int i = 0; i < data.length; i++) {
            System.out.printf(fNama, layanan[i], "Rp" + harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf(" %10d |", data[i][j]);
                totalHari[j] += data[i][j];
            }
            int totalLayanan = totalPerLayanan(data, i);
            totalSemua += totalLayanan;
            System.out.printf(" %10d |%n", totalLayanan);
        }
        garis(w, hari.length);
        System.out.printf(fNama, "Total/hari", "");
        for (int j = 0; j < hari.length; j++) {
            System.out.printf(" %10d |", totalHari[j]);
        }
        System.out.printf(" %10d |%n", totalSemua);
        garis(w, hari.length);
    }
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }
    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan total berat tertinggi: " + layanan[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }
    static int hariTersibuk(int[][] data) {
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
    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalPendapatan = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.println(layanan[i] + ": Rp" + pendapatan);
            totalPendapatan += pendapatan;
        }
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }
    public static void main(String[] args) {
        int jumlahLayanan = bacaPositif("Masukkan jumlah layanan: ");
        int jumlahHari = bacaPositif("Masukkan jumlah hari: ");

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            harga[i] = bacaInt("Harga per kg " + layanan[i] + ": ");
        }
        String[] hari = buatNamaHari(jumlahHari);
        int[][] data = new int[jumlahLayanan][jumlahHari];
        inputData(data, layanan, hari);
        System.out.println("\n=== REKAP BERAT CUCIAN (kg) ===");
        tampilTabel(data, layanan, harga, hari);
        System.out.println("\n=== Total Berat per Layanan ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }
        System.out.println();
        tampilLayananTertinggi(data, layanan);
        int idxHari = hariTersibuk(data);
        int totalHari = 0;
        for (int i = 0; i < data.length; i++) {
            totalHari += data[i][idxHari];
        }
        System.out.println("Hari tersibuk: " + hari[idxHari] + " (" + totalHari + " kg)");
        System.out.println("\n=== Pendapatan " + jumlahHari + " Hari ===");
        tampilPendapatan(data, layanan, harga);
    }
}