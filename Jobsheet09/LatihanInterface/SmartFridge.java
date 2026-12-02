package Jobsheet09.LatihanInterface;

public class SmartFridge extends Kulkas implements Audible {
    private int tipe;
    private int volume;

    public SmartFridge(int volume, int jumlahPintu, double harga, String warna, String merk) {
        super(jumlahPintu, harga, warna, merk);
        this.volume = volume;
    }

    public int getTipe() {
        return tipe;
    }

    public void setTipe(int tipe) {
        this.tipe = tipe;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    @Override
    public void naikkanVolume(int increment) {
        volume += increment;
    }

    @Override
    public void turunkanVolume(int decrement) {
        volume -= decrement;
    }

    @Override
    public String getInfo() {
        return "SmartFridge\n"
             + "Merk         : " + getMerk() + "\n"
             + "Warna        : " + getWarna() + "\n"
             + "Harga        : " + getHarga() + "\n"
             + "Jumlah Pintu : " + getJumlahPintu() + "\n"
             + "Tipe         : " + tipe + "\n"
             + "Volume       : " + volume + "\n";
    }
}