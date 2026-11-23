package pertemuan4;

public class ArrayMultiDimensi {
    public static void main(String[] args) {
        String[][] nama = {
                { "pak", "bu", "mba" },
                { "joko", "susi", "dian" }
        };

        System.out.println(nama[0][0] + nama[1][0]);
        System.out.println(nama[0][1] + nama[1][1]);
        System.out.println(nama[0][2] + nama[1][0]);
        System.out.println(nama[0][2] + nama[1][2]);
    }
}