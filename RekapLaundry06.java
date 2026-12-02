package Jobsheet11;

import java.util.Scanner;

public class RekapLaundryModif06 {

    static void inputData(int[][] data, String[] namaLayanan, Scanner sc) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nInput berat cucian (kg) untuk layanan " + namaLayanan[i] + ":");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Hari ke-" + (j + 1) + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] namaLayanan, int[] hargaPerKg) {
        System.out.println("\n=== TABEL REKAP BERAT CUCIAN (KG) ===");
        System.out.printf("%-15s %-10s ", "Layanan", "Harga/kg");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%-10s ", "Hari ke-" + (j + 1));
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s Rp%-8d ", namaLayanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d ", data[i][j]);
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

    static void tampilLayananTertinggi(int[][] data, String[] namaLayanan) {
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

    static void hitungPendapatan(int[][] data, String[] namaLayanan, int[] hargaPerKg) {
        int totalPendapatanSemua = 0;
        System.out.println("\n=== PENDAPATAN PER LAYANAN ===");
        for (int i = 0; i < data.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatan = beratLayanan * hargaPerKg[i];
            totalPendapatanSemua += pendapatan;
            System.out.printf("%-15s : %d kg x Rp%d = Rp%d\n",
                    namaLayanan[i], beratLayanan, hargaPerKg[i], pendapatan);
        }
        System.out.println("Total Pendapatan Keseluruhan   : Rp" + totalPendapatanSemua);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan : ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari    : ");
        int jmlHari = sc.nextInt();
        sc.nextLine();

        String[] namaLayanan = new String[jmlLayanan];
        int[] hargaPerKg = new int[jmlLayanan];
        int[][] dataCucian = new int[jmlLayanan][jmlHari];

        for (int i = 0; i < jmlLayanan; i++) {
            System.out.print("\nNama layanan ke-" + (i + 1) + "  : ");
            namaLayanan[i] = sc.nextLine();
            System.out.print("Harga per kg (Rp)   : ");
            hargaPerKg[i] = sc.nextInt();
            sc.nextLine();
        }

        inputData(dataCucian, namaLayanan, sc);
        tampilTabel(dataCucian, namaLayanan, hargaPerKg);
        tampilLayananTertinggi(dataCucian, namaLayanan);

        int idxSibuk = hariTersibuk(dataCucian);
        System.out.println("Hari tersibuk                  : Hari ke-" + (idxSibuk + 1));

        hitungPendapatan(dataCucian, namaLayanan, hargaPerKg);
        sc.close();
    }
}