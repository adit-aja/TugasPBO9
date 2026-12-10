package Tugas9;
public class no2 {
    public static void main(String[] args) {
        Segitiga s = new Segitiga(10, 6);
        s.tampilLuas();
    }
}

class BangunDatar {
    protected double alas;
    protected double tinggi;
}

class Segitiga extends BangunDatar {
    Segitiga(double alas, double tinggi) {
        this.alas = alas;      // atribut protected dari superclass
        this.tinggi = tinggi;
    }

    void tampilLuas() {
        System.out.println("Alas   : " + alas);
        System.out.println("Tinggi : " + tinggi);
        System.out.println("Luas segitiga : " + (0.5 * alas * tinggi));
    }
}