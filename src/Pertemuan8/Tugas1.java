package Pertemuan8;
import java.util.Scanner;

// Program untuk input nilai mahsiswa
public class Tugas1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char ulang;
        
        System.out.println("\n=== Program Input Nilai Mahasiswa ===");

        do{
            
            System.out.print("\nMasukkan nilai mahasiswa: ");
            int nilai = input.nextInt();

            System.out.println("Nilai mahasiswa: " + nilai);

            System.out.print("\nApakah Anda ingin menginput nilai lagi? (y/t): ");
            ulang = input.next().charAt(0);
            input.nextLine();
        }
        while(ulang == 'y' || ulang == 'Y');
       
        input.close();
    }
    
}
