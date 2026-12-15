package ArraysList.Ejercicio6;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/*
Implementa el control de acceso al área restringida de un programa. Se debe pedir un nombre de usuario y una contraseña. Si el usuario
introduce los datos correctamente, el programa dirá “Ha accedido al área restringida”. El usuario tendrá un máximo de 3 oportunidades.
Si se agotan las oportunidades el programa dirá “Lo siento, no tiene acceso al área restringida”. Los nombres de usuario con sus
correspondientes contraseñas deben estar almacenados en una estructura de la clase HashMap.
 */

public class ej6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, String> usuario = new HashMap<String, String>();
        int intentos = 3;
        boolean accesoConsedido = false;

        usuario.put("Manolo", "123456789S");
        usuario.put("Juan", "123456789S");
        usuario.put("Pedro", "123456789S");
        usuario.put("Ismael", "123456789S");
        usuario.put("Bermudito", "123456789S");

        while (intentos > 0 && !accesoConsedido) {

            System.out.println("Dime el nombre del usuario y la contraseña: ");
            String nombre = sc.nextLine();
            String contraseña = sc.nextLine();
            if (usuario.get(nombre).equals(contraseña) && usuario.containsKey(nombre)) {
                System.out.println("Has accedido a tu cuenta");
                break;
            } else {
                System.out.println("Te quedan " + (intentos-1) + " intentos");
                intentos--;
            }
        }
    }
}
