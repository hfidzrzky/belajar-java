package pertemuan4;

import java.util.Scanner;

public class LampuLaluLintas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String lampu;

        System.out.print("Inputkan nama warna: ");
        lampu = input.nextLine();

        switch (lampu) {
            case "merah":
                System.out.println("Lampu merah, berhenti!");
                break;
            case "kuning":
                System.out.println("Lampu kuning, harap hati-hati!");
                break;
            case "hijau":
                System.out.println("Lampu hijau, silakan jalan!");
                break;
            default:
                System.out.println("Warna lampu salah!");
        }

        input.close();
    }
}