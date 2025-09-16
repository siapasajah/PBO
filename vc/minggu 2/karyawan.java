public class karyawan{
    public String nama;
    public double gaji;

    public karyawan(String nama,double gaji){
        this.nama = nama;
        this.gaji =gaji;
    }
    public void showKaryawan(){
        System.out.println("nama : " + this.nama);
        System.out.println("gaji : $ " + this.gaji);
    }
}