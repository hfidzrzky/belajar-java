package pertemuan7;

public class Encapsulation {
    public static void main(String[] args) {
        EncapsutaltionDetail detail = new EncapsutaltionDetail();

        detail.setName("Muhammad Hafidz Rizki Suparlan");
        detail.setEmail("muhammadhafidzz133@gmail.com");

        System.out.println("===== DATA MAHASISWA =====");
        System.out.printf("Nama     : %s %n", detail.getName());
        System.out.printf("Email    : %s %n", detail.getEmail());
    }
}
