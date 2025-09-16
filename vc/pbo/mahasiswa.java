public class mahasiswa{
    public String nim;
    public String nama;
    public int nomorAbsen;

    public mahasiswa(String nim, String nama){
        this.nim = nim;
        this.nama = nama;
    }

    public void submitTugas() {
        System.out.println("Tugas telah di submit oleh " + this.nama + " (" + this.nim + ") dengan nilai 100");
    }

    public int cekNilai() {
        return 100;
    }
}