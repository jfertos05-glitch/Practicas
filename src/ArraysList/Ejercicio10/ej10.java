package ArraysList.Ejercicio10;
import java.util.HashMap;
import java.util.Scanner;

public class ej10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, String> diccionario = new HashMap<>();

        // Añadimos las palabras y sus traducciones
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

        // Pedimos una palabra al usuario
        System.out.print("Introduce una palabra en español: ");
        String palabra = sc.nextLine().toLowerCase();

        // Buscamos su traducción
        if (diccionario.containsKey(palabra)) {
            System.out.println("Traducción: " + diccionario.get(palabra));
        } else {
            System.out.println("Esa palabra no está en el diccionario.");
        }
    }
}
