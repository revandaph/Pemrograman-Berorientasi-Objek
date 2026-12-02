package Jobsheet09.LatihanInterface;

public class Kipas extends AlatElektronik {
    private String jenis;

    public Kipas(String jenis, double harga, String warna, String merk) {
        super(harga, warna, merk);
        this.jenis = jenis;
    }

    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public String getInfo() {
        return "Kipas\n"
             + "Merk   : " + getMerk() + "\n"
             + "Warna  : " + getWarna() + "\n"
             + "Harga  : " + getHarga() + "\n"
             + "Jenis  : " + jenis + "\n";
    }
}