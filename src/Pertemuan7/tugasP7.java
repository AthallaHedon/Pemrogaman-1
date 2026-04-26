package Pertemuan7;
import java.util.Scanner;

public class tugasP7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Klasifikasi Suhu ===");
        System.out.print("Masukkan suhu dalam Celsius: ");
        double celsius = input.nextDouble();

        // Rumus Perhitungan Konversi
        double fahrenheit = (celsius * 9/5) + 32;
        double kelvin = celsius + 273.15;
        double reaumur = celsius * 4/5;

        // Menampilkan Hasil Konversi
        System.out.println("\n--- Hasil Konversi ---");
        System.out.printf("Fahrenheit: %.2f°F\n", fahrenheit);
        System.out.printf("Kelvin    : %.2fK\n", kelvin);
        System.out.printf("Reaumur   : %.2f°R\n", reaumur);
        
        System.out.println("-----------------------");

        // Penentuan Grade Berdasarkan Suhu Celsius
        System.out.print("Hasil Klasifikasi: ");
        if (celsius >= 40) {
            System.out.println("Grade A (Sangat Panas)");
        } else if (celsius >= 30) {
            System.out.println("Grade B (Panas/Hangat)");
        } else if (celsius >= 20) {
            System.out.println("Grade C (Normal/Sejuk)");
        } else if (celsius >= 10) {
            System.out.println("Grade D (Dingin)");
        } else {
            System.out.println("Grade E (Sangat Dingin/Beku)");
        }
        
        System.out.println("-----------------------");
        input.close();
    }
}