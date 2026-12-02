package Teori12.Polimorfisme;

class Pegawai {
    String nama;
    String nip;

    Pegawai(String nama, String nip) {
        this.nama = nama;
        this.nip = nip;
    }

    void displayInfo() {
        System.out.println("Nama : " + nama);
        System.out.println("NIP  : " + nip);
    }

    void bekerja() {
        System.out.println(nama + " sedang bekerja.");
    }
}