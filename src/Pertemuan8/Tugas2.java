package Pertemuan8;
import java.util.Scanner;

// Menghitung Jumlah Nilai Mahasiswa
public class Tugas2 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int total = 0;
        char ulang;

        System.out.println("\n=== Program Menghitung Jumlah Nilai Mahasiswa ===");

        do{
            System.out.print("\nMasukkan nilai mahasiswa: ");
            int nilai = input.nextInt();

            // Menjumlahkan semua nilai yang diinput
            total += nilai;

            System.out.print("\nIngin menambah nilai lagi? (y/t): ");
            ulang = input.next().charAt(0);
            input.nextLine();
        } 
        while (ulang == 'y' || ulang == 'Y');

        System.out.println("\n---------------------------");
        System.out.println("Total nilai keseluruhan: " + total);
        input.close();
    }
    
}
