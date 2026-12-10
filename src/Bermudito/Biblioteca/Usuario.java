package Bermudito.Biblioteca;
import java.util.ArrayList;

public class Usuario {

    private String nombre;
    private String apellidos;
    private String dni;
    private int numeroSocio;
    private ArrayList<Libro> librosPrestados;

    public Usuario(String nombre, String apellidos, String dni, int numeroSocio) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.numeroSocio = numeroSocio;
        this.librosPrestados = new ArrayList<>();
    }

    public String getDni() {
        return dni;
    }

    public int getNumeroSocio() {
        return numeroSocio;
    }

    public ArrayList<Libro> getLibrosPrestados() {
        return librosPrestados;
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre + " " + apellidos);
        System.out.println("DNI: " + dni);
        System.out.println("Número de socio: " + numeroSocio);
    }
}
