package Jobsheet09.LatihanInterface;

public class Main {
    public static void main(String[] args) {
        Kipas kipas = new Kipas("Standing Fan", 250000, "Putih", "Maspion");
        TV tv = new TV("LED", 20, 3500000, "Hitam", "Samsung");
        Kulkas kulkas = new Kulkas(2, 4000000, "Silver", "Sharp");
        SmartFridge smartFridge = new SmartFridge(10, 2, 8000000, "Hitam", "LG");
        smartFridge.setTipe(1);

        System.out.println(kipas.getInfo());
        System.out.println(tv.getInfo());
        System.out.println(kulkas.getInfo());
        System.out.println(smartFridge.getInfo());

        tv.naikkanVolume(5);
        smartFridge.turunkanVolume(3);
        System.out.println("Setelah ubah volume:");
        System.out.println(tv.getInfo());
        System.out.println(smartFridge.getInfo());
    }
}