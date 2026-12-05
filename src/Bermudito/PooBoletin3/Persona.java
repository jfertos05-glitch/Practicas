package Bermudito.PooBoletin3;

import java.time.LocalDate;
import java.util.ArrayList;

public class Persona {
    private String nombre;
    private ArrayList<Mensaje> mensajeRecibido = new ArrayList<>();
    private ArrayList<Mensaje> mensajeEnviado = new ArrayList<>();

    public Persona(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void enviarMensaje(Mensaje m, Persona p) {
        // Comprobamos m, destinatario (p), asunto, cuerpo y que ambos buzones tengan menos de 5 (< 5)
        if (m != null && p != null && m.getAsunto() != null && m.getCuerpo() != null
                && this.mensajeEnviado.size() < 5 && p.mensajeRecibido.size() < 5) {

            m.setRemitente(this);
            m.setDestinatario(p); // ¡Faltaba esto!
            m.setFechaEnvio(LocalDate.now());

            this.mensajeEnviado.add(m);
            p.mensajeRecibido.add(m);
        } else {
            System.out.println("Error: Datos no validos o buzon lleno");
        }
    }

    public void borrarMensajeRecibidoMasAntiguo() {
        if (mensajeRecibido.size() > 0) {
            mensajeRecibido.remove(0);
        } else {
            System.out.println("Buzón vacío");
        }
    }

    public void borrarMensajeEnviadoMasAntiguo() {
        if (mensajeEnviado.size() > 0) {
            mensajeEnviado.remove(0);
        } else {
            System.out.println("Buzón vacío");
        }
    }
}
