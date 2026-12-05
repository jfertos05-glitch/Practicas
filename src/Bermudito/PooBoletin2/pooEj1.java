package Bermudito.PooBoletin2;
import java.time.LocalDate;

public class pooEj1 {
    public static void main(String[] args) {

        Persona p = new Persona(
                75.5f, 1.80f, 'H', 'A', 12345678, LocalDate.of(1995, 5, 20), "Carlos"
        );

        System.out.println("Nombre: " + p.getNombre());
        System.out.println("Fecha de nacimiento: " + p.getFechNac());
        System.out.println("DNI: " + p.getDni() + "-" + p.getLetraDni());
        System.out.println("Sexo: " + p.getSexo());
        System.out.println("Altura: " + p.getAltura() + " m");
        System.out.println("Peso: " + p.getPeso() + " kg");
        System.out.println("Masa corporal: " + p.getMasaCorporal());
    }
}

