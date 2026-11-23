package latihan.Latihan05;
import java.util.Scanner;

public class Latihan05Menengah {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("""
                =========================================
                    KALKULATOR TABUNGAN BUNGA MAJEMUK
                =========================================
                """);

        System.out.print("input saldo awal: ");
        double saldoSaatIni = input.nextDouble();

        System.out.print("input target saldo: ");
        double targetSaldo = input.nextDouble();

        System.out.print("input persen bunga tahunan: ");
        double persenBunga = input.nextDouble();

        int tahun = 0;

        System.out.println("------------------------------------------");

        while (saldoSaatIni < targetSaldo) {
            tahun++;
            saldoSaatIni = saldoSaatIni + (saldoSaatIni * (persenBunga / 100));

            System.out.printf("Tahun ke -%d: Saldo Rp %,.0f%n", tahun, saldoSaatIni);
        }

        System.out.println("------------------------------------------");
        System.out.printf("Target Tercapai pada Tahun ke -%d dengan total saldo Rp %,.0f", tahun, saldoSaatIni);

        input.close();
    } 
}