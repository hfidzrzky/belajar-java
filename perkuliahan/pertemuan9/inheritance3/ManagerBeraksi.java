package pertemuan9.inheritance3;

public class ManagerBeraksi {
    public static void main(String[] args) {
        Manager mgr = new Manager();

        mgr.nama = "Budi Santoso";
        mgr.divisi = "Teknologi Informasi";
        mgr.gajiPokok = 5000000;

        mgr.tambahGaji(1000000);

        System.out.println("Nama Karyawan : " + mgr.nama);
        System.out.println("Divisi        : " + mgr.divisi);
        System.out.println("Gaji Pokok    : Rp " + mgr.getGajiPokok());

        mgr.setTotalGaji(2500000);
        System.out.println("Total Gaji    : Rp " + mgr.getTotalGaji());
    }
}
