package Teori12.Polimorfisme;

class TenagaKependidikan extends Pegawai {
    String bagian;

    TenagaKependidikan(String nama, String nip, String bagian) {
        super(nama, nip);
        this.bagian = bagian;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Bagian : " + bagian);
    }

    @Override
    void bekerja() {
        System.out.println(nama + " (Tenaga Kependidikan) sedang melayani urusan administrasi.");
    }

    void melayaniAdministrasi() {
        System.out.println(nama + " melayani administrasi di bagian " + bagian + ".");
    }
}