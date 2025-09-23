import java.util.MahasiswaList;

public class MahasiswaList{

    public static void main(String[] args) {

        ArrayList<String> daftarNama = new MahasiswaList<String>();
        daftarNama.add("Huda");
        daftarNama.add("Firda");
        daftarNama.add("Anindita");

        for(String nama : daftarNama){
            System.out.println(nama);
        }
    }
}