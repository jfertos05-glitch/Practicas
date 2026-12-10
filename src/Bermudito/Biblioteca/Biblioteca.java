package Bermudito.Biblioteca;


import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Usuario> socios;
    private ArrayList<Libro> libros;

    private int siguienteNumeroSocio = 1;

    private final int MAX_LIBROS = 10;
    private final int MAX_PRESTAMOS = 3;

    public Biblioteca() {
        socios = new ArrayList<>();
        libros = new ArrayList<>();
    }

    // 1. Añadir un socio
    public void añadirSocio(String nombre, String apellidos, String dni)
            throws Exception {

        for (Usuario u : socios) {
            if (u.getDni().equals(dni)) {
                throw new Exception("Este socio ya existe.");
            }
        }

        Usuario nuevo = new Usuario(nombre, apellidos, dni, siguienteNumeroSocio);

        socios.add(nuevo);
        siguienteNumeroSocio++;

        System.out.println("Socio añadido correctamente.");
    }

    // 2. Añadir un libro
    public void añadirLibro(String nombre, String autor, String sinopsis, int cantidad) throws Exception {

        if (cantidad <= 0) {
            throw new Exception("La cantidad debe ser mayor que cero.");
        }

        for (Libro l : libros) {

            if (l.getNombre().equalsIgnoreCase(nombre) && l.getAutor().equalsIgnoreCase(autor)) {
                l.añadirEjemplares(cantidad);
                System.out.println("Se han añadido ejemplares al libro.");
                return;
            }
        }

        if (libros.size() >= MAX_LIBROS) {
            throw new Exception("La biblioteca está llena.");
        }

        Libro nuevo = new Libro(nombre, autor, sinopsis, cantidad);

        libros.add(nuevo);

        System.out.println("Libro añadido correctamente.");
    }

    // 3. Realizar un préstamo
    public void prestarLibro(String dni, String nombre,
                             String autor) throws Exception {

        Usuario socio = null;
        Libro libro = null;

        // Buscar socio
        for (Usuario u : socios) {
            if (u.getDni().equals(dni)) {
                socio = u;
            }
        }

        if (socio == null) {
            throw new Exception("El socio no existe.");
        }

        // Comprobar límite de préstamos
        if (socio.getLibrosPrestados().size() >= MAX_PRESTAMOS) {
            throw new Exception("El socio ha alcanzado el límite de préstamos.");
        }

        // Buscar libro
        for (Libro l : libros) {
            if (l.getNombre().equalsIgnoreCase(nombre) &&
                    l.getAutor().equalsIgnoreCase(autor)) {

                libro = l;
            }
        }

        if (libro == null) {
            throw new Exception("El libro no existe.");
        }

        if (libro.getEjemplaresDisponibles() <= 0) {
            throw new Exception("No quedan ejemplares disponibles.");
        }

        // Realizar préstamo
        libro.prestar();
        socio.getLibrosPrestados().add(libro);

        System.out.println("Préstamo realizado correctamente.");
    }

    // 4. Devolver un préstamo
    public void devolverLibro(String dni, String nombre,
                              String autor) throws Exception {

        Usuario socio = null;
        Libro libro = null;

        // Buscar socio
        for (Usuario u : socios) {
            if (u.getDni().equals(dni)) {
                socio = u;
            }
        }

        if (socio == null) {
            throw new Exception("El socio no existe.");
        }

        // Buscar libro entre los prestados al socio
        for (Libro l : socio.getLibrosPrestados()) {
            if (l.getNombre().equalsIgnoreCase(nombre) &&
                    l.getAutor().equalsIgnoreCase(autor)) {

                libro = l;
            }
        }

        if (libro == null) {
            throw new Exception("Este socio no tiene prestado ese libro.");
        }

        // Realizar devolución
        socio.getLibrosPrestados().remove(libro);
        libro.devolver();

        System.out.println("Devolución realizada correctamente.");
    }

    // 5. Mostrar estado de la biblioteca
    public void mostrarEstado() {

        System.out.println("\n--- ESTADO DE LA BIBLIOTECA ---");

        System.out.println("Número de socios: " + socios.size());

        System.out.println("Número de libros: " + libros.size());

        System.out.println("\nListado de libros:");

        for (Libro l : libros) {
            l.mostrarDatos();
        }
    }
}
