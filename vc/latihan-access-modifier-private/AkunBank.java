public class AkunBank {
    private final double saldo;
    private final String nama;

    public AkunBank(String nama, double saldo) {
        this.nama = nama;
        this.saldo = saldo;
    }

    public void showSaldo() {
        System.out.println("SaldoBrimo : Rp. " + this.saldo);
        System.out.println("Nama : " + this.nama);
    }
}