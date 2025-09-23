import java.util.*;

public class LambdaTest {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Budi", "Ani", "Citra");

        // Lambda expression
        list.forEach(n -> System.out.println("Nama: " + n));

        // Lambda dengan return
        Runnable r = () -> System.out.println("Halo dari thread!");
        new Thread(r).start();
    }
}