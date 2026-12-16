package ArraysList.Ejercicio9;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ej9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] muneros = {"1", "2", "3", "4", "5", "6", "7", "Sota", "Caballo", "Rey"};
        String[] palos = {"Oros", "Copas", "Espadas", "Bastos"};
        ArrayList<Carta> secuencia = new ArrayList<>();

        while (secuencia.size() < 6) {
            boolean repetido = false;
            System.out.print("¿Quieres sacar una carta? (S/N): ");
            String opcion = sc.nextLine();

            if (opcion.equals("S")) {
                int numAleatorio1 = (int)(Math.random() * 10);
                int numAleatorio2 = (int)(Math.random() * 4);

                for (Carta carta : secuencia) {
                    if (muneros[numAleatorio1].equals(carta.getNumero()) && palos[numAleatorio2].equals(carta.getPalo())) {
                        repetido = true;
                    }
                }

                if (!repetido) {
                    secuencia.add(new Carta(muneros[numAleatorio1], palos[numAleatorio2]));
                } else {
                    System.out.println("¡Esa carta ya ha salido!");
                }
            }

            if (opcion.equals("N")) {
                break;
            }
        }

        Collections.sort(secuencia);

        System.out.println(secuencia);
    }
}