import java.util.Scanner;

public class Latihan1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Menggunakan double/float untuk hasil perhitungan agar presisi
        float Presensi, Tugas, UTS, UAS;
        int Kehadiran, Realisasi, nilai_tugas, nilai_uts, nilai_uas;
        
        System.out.print("Input jumlah kehadiran: ");
        Kehadiran = input.nextInt();
        System.out.print("Input jumlah realisasi: ");
        Realisasi = input.nextInt();
        System.out.print("Input nilai tugas: " );
        nilai_tugas = input.nextInt();
        System.out.print("Input nilai UTS: ");
        nilai_uts = input.nextInt();
        System.out.print("Input nilai UAS: ");
        nilai_uas = input.nextInt();

        // Tambahkan .0f agar dianggap sebagai float, bukan integer
        // Rumus presensi: (Kehadiran/Realisasi) * bobot 10%
        Presensi = ((float) Kehadiran / Realisasi) * 10.0f; 
        Tugas = nilai_tugas * 20.0f / 100.0f;
        UTS = nilai_uts * 30.0f / 100.0f;
        UAS = nilai_uas * 40.0f / 100.0f;

        System.out.println("\n=== Hasil Input ===");
        System.out.printf("Presensi: %.2f\n", Presensi);
        System.out.printf("Tugas: %.2f\n", Tugas);
        System.out.printf("UTS: %.2f\n", UTS);
        System.out.printf("UAS: %.2f\n", UAS);

        input.close(); // Praktik baik untuk menutup scanner
    }
}