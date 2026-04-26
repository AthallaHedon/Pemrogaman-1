package Pertemuan8;
import java.util.Scanner;

public class Latihan3 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("=== Perulangan For ===");
        System.out.print("Input batas: ");
        int b = input.nextInt();

        for(int a = 1; a <= b; a++ ) {
            System.out.println("Nilai ke: " + a);
        }
        input.close();
    }
    
}
