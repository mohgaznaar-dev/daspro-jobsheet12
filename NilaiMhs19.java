import java.util.Scanner;
public class NilaiMhs19 {
    static Scanner sc = new Scanner(System.in);

    static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    static double inputNilai(String label) {
        while (true) {
            System.out.print(label + " : ");
            if (sc.hasNextDouble()) {
                double nilai = sc.nextDouble();
                sc.nextLine(); 
                if (nilai >= 0 && nilai <= 100) {
                    return nilai;
                }
            } else {
                sc.nextLine(); 
            }
            System.out.println("Nilai tidak valid! Masukkan angka 0-100.");
        }
    }

    public static void main(String[] args) {
        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String jawab;

        final int MAKS = 100;
        String[] daftarNama = new String[MAKS];
        double[] daftarNA = new double[MAKS];
        String[] daftarStatus = new String[MAKS];

        System.out.println("=== REKAP NILAI MAHASISWA ===");

        do {
            System.out.println("\nMahasiswa ke-" + (jumlahMhs + 1));
            System.out.print("Nama : ");
            String nama = sc.nextLine();

            double kuis = inputNilai("Nilai Kuis");
            double uts = inputNilai("Nilai UTS");
            double uas = inputNilai("Nilai UAS");

            double[] tugas = new double[5];
            double totalTugas = 0;
            for (int i = 0; i < tugas.length; i++) {
                tugas[i] = inputNilai("Nilai Tugas " + (i + 1));
                totalTugas += tugas[i];
            }
            double rataTugas = totalTugas / tugas.length;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.println("\nNama        : " + nama);
            System.out.printf("Nilai Akhir : %.2f%n", na);
            System.out.println("Status      : " + status);

            daftarNama[jumlahMhs] = nama;
            daftarNA[jumlahMhs] = na;
            daftarStatus[jumlahMhs] = status;
            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            if (jumlahMhs == MAKS) {
                System.out.println("\nData sudah penuh.");
                break;
            }

            do {
                System.out.print("\nTambah mahasiswa? (y/t): ");
                jawab = sc.nextLine().trim();
            } while (!jawab.equalsIgnoreCase("y") && !jawab.equalsIgnoreCase("t"));

        } while (jawab.equalsIgnoreCase("y"));

        System.out.println("\n=== REKAPITULASI ===");
        System.out.printf("%-4s %-20s %-8s %s%n", "No", "Nama", "NA", "Status");
        for (int i = 0; i < jumlahMhs; i++) {
            System.out.printf("%-4d %-20s %-8.2f %s%n", i + 1, daftarNama[i], daftarNA[i], daftarStatus[i]);
        }
        System.out.println();
        System.out.println("Jumlah mahasiswa   : " + jumlahMhs);
        System.out.println("Jumlah lulus       : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus : " + jumlahTidakLulus);
    }
}    