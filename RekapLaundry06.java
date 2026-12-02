package Jobsheet11;

import java.util.Scanner;

public class RekapLaundry06 {

    static String[] namaLayanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
    static int[] hargaPerKg = {6000, 8000, 5000, 12000};
    static String[] namaHari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

    static void inputData(int[][] data) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < data.length; i++) {
            System.out.println("Input berat cucian (kg) untuk layanan " + namaLayanan[i] + ":");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  " + namaHari[j] + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data) {
        System.out.println("\n=== TABEL REKAP BERAT CUCIAN (KG) ===");
        System.out.printf("%-15s %-10s ", "Layanan", "Harga/kg");
        for (String hari : namaHari) {
            System.out.printf("%-8s ", hari);
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s Rp%-8d ", namaLayanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-8d ", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data) {
        int idxMax = 0;
        int maxBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < data.length; i++) {
            int berat = totalPerLayanan(data, i);
            if (berat > maxBerat) {
                maxBerat = berat;
                idxMax = i;
            }
        }
        System.out.println("\nLayanan dengan berat tertinggi : " + namaLayanan[idxMax] + " (" + maxBerat + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int maxHarian = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > maxHarian) {
                maxHarian = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    static void hitungPendapatan(int[][] data) {
        int totalPendapatanSemua = 0;
        System.out.println("\n=== PENDAPATAN PER LAYANAN ===");
        for (int i = 0; i < data.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatan = beratLayanan * hargaPerKg[i];
            totalPendapatanSemua += pendapatan;
            System.out.printf("%-15s : %d kg x Rp%d = Rp%d\n",
                    namaLayanan[i], beratLayanan, hargaPerKg[i], pendapatan);
        }
        System.out.println("Total Pendapatan Selama 6 Hari : Rp" + totalPendapatanSemua);
    }

    public static void main(String[] args) {
        int[][] dataCucian = new int[4][6];

        inputData(dataCucian);
        tampilTabel(dataCucian);
        tampilLayananTertinggi(dataCucian);

        int idxSibuk = hariTersibuk(dataCucian);
        System.out.println("Hari tersibuk                  : " + namaHari[idxSibuk]);

        hitungPendapatan(dataCucian);
    }
}