package ArraysList.Ejercicio4;
import java.util.ArrayList;
import static java.util.Collections.sort;

public class ej4 {
    public static void main(String[] args) {
        ArrayList<String> nombre= new ArrayList<String>();

        nombre.add("Pepe");
        nombre.add("Manuel");
        nombre.add("Claude");
        sort(nombre);

        for (String a: nombre) {
            System.out.println(a);
        }
    }
}
