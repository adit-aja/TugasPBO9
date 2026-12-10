package Tugas9;
public class no6 {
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
        private int jumlahHalaman;

        Komik(int jumlahHalaman, String judul, String penulis) {
            super(judul, penulis);
            this.jumlahHalaman = jumlahHalaman;
        }

        @Override
        void getInfoProduk() {
            System.out.println("=== Komik ===");
            super.getInfoProduk();
            System.out.println("Jumlah halaman : " + jumlahHalaman + " halaman");
        }
    }

    static class Games extends Produk {
        private int waktuMain;

        Games(int waktuMain, String judul, String penulis) {
            super(judul, penulis);
            this.waktuMain = waktuMain;
        }

        @Override
        void getInfoProduk() {
            System.out.println("=== Games ===");
            super.getInfoProduk();
            System.out.println("Waktu main : " + waktuMain + " jam");
        }
    }

    public static void main(String[] args) {
        Komik komik = new Komik(192, "Naruto", "Masashi Kishimoto");
        Games games = new Games(50, "Minecraft", "Markus Persson");

        komik.getInfoProduk();
        games.getInfoProduk();
    }
}