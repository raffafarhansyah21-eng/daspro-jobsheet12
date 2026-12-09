import java.util.Scanner;

public class NilaiMhs12 {
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        double nilaiAkhir = (kuis * 0.35) + (uts * 0.15) + (uas * 0.30) + (rataTugas * 0.20);

        return nilaiAkhir;
    }

    public static String tentukanStatus(double NilaiAkhir) {
        if (NilaiAkhir > 50) {
            return "LULUS";

        } else {
            return "TIDAK LULUS";

        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String tambah;

        do {

            System.out.println("\n=== INPUT DATA MAHASISWA ===");

            System.out.print("Nama mahasiswa: ");
            String nama = sc.next();
            double kuis, uts, uas;

            do {
                System.out.print("Nilai Kuis: ");
                kuis = sc.nextDouble();

                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");

                }

            } while (kuis < 0 || kuis > 100);

            do {
                System.out.print("Nilai UTS: ");
                uts = sc.nextDouble();

                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");

                }

            } while (uts < 0 || uts > 100);

            do {
                System.out.print("Nilai UAS: ");
                uas = sc.nextDouble();

                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");

                }

            } while (uas < 0 || uas > 100);
            double totalTugas = 0;

            for (int i = 0; i < 5; i++) {
                double tugas;

                do {
                    System.out.print(
                    "Nilai Tugas ke-" + (i + 1) + ": ");
                    tugas = sc.nextDouble();

                    if (tugas < 0 || tugas > 100) {
                        System.out.println(
                        "Nilai tidak valid, ulangi!");
                    }

                } while (tugas < 0 || tugas > 100);
                totalTugas += tugas;

            }

            double rataTugas = totalTugas / 5;
            double NA = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(NA);
            jumlahMahasiswa++;

            if (status.equals("LULUS")) {
                jumlahLulus++;

            } else {
                jumlahTidakLulus++;
            }
        
            System.out.println("\n=== HASIL NILAI MAHASISWA ===");
            System.out.println("Nama            : " + nama);
            System.out.println("Nilai Kuis      : " + kuis);
            System.out.println("Nilai UTS       : " + uts);
            System.out.println("Nilai UAS       : " + uas);
            System.out.println("Rata-rata Tugas : " + rataTugas);
            System.out.println("Nilai Akhir     : " + NA);
            System.out.println("Status          : " + status);

            System.out.print("\nTambah mahasiswa? (y/t): ");
            tambah = sc.next();

        } while (tambah.equalsIgnoreCase("y"));

        System.out.println("\n=== REKAP AKHIR KELAS ===");
        System.out.println("Jumlah mahasiswa      : " + jumlahMahasiswa);
        System.out.println("Jumlah mahasiswa lulus: " + jumlahLulus);
        System.out.println("Jumlah tidak lulus    : " + jumlahTidakLulus);

        sc.close();
        
    }
}
