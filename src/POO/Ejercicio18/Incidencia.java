package POO.Ejercicio18;

public class Incidencia {
    private int codigo;
    private String estado;
    private int puesto;
    private String problema;
    private String resolucion;
    private static int contadorCodigos = 1;
    private static int pendientes = 0;

    public Incidencia (int puesto, String problema) {
        this.puesto = puesto;
        this.problema = problema;
        this.estado = "Pendiente";
        this.codigo = contadorCodigos++;
        pendientes++;
    }
    void resuelve(String resolucion) {
        this.resolucion = resolucion;
        this.estado = "Resuelta";
        pendientes--;
    }

    public static int getPendientes(){
        return pendientes;
    }


    @Override
    public String toString() {
        int contador = 0;
        return "Incidencia" + contador++ + "codigo=" + codigo + ", estado='" + estado + '\'' + ", puesto=" + puesto;
    }
}
