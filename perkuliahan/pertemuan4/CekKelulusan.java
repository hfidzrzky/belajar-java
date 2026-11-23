package pertemuan4;

import java.util.Scanner;

public class CekKelulusan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("input nama: ");
        String nama = input.nextLine();

        System.out.print("input nilai: ");
        int nilai = input.nextInt();

        if(nilai >= 70) {
            System.out.printf("Selamat %s, nilai anda %d dan anda dinyatakan lulus", nama, nilai);
        } else {
            System.out.printf("Maaf %s anda dinyatakan tidak lulus");
        }

        input.close();
    }
}