package latihan.Latihan05;
import java.util.Scanner;

public class Latihan05Dasar {
    public  static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("input angka perkalian: ");
        int angka = input.nextInt();

        for(int i = 1; i <= 10; i++) {
            System.out.printf("%d x %d = %d%n", angka, i, (angka * i));
        }

        input.close();
    }
}