package Pertemuan4;
import java.util.Scanner;

public class KonversiSuhu {
    public static void main(String[] args) {
        // Membuat objek Scanner untuk input dari keyboard
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Konversi Suhu ===");
        System.out.print("Masukkan suhu dalam Celsius: ");
        
        // Mengambil input suhu
        double celsius = input.nextDouble();

        // Rumus Perhitungan
        double fahrenheit = (celsius * 9/5) + 32;
        double kelvin = celsius + 273.15;
        double reaumur = celsius * 4/5;

        // Menampilkan Hasil
        System.out.println("\n--- Hasil Konversi ---");
        System.out.printf("%.2f° Celsius sama dengan:\n", celsius);
        System.out.printf("> %.2f° Fahrenheit\n", fahrenheit);
        System.out.printf("> %.2f Kelvin\n", kelvin);
        System.out.printf("> %.2f° Reaumur\n", reaumur);
        
        System.out.println("-----------------------");
        
        input.close();
    }
}