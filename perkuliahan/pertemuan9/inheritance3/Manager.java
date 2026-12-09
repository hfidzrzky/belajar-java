package pertemuan9.inheritance3;

public class Manager extends Karyawan {
    private int totalGaji;

    void setTotalGaji(int tunjangan) {
        totalGaji = getGajiPokok() + tunjangan;
    }

    int getTotalGaji() {
        return totalGaji;
    }
}
