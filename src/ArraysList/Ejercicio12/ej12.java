package ArraysList.Ejercicio12;

/*
Escribe un programa que genere una secuencia de 5 cartas de la baraja española y que sume los puntos según el juego de la brisca. El valor de las
cartas se debe guardar en una estructura HashMap que debe contener parejas (figura, valor), por ejemplo (“caballo”, 3). La secuencia de cartas debe ser una
estructura de la clase ArrayList que contiene objetos de la clase Carta. El valor de las cartas es el siguiente: as → 11, tres → 10, sota → 2, caballo → 3, rey → 4;
el resto de cartas no vale nada.

Ejemplo:
as de oros
cinco de bastos
caballo de espadas
sota de copas
tres de oros
Tienes 26 puntos
 */

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Scanner;

public class ej12 {
    public static void main(String[] args) {
        HashMap<String, Integer> valores = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        valores.put("as", 11);
        valores.put("dos", 0);
        valores.put("tres", 10);
        valores.put("cuatro", 0);
        valores.put("cinco", 0);
        valores.put("seis", 0);
        valores.put("siete", 0);
        valores.put("sota", 2);
        valores.put("caballo", 3);
        valores.put("rey", 4);

        ArrayList<Carta> cartaBaraja = new ArrayList<>();
        int cantidadPuntos = 0;

        do {
            System.out.print("¿Quieres sacar una carta? (S/N): ");
            String respuesta = sc.nextLine();

            if (respuesta.equals("S")) {
                Carta nuevaCarta = Carta.generarCartaAleatoria();
                cantidadPuntos += valores.get(nuevaCarta.getValor());
                cartaBaraja.add(nuevaCarta);
            } else {
               break;
            }

        } while (cartaBaraja.size() < 5);

        for (Carta carta: cartaBaraja) {
            System.out.println(carta);
        }
        System.out.println("La cantidad de puntos es: " + cantidadPuntos);
    }
}
