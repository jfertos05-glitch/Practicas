package ArraysList.Ejercicio1;
import java.util.ArrayList;

public class ej1 {
    public static void main(String[] args) {
        ArrayList<String> compañeros = new ArrayList<String>();

        compañeros.add("Pepe");
        compañeros.add("Manuel");
        compañeros.add("Claude");

        for(String a:compañeros){
            System.out.println(a);
        }

    }
}
