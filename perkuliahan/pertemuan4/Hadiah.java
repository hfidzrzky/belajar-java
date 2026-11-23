package pertemuan4;

import java.util.Scanner;

public class Hadiah {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int belanja = 0;

        System.out.print("Total belanja Rp: ");
        belanja = input.nextInt();

        if(belanja > 100000) {
            System.out.println("\nSelamat anda mendapatkan hadiah");
        }

        System.out.println("\nTerimakasih");

        input.close();
    }
}