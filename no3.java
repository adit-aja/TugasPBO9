package Tugas9;
public class no3 {
    public static void main(String[] args) {
        Kubus k = new Kubus();
        k.setSisi(5);
        System.out.println("Sisi kubus   : " + k.getSisi());
        System.out.println("Volume kubus : " + k.hitungVolume());
    }
}

class Kubus {
    private double sisi;   // hanya bisa diakses di dalam class Kubus

    public void setSisi(double sisi) {
        this.sisi = sisi;
    }

    public double getSisi() {
        return sisi;
    }

    public double hitungVolume() {
        return sisi * sisi * sisi;
    }
}