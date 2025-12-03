import java.util.Scanner;

public class NomorTujuh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah jenis cookies: ");
        int n = sc.nextInt();
        sc.nextLine(); // membersihkan enter

        String[] nama = new String[n];
        int[] hargaProduksi = new int[n];
        int[] hargaJual = new int[n];
        int[] terjual = new int[n];

        int[] totalBiaya = new int[n];
        int[] totalPendapatan = new int[n];
        int[] labaRugi = new int[n];
        String[] status = new String[n];

        int totalKeseluruhan = 0;
        int labaTertinggi = Integer.MIN_VALUE;
        String cookiesLabaTertinggi = "";

        for (int i = 0; i < n; i++) {
            System.out.println("\nCookies ke-" + (i + 1) + ":");

            System.out.print("Nama cookies: ");
            nama[i] = sc.nextLine();

            System.out.print("Harga produksi per bungkus: ");
            hargaProduksi[i] = sc.nextInt();

            System.out.print("Harga jual per bungkus: ");
            hargaJual[i] = sc.nextInt();

            System.out.print("Jumlah terjual: ");
            terjual[i] = sc.nextInt();
            sc.nextLine(); // bersihkan enter

            // Perhitungan
            totalBiaya[i] = hargaProduksi[i] * terjual[i];
            totalPendapatan[i] = hargaJual[i] * terjual[i];
            labaRugi[i] = totalPendapatan[i] - totalBiaya[i];

            // Tentukan status
            if (labaRugi[i] > 0) {
                status[i] = "Laba";
            } else if (labaRugi[i] < 0) {
                status[i] = "Rugi";
            } else {
                status[i] = "Impas";
            }

            // Hitung total keseluruhan
            totalKeseluruhan += labaRugi[i];

            // Cari laba terbesar
            if (labaRugi[i] > labaTertinggi) {
                labaTertinggi = labaRugi[i];
                cookiesLabaTertinggi = nama[i];
            }
        }

        // Output
        System.out.println("\n--------------------------------------------------------------");
        System.out.println("Nama Cookies       | Total Biaya | Total Pendapatan | Laba/Rugi | Status");
        System.out.println("--------------------------------------------------------------");

        for (int i = 0; i < n; i++) {
            System.out.printf("%-18s | Rp%d | Rp%d | Rp%d | %s\n",
                    nama[i], totalBiaya[i], totalPendapatan[i], labaRugi[i], status[i]);
        }

        System.out.println("--------------------------------------------------------------");
        System.out.println("Total Laba/Rugi Keseluruhan: Rp" + totalKeseluruhan);
        System.out.println("Cookies dengan Laba Tertinggi: " + cookiesLabaTertinggi +
                           " (Rp" + labaTertinggi + ")");

        sc.close();
    }
}

