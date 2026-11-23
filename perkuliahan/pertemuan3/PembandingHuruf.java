package pertemuan3;

public class PembandingHuruf {
    public static void main(String[] args) {
        boolean hasil;

        hasil = 'z' == 'Z';
        System.out.println("z == Z = " + hasil);

        hasil = 'z' != 'Z';
        System.out.println("z != Z = " + hasil);

        hasil = "Mhs UTB" == "Mhs UTB";
        System.out.println("Mhs UTB == Mhs UTB = " + hasil);

        hasil = 'A' < 'B';
        System.out.println("A < B = " + hasil);
    }
}
