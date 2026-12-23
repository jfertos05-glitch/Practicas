package ArraysList.Ejercicio12;
import java.util.ArrayList;

public class Carta {
    private String tipo;
    private String valor;
    private static ArrayList<String> tipos = new ArrayList<>();
    private static ArrayList<String> valores = new ArrayList<>();

    public Carta(String tipo, String valor) {
        this.tipo = tipo;
        this.valor = valor;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public static Carta generarCartaAleatoria() {

        if (tipos.isEmpty()) {
            tipos.add("oros");
            tipos.add("copas");
            tipos.add("espadas");
            tipos.add("bastos");
            valores.add("as");
            valores.add("dos");
            valores.add("tres");
            valores.add("cuatro");
            valores.add("cinco");
            valores.add("seis");
            valores.add("siete");
            valores.add("sota");
            valores.add("caballo");
            valores.add("rey");
        }

        int numTipo = (int)(Math.random()*4);
        int numValor = (int)(Math.random()*10);

        return new Carta(tipos.get(numTipo), valores.get(numValor));
    }

    @Override
    public String toString() {
        return valor + " de " + tipo;
    }
}
