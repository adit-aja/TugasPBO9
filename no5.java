package Tugas9;
public class no5 {
    static class Produk {
        protected String judul, penulis;

        Produk(String judul, String penulis) {
            this.judul = judul;
            this.penulis = penulis;
        }

        void getInfoProduk() {
            System.out.println("Judul   : " + judul);
            System.out.println("Penulis : " + penulis);
        }
    }

    static class Komik extends Produk {
        Komik(String judul, String penulis) {
            super(judul, penulis);
        }

        @Override
        void getInfoProduk() {
            System.out.println("=== Komik ===");
            super.getInfoProduk();
        }
    }

    static class Games extends Produk {
        Games(String judul, String penulis) {
            super(judul, penulis);
        }

        @Override
        void getInfoProduk() {
            System.out.println("=== Games ===");
            super.getInfoProduk();
        }
    }

    public static void main(String[] args) {
        Komik komik = new Komik("Naruto", "Masashi Kishimoto");
        Games games = new Games("Minecraft", "Markus Persson");

        komik.getInfoProduk();
        games.getInfoProduk();
    }
}