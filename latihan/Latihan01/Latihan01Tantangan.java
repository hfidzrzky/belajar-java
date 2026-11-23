package latihan.Latihan01;

public class Latihan01Tantangan {
    public static void main(String[] args) {
        if (args.length > 0) {
            System.out.println("Halo " + args[0] + ", selamat datang di pelatihan Java! Program berhasil dieksekusi dengan argumen input.");
        } else {
            System.out.println("Panduan penggunaan: Silakan masukkan nama kamu saat menjalankan program.");
            System.out.println("Contoh: java Latihan01Tantangan Alex");
        }
    }
}