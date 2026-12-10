
package Tugas9;


public class no1 {
    public static void main(String[] args) {
        ContohHewan hewan = new ContohHewan();
        hewan.tampil();
    }
}

// Superclass
class MacamHewan {
    protected String dua, enam, empat, delapan;

    MacamHewan() {
        dua = "hewan berkaki dua";
        enam = "hewan berkaki enam";
        empat = "hewan berkaki empat";
        delapan = "hewan berkaki delapan";
    }
}

// Subclass
class ContohHewan extends MacamHewan {
    private String contohDua, contohEnam, contohEmpat, contohDelapan;

    ContohHewan() {
        super(); // memanggil constructor superclass
        contohDua = "kangguru, ayam, bebek";
        contohEnam = "capung, nyamuk, kupu-kupu";
        contohEmpat = "kucing, anjing, kuda";
        contohDelapan = "kepiting, belalang, laba-laba";
    }

    void tampil() {
        System.out.println("Macam-macam hewan:");
        System.out.println(" " + dua);
        System.out.println(" " + enam);
        System.out.println(" " + empat);
        System.out.println(" " + delapan);

        System.out.println("Contoh hewan:");
        System.out.println(" " + dua + ": " + contohDua);
        System.out.println(" " + enam + ": " + contohEnam);
        System.out.println(" " + empat + ": " + contohEmpat);
        System.out.println(" " + delapan + ": " + contohDelapan);
    }
}