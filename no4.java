package Tugas9;
public class no4 {
    static class Hewan {
        protected String nama;

        public void makan() {
            System.out.println(nama + " sedang makan.");
        }
    }

    static class Kucing extends Hewan {
        Kucing(String nama) {
            this.nama = nama;
        }

        public String display() {
            return nama;
        }
    }

    public static void main(String[] args) {
        Kucing kucing = new Kucing("Milo");
        System.out.println("Nama hewan: " + kucing.display());
        kucing.makan();
    }
}