package ArraysList.Ejercicio5;

public class Disco {

    private int codigo;
    private String autor;
    private String titulo;
    private String genero;
    private int duracion;

    public Disco(int codigo, String autor, String titulo,
                 String genero, int duracion) {

        this.codigo = codigo;
        this.autor = autor;
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getAutor() {
        return autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getGenero() {
        return genero;
    }

    public int getDuracion() {
        return duracion;
    }

    public String toString() {
        return "Código: " + codigo +
                "\nAutor: " + autor +
                "\nTítulo: " + titulo +
                "\nGénero: " + genero +
                "\nDuración: " + duracion + " minutos\n";
    }
}
