public class IfElseTest {
    public static void main(String[] args) {
        int nilai = 75;

        if (nilai >= 90) {
            System.out.println("A");
        } else if (nilai >= 80) {
            System.out.println("B");
        } else if (nilai >= 70) {
            System.out.println("C");
        } else {
            System.out.println("D");
        }

        int hari = 2;
        switch (hari) {
            case 1: System.out.println("Senin"); break;
            case 2: System.out.println("Selasa"); break;
            default: System.out.println("Hari lain");
        }
    }
}