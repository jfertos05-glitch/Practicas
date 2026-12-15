package ArraysList.Ejercicio2;
import java.util.ArrayList;

public class ej2 {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<Integer>();
        int limite = (int)(Math.random()*21)+10;
        int sumaTotal = 0;

        for (int i = 0; i < limite; i++) {
            int numeroASumar = (int)(Math.random()*101);
            numeros.add(numeroASumar);
            sumaTotal += numeroASumar;
        }

        for (Integer a:numeros) {
            System.out.println(a);
        }

        System.out.println("La suma total es: " + sumaTotal);
        System.out.println("La media es: " + sumaTotal/limite);
    }
}
