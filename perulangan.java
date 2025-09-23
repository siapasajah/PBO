public class LoopTest {
    public static void main(String[] args) {
        // for
        for (int i = 1; i <= 3; i++) System.out.println("For ke-" + i);

        // while
        int j = 1;
        while (j <= 3) {
            System.out.println("While ke-" + j);
            j++;
        }

        // do while
        int k = 1;
        do {
            System.out.println("Do-While ke-" + k);
            k++;
        } while (k <= 3);

        // for-each
        String[] nama = {"Ani", "Budi", "Citra"};
        for (String n : nama) {
            System.out.println("Nama: " + n);
        }
    }
}