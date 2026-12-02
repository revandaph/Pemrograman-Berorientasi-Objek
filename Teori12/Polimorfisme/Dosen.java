package Teori12.Polimorfisme;

class Dosen extends Pegawai {
    String mataKuliah;

    Dosen(String nama, String nip, String mataKuliah) {
        super(nama, nip);
        this.mataKuliah = mataKuliah;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Mata Kuliah : " + mataKuliah);
    }

    @Override
    void bekerja() {
        System.out.println(nama + " (Dosen) sedang mengajar di kelas.");
    }

    void mengajar() {
        System.out.println(nama + " mengajar mata kuliah " + mataKuliah + ".");
    }
}