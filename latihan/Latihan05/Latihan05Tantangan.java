package latihan.Latihan05;
import java.util.Locale;
import java.util.Scanner;

public class Latihan05Tantangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("""
            ==============================
                KASIR KANTIN INTERAKTIF
            ==============================
                """);

        int totalItem = 0;
        double totalBiaya = 0;
        int pilihan;

        do {
            System.out.println("\n--- MENU PILIHAN ---");
            System.out.println("1. Tambah Transaksi Belanja");
            System.out.println("2. Selesai & Cetak Struk Pembayaran");

            System.out.print("Pilih Opsi (1/2): ");
            pilihan = input.nextInt();

            if(pilihan == 1) {
                System.out.print("\nMasukkan harga barang (Rp): ");
                double harga = input.nextDouble();

                if(harga <= 0) {
                    System.out.println("Harga tidak valid! harus lebih dari 0");
                    continue;
                }

                totalItem++;
                totalBiaya += harga;
                System.out.printf("Item ke -%d berhasil di catat (+Rp %,.0f%n)", totalItem, harga);
                
            } else if(pilihan != 2) {
                System.out.println("Input tidak valid! Harap masukkan Angka (1/2)");
            }

        } while (pilihan != 2);

        double diskon = 0;
        if(totalBiaya >= 100000) {
            diskon = totalBiaya * 0.10;
        }

        double totalAkhir = totalBiaya - diskon;

        System.out.println("\n==================================================");
        System.out.println("             STRUK RESMI PEMBAYARAN               ");
        System.out.println("==================================================");
        System.out.printf("Total Item Dibeli   : %d item%n", totalItem);
        System.out.printf("Total Tagihan       : Rp %,.0f%n", totalBiaya);
        System.out.printf("Potongan Diskon (10%%): Rp %,.0f%n", diskon);
        System.out.println("--------------------------------------------------");
        System.out.printf("TOTAL AKHIR DIBAYAR : Rp %,.0f%n", totalAkhir);
        System.out.println("==================================================");
        System.out.println("Terima kasih telah berbelanja!");

        input.close();
    }
}