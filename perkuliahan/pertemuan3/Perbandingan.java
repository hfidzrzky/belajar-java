package pertemuan3;

public class Perbandingan {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;
        boolean hasil;

        hasil = a == b;
        System.out.printf("%d == %d = %b %n", a, b, hasil);

        hasil = a != b;
        System.out.printf("%d != %d = %b %n", a, b, hasil);

        hasil = a > b;
        System.out.printf("%d > %d = %b %n", a, b, hasil);

        hasil = a >= b;
        System.out.printf("%d >= %d = %b %n", a, b, hasil);

        hasil = a < b;
        System.out.printf("%d < %d = %b %n", a, b, hasil);

        hasil = a <= b;
        System.out.printf("%d <= %d = %b %n", a, b, hasil);
    }
}
