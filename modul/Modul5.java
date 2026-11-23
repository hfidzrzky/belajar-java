import java.util.Scanner;

public class Modul5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== DEMO 1 FOR LOOP (Iterasi Terhitung ===");
        System.out.print("Input jumlah pengulangan roket meluncur: ");
        int hitunganMundur = input.nextInt();

        for(int i = hitunganMundur; i >= 1; i--) {
            System.out.printf("Hitungan mundur ke -%d Mesin aktif!%n", i);
        }
        System.out.println("Roket meluncur keluar angkasa");

        System.out.println("\n=== DEMO 2 WHILE LOOP (Berdasarkan kondisi dinamis) ===");

        int energiBaterai = 50;
        int putaranRobot = 0;

        while(energiBaterai > 10) {
            putaranRobot++;
            energiBaterai -= 15;

            System.out.printf("Robot patroli putaran ke-%d (Sisa Baterai: %d%%)%n", putaranRobot, energiBaterai);
        }
        System.out.println("Baterai menipis! Robot harus ke dock pengisian!");

        System.out.println("\n=== DEMO 3 DO-WHILE LOOP (Minimal jalan sekali) ===");

        int pinRahasia = 1234;
        int inputPin;
        int percobaan = 0;

        do {
            percobaan++;
            System.out.print("input PIN anda: ");
            inputPin = input.nextInt();

            if(inputPin == pinRahasia) {
                System.out.println("authentikasi berhasil!");
                break;
            } else {
                System.out.printf("PIN anda salah (percobaan -%d)%n", percobaan);
            }

            if(percobaan >= 3) {
                System.out.printf("akun terkunci sementara! karena %dx percobaan!", percobaan);
                break;
            }

        } while (inputPin != pinRahasia);

        System.out.println("\n=== DEMO 4: PENGGUNAAN CONTINUE & BREAK ===");
        System.out.println("Mencetak bilangan ganjil 1 s/d 10 (melewati genap):");

        for(int angka = 1; angka <= 10; angka++) {
            if (angka % 2 == 0) {
                continue;
            }
            System.out.printf("angka ganjil terpilih -%d%n", angka);
        }

        input.close();
    }
}