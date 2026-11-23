package pertemuan3;

public class Bitwise {
    public static void main(String[] args) {
        int a = 181;
        int b = 108;
        int hasil;

        hasil = a & b;
        System.out.printf("hasil dari %d & %d = %d %n", a, b, hasil);

        hasil = a | b;
        System.out.printf("hasil dari %d | %d = %d %n", a, b, hasil);

        hasil = a ^ b;
        System.out.printf("hasil dari %d ^ %d = %d %n", a, b, hasil);

        hasil = ~a;
        System.out.printf("hasil dari ~a = %d %n", hasil);

        hasil = a >> 1;
        System.out.printf("hasil dari %d >> 1 = %d %n", a, hasil);

        hasil = b << 2;
        System.out.printf("hasil dari %d << 2 = %d %n", b, hasil);
    }
}
