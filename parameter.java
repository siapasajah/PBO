class Kotak {
    int panjang;
    Kotak(int p) { panjang = p; }
}

public class PassingTest {
    // passing primitive
    static void ubahNilai(int x) {
        x = 10;
    }

    // passing object
    static void ubahKotak(Kotak k) {
        k.panjang = 10;
    }

    public static void main(String[] args) {
        int a = 5;
        ubahNilai(a);
        System.out.println("a setelah dipanggil: " + a); // tetap 5

        Kotak kotak = new Kotak(5);
        ubahKotak(kotak);
        System.out.println("Panjang kotak: " + kotak.panjang); // berubah jadi 10
    }
}