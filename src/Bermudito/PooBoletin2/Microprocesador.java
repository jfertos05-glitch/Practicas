package Bermudito.PooBoletin2;

public class Microprocesador{
    private String marca;
    private String modelo;
    private int numNucleo;
    private float velocidad;
    private String socket;

    public Microprocesador(String marca, String modelo, int numNucleo, float velocidad, String socket) {
        this.marca = marca;
        this.modelo = modelo;
        this.numNucleo = numNucleo;
        this.velocidad = velocidad;
        this.socket = socket;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getNumNucleo() {
        return numNucleo;
    }

    public void setNumNucleo(int numNucleo) {
        this.numNucleo = numNucleo;
    }

    public float getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(float velocidad) {
        this.velocidad = velocidad;
    }

    public String getSocket() {
        return socket;
    }

    public void setSocket(String socket) {
        this.socket = socket;
    }

    @Override
    public String toString() {
        return "Microprocesador: \n" +
                "Marca = " + marca + "\n" +
                "Modelo = " + modelo + "\n" +
                "NumNucleo = " + numNucleo + "\n" +
                "Velocidad = " + velocidad + "\n" +
                "Socket = " + socket + "\n";
    }
}
