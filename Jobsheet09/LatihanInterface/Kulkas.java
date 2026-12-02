package Jobsheet09.LatihanInterface;

public class Kulkas extends AlatElektronik {
    private int jumlahPintu;

    public Kulkas(int jumlahPintu, double harga, String warna, String merk) {
        super(harga, warna, merk);
        this.jumlahPintu = jumlahPintu;
    }

    public int getJumlahPintu() {
        return jumlahPintu;
    }

    public void setJumlahPintu(int jumlahPintu) {
        this.jumlahPintu = jumlahPintu;
    }

    public String getInfo() {
        return "Kulkas\n"
             + "Merk         : " + getMerk() + "\n"
             + "Warna        : " + getWarna() + "\n"
             + "Harga        : " + getHarga() + "\n"
             + "Jumlah Pintu : " + jumlahPintu + "\n";
    }
}