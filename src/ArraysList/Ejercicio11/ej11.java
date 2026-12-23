package ArraysList.Ejercicio11;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

/*
Realiza un programa que escoja al azar 5 palabras en español del minidiccionario del ejercicio anterior. El programa irá pidiendo que el usuario teclee la traducción
al inglés de cada una de las palabras y comprobará si son correctas. Al final, el programa deberá mostrar cuántas respuestas son válidas y cuántas erróneas.
*/

public class ej11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, String> diccionario = new HashMap<>();
        ArrayList<Boolean> respuestas = new ArrayList<>();
        int contador = 0;

        diccionario.put("casa", "house");
        diccionario.put("perro", "dog");
        diccionario.put("gato", "cat");
        diccionario.put("libro", "book");
        diccionario.put("mesa", "table");
        diccionario.put("silla", "chair");
        diccionario.put("agua", "water");
        diccionario.put("comida", "food");
        diccionario.put("coche", "car");
        diccionario.put("ventana", "window");
        diccionario.put("puerta", "door");
        diccionario.put("escuela", "school");
        diccionario.put("profesor", "teacher");
        diccionario.put("alumno", "student");
        diccionario.put("ordenador", "computer");
        diccionario.put("telefono", "phone");
        diccionario.put("sol", "sun");
        diccionario.put("luna", "moon");
        diccionario.put("rojo", "red");
        diccionario.put("azul", "blue");

        ArrayList<String> listaPalabrasAtraducir = new ArrayList<>(diccionario.keySet());

        while (contador < 5) {
            String palabraATraducir = listaPalabrasAtraducir.get((int)(Math.random()*20));
            System.out.println("Por favor, traduzca la palabra " + palabraATraducir + ": ");
            String palabraTraducida = sc.nextLine();

            if (palabraTraducida.equalsIgnoreCase(diccionario.get(palabraATraducir))) {
                respuestas.add(true);
            } else {
                respuestas.add(false);
            }
            contador++;
        }

        System.out.println(respuestas);

    }
}
