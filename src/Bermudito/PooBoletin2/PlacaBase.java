package Bermudito.PooBoletin2;
import java.util.Objects;

public class PlacaBase{
    private String marca;
    private String chipset;
    private String socket;

    public PlacaBase(String marca, String chipset, String socket) {
        this.marca = marca;
        this.chipset = chipset;
        this.socket = socket;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getChipset() {
        return chipset;
    }

    public void setChipset(String chipset) {
        this.chipset = chipset;
    }

    public String getSocket() {
        return socket;
    }

    public void setSocket(String socket) {
        this.socket = socket;
    }

    public boolean compatibleMicro(Microprocesador m) {
        return Objects.equals(m.getSocket(), this.socket);
    }

    @Override
    public String toString() {
        return "PlacaBase: \n" +
                "Marca = " + marca + "\n" +
                "Chipset = " + chipset + "\n" +
                "Socket = " + socket + "\n";
    }
}
