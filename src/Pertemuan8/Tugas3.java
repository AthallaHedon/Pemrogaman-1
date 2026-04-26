package Pertemuan8;
import java.util.Scanner;

// Hitung Rata-rata Nilai Mahasiswa
public class Tugas3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double totalNilai = 0;
        int jumlahData = 0; 
        char ulang;

        System.out.println("\n=== Program Menghitung Rata-rata Nilai Mahasiswa ===");

        do {
            System.out.print("\nMasukkan nilai mahasiswa: ");
            double nilai = input.nextDouble();

            totalNilai += nilai; // Menambah jumlah nilai
            jumlahData++;        // Menambah hitungan banyaknya data

            System.out.print("\nTambah nilai lagi? (y/t): ");
            ulang = input.next().charAt(0);

        } while (ulang == 'y' || ulang == 'Y');

        // Menghitung rata-rata setelah semua data terkumpul
        if (jumlahData > 0) {
            double rataRata = totalNilai / jumlahData;
            System.out.println("\n--- Hasil Akhir ---");
            System.out.println("Banyaknya nilai : " + jumlahData);
            System.out.println("Total nilai     : " + totalNilai);
            System.out.println("Rata-rata nilai : " + rataRata);
        } else {
            System.out.println("Tidak ada data yang dimasukkan.");
        }

        input.close();
    }
}

