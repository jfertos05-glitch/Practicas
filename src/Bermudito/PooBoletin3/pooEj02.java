package Bermudito.PooBoletin3;

public class pooEj02 {
    public static void main(String[] args) {
        // 1. Creamos dos personas
        Persona ana = new Persona("Ana");
        Persona luis = new Persona("Luis");

        System.out.println("--- 1. PRUEBA DE DATOS NO VÁLIDOS ---");
        Mensaje msgInvalido = new Mensaje(null, "Hola Luis", ana);
        ana.enviarMensaje(msgInvalido, luis); // Debe dar error por asunto null
        ana.enviarMensaje(new Mensaje("Hola", "Texto", ana), null); // Debe dar error por destinatario null

        System.out.println("\n--- 2. LLENANDO EL BUZÓN (5 MENSAJES) ---");
        for (int i = 1; i <= 5; i++) {
            Mensaje m = new Mensaje("Asunto " + i, "Cuerpo del mensaje " + i, ana);
            ana.enviarMensaje(m, luis);
            System.out.println("Enviado mensaje " + i + " | Fecha: " + m.getFechaEnvio()
                    + " | De: " + m.getRemitente().getNombre()
                    + " | Para: " + m.getDestinatario().getNombre());
        }

        System.out.println("\n--- 3. INTENTANDO ENVIAR EL 6º MENSAJE (DEBE FALLAR) ---");
        Mensaje msg6 = new Mensaje("Asunto 6", "Este no debe entrar", ana);
        ana.enviarMensaje(msg6, luis); // Debe mostrar error de buzón lleno

        System.out.println("\n--- 4. BORRANDO EL MÁS ANTIGUO Y REINTENTANDO ---");
        // Borramos en el buzón de enviados de Ana y en el de recibidos de Luis
        ana.borrarMensajeEnviadoMasAntiguo();
        luis.borrarMensajeRecibidoMasAntiguo();

        // Ahora sí debe dejar enviar el 6º mensaje
        ana.enviarMensaje(msg6, luis);
        System.out.println("6º mensaje enviado con éxito tras liberar espacio.");

        System.out.println("\n--- 5. VACIANDO BUZÓN HASTA DAR ERROR ---");
        for (int i = 1; i <= 6; i++) {
            System.out.print("Intento de borrado " + i + ": ");
            ana.borrarMensajeEnviadoMasAntiguo(); // Los 5 primeros borran, el 6º dará "Buzón vacío"
            if (i <= 5) System.out.println("Borrado correctamente.");
        }
    }
}
