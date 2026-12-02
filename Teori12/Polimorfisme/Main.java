package Teori12.Polimorfisme;

public class Main {
    static void prosesPegawai(Pegawai pegawai) {
        System.out.println("--- Memproses pegawai ---");
        pegawai.displayInfo();
        pegawai.bekerja();

        if (pegawai instanceof Dosen) {
            Dosen dosen = (Dosen) pegawai;
            dosen.mengajar();
        } else if (pegawai instanceof TenagaKependidikan) {
            TenagaKependidikan tendik = (TenagaKependidikan) pegawai;
            tendik.melayaniAdministrasi();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Pegawai pegawai1 = new Dosen("Budi Santoso", "198501012010011001", "Pemrograman Berorientasi Objek");
        Pegawai pegawai2 = new TenagaKependidikan("Siti Aminah", "199003152015022002", "Akademik");

        System.out.println("===== Pemanggilan lewat objek hasil upcasting =====");
        pegawai1.displayInfo();
        pegawai1.bekerja();
        System.out.println();
        pegawai2.displayInfo();
        pegawai2.bekerja();
        System.out.println();

        System.out.println("===== Pemanggilan lewat method prosesPegawai() =====");
        prosesPegawai(pegawai1);
        prosesPegawai(pegawai2);

        System.out.println("===== Penjelasan =====");
        System.out.println("Method bekerja() menghasilkan output berbeda walaupun dipanggil lewat");
        System.out.println("tipe Pegawai karena Java menjalankan method berdasarkan objek aslinya");
        System.out.println("(Dosen atau TenagaKependidikan) saat program berjalan, bukan berdasarkan");
        System.out.println("tipe variabelnya. Inilah polimorfisme (dynamic method dispatch), yang");
        System.out.println("bisa terjadi karena bekerja() di-override di class anak.");
    }
}