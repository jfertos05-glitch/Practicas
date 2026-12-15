package ArraysList.Ejercicio3;
import java.util.ArrayList;
import static java.util.Collections.sort;

public class ej3 {
    public static void main(String[] args) {
        ArrayList<Integer> num = new ArrayList<Integer>();

        for (int i = 0; i < 10; i++) {
            num.add((int)(Math.random()*100));
        }

        sort(num);

        for (Integer a:num) {
            System.out.println(a);
        }
    }
}
