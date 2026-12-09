package pertemuan9.inheritance1;

public class Sepeda {
    String warna;
    int tahunProduksi;
    int gir;

    void setGir(int pertambahanGir) {
        gir = gir + pertambahanGir;
    }

    int getGir() {
        return gir;
    }

    public static void main(String[] args) {
        Sepeda sepedaku = new Sepeda();

        sepedaku.warna = "Hitam";
        sepedaku.tahunProduksi = 2006;
        sepedaku.gir = 2;
        sepedaku.setGir(2);

        System.out.println("Kring-kring Sepedaku..");
        System.out.println("Sepedaku berwarna : " + sepedaku.warna);
        System.out.println("Diproduksi tahun  : " + sepedaku.tahunProduksi);
        System.out.println("Tambah gir        : " + sepedaku.gir);
        System.out.println("Pertambahan       : " + sepedaku.getGir());
    }
}
