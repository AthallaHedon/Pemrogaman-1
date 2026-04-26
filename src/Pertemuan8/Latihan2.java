package Pertemuan8;
import java.util.Scanner;

// Program sederhana untuk meng-input data mahasiswa
public class Latihan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char ulang;

        do {
            System.out.print("Masukkan nama: ");
            String nama = input.nextLine();

            System.out.print("Masukkan NIM: ");
            String nim = input.nextLine();

            System.out.println("Data: " + nama + " - " + nim);

            System.out.print("\nApakah Anda ingin menginput data lagi? (y/t): ");
            ulang = input.next().charAt(0);
            input.nextLine();

        } while (ulang == 'y' || ulang == 'Y');
        input.close();
    }
}
