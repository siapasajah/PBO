public class app{
    public static void main(String[] args) {
        mahasiswa mahasiswa1 = new mahasiswa("2403024","Huda Jeager");
        mahasiswa1.submitTugas();
        System.out.println(mahasiswa1.cekNilai());
        
        mahasiswa mahasiswa2 = new mahasiswa("2403051","Roger Sumatra");
        mahasiswa2.submitTugas();
        mahasiswa2.cekNilai();
    }
}