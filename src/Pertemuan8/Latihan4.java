package Pertemuan8;
import java.util.Scanner;

public class Latihan4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int totalPertemuan = 21;
        double batas = 0.75 * totalPertemuan;

        System.out.print("Masukkan pilihan: ");
        int pilihan = input.nextInt();

        if(pilihan == 1) {
            System.out.print("Input kehadiran: ");
            int kehadiran = input.nextInt();

            for(int a = 1; kehadiran < batas; a++) {
                System.out.println("Kehadiran kamu " + batas + " di bawah 75%!");
                System.out.print("Input ulang kehadiran kamu: ");
                kehadiran = input.nextInt();
            }
            System.out.println("Kehadiran kamu: " + kehadiran);
        } else {
            System.out.println("Kamu tidak memilih pilihan");
        }
        System.out.println("Terima kasih sudah menggunakan program ini!");
        input.close();
    }
    
}
