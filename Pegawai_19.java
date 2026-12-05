import java.util.Scanner;

public class Pegawai_19 {
    public static int cariJamTerbanyak(int[] jamKerjaPegawai) {
        int terbanyak = jamKerjaPegawai[0];
        for (int i = 1; i < jamKerjaPegawai.length; i++) {
            if (jamKerjaPegawai[i] > terbanyak) {
                terbanyak = jamKerjaPegawai[i];
            }
        }
        return terbanyak;
    }
    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();
        String[] namaPegawai = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("\n--- Data Pegawai ke-" + (i + 1) + " ---");
            System.out.print("Nama pegawai: ");
            namaPegawai[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                while (true) {
                    System.out.print("Jam kerja hari ke-" + (j + 1) + " (0-12): ");
                    int jam = sc.nextInt();
                    if (jam >= 0 && jam <= 12) {
                        jamKerja[i][j] = jam;
                        break;
                    } else {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                }
            }
            sc.nextLine(); 
        }

        System.out.println("\n=== REKAP JAM KERJA PER PEGAWAI ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJamPegawai = 0;
            for (int j = 0; j < 5; j++) {
                totalJamPegawai += jamKerja[i][j];
            }

            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String statusLembur = tentukanStatusLembur(totalJamPegawai);
            System.out.println(
                namaPegawai[i] +
                " | Total: " + totalJamPegawai + " jam" +" | Terbanyak: " + jamTerbanyak + " jam" +" | Status: " + statusLembur);
        }

        int[] totalPerHari = new int[5];
        int indeksHariTertinggi = 0;
        System.out.println("\n=== TOTAL JAM KERJA SELURUH PEGAWAI TIAP HARI ===");
        for (int j = 0; j < 5; j++) {
            int totalHariIni = 0;
            for (int i = 0; i < jumlahPegawai; i++) {
                totalHariIni += jamKerja[i][j];
            }
            totalPerHari[j] = totalHariIni;
            System.out.println("Hari ke-" + (j + 1) + ": " + totalHariIni + " jam");

            if (totalPerHari[j] > totalPerHari[indeksHariTertinggi]) {
                indeksHariTertinggi = j;
            }
        }
        System.out.println(
            "\nHari dengan total jam kerja tertinggi: Hari ke-" +(indeksHariTertinggi + 1) +" (" + totalPerHari[indeksHariTertinggi] + " jam)" );
        sc.close();
    }
}
