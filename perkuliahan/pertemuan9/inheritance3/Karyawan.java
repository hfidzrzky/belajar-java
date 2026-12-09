package pertemuan9.inheritance3;

public class Karyawan {
    String nama;
    String divisi;
    int gajiPokok;

    void tambahGaji(int bonus) {
        gajiPokok = gajiPokok + bonus;
    }

    int getGajiPokok() {
        return gajiPokok;
    }
}
