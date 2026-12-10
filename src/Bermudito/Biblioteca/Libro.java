package Bermudito.Biblioteca;


public class Libro {

    private String nombre;
    private String autor;
    private String sinopsis;
    private int numeroEjemplares;
    private int ejemplaresDisponibles;

    public Libro(String nombre, String autor, String sinopsis, int numeroEjemplares) {
        this.nombre = nombre;
        this.autor = autor;
        this.sinopsis = sinopsis;
        this.numeroEjemplares = numeroEjemplares;
        this.ejemplaresDisponibles = numeroEjemplares;
    }

    public String getNombre() {
        return nombre;
    }

    public String getAutor() {
        return autor;
    }

    public int getEjemplaresDisponibles() {
        return ejemplaresDisponibles;
    }

    public int getNumeroEjemplares() {
        return numeroEjemplares;
    }

    public void añadirEjemplares(int cantidad) {
        numeroEjemplares += cantidad;
        ejemplaresDisponibles += cantidad;
    }

    public void prestar() {
        ejemplaresDisponibles--;
    }

    public void devolver() {
        ejemplaresDisponibles++;
    }

    public void mostrarDatos() {
        System.out.println(nombre + " - " + autor + " (" + ejemplaresDisponibles + "/" + numeroEjemplares + ")");
    }
}
