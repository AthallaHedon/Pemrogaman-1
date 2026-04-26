package Pertemuan7;
import java.util.Scanner;

public class Latihan1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        // Realisasi adalah total semua pertemuan (misal 21)
        System.out.print("Input total semua pertemuan (Realisasi): ");
        int Realisasi = input.nextInt();
        
        // Kehadiran adalah jumlah kita hadir (misal 15)
        System.out.print("Input jumlah kehadiran: ");
        int Kehadiran = input.nextInt();
        
        System.out.print("Nilai Akhir: ");
        int nilaiAkhir = input.nextInt();

        System.out.println("\n=== Hasil Input ===");
        
        // Presensi adalah hasil perhitungan persentase (Kehadiran / Realisasi)
        int Presensi = (int) (((double) Kehadiran / Realisasi) * 100.0);
        
        System.out.println("Persentase Presensi: " + Presensi + "%");

        // Cek syarat minimal 75%
        if(Presensi >= 75){
            if(nilaiAkhir >= 85){
                System.out.println("Nilai: " + nilaiAkhir);
                char grade = 'A';
                System.out.println("Grade: " + grade);
            } else if(nilaiAkhir >= 75){
                System.out.println("Nilai: " + nilaiAkhir);
                char grade = 'B';
                System.out.println("Grade: " + grade);
            } else if(nilaiAkhir >= 65){
                System.out.println("Nilai: " + nilaiAkhir);
                char grade = 'C';
                System.out.println("Grade: " + grade);
            } else if(nilaiAkhir >= 50){
                System.out.println("Nilai: " + nilaiAkhir);
                char grade = 'D';
                System.out.println("Grade: " + grade);
            } else {
                System.out.println("Nilai: " + nilaiAkhir);
                char grade = 'E';
                System.out.println("Grade: " + grade);
            }
        } else {
            // Jika presensi < 75%, langsung Grade E tanpa peduli nilai akhir
            System.out.println("Nilai: " + nilaiAkhir);
            char grade = 'E';
            System.out.println("Grade: " + grade);
            System.out.println("Keterangan: Tidak Lulus karena presensi di bawah 75%");
        }
        input.close();
    }
}