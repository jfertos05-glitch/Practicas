package ArraysList.Ejercicio9;

public class Carta implements Comparable<Carta>{
    private String palo;
    private String numero;

    public Carta(String numero, String palo) {
        this.palo = palo;
        this.numero = numero;
    }

    public String getPalo() {
        return palo;
    }

    public void setPalo(String palo) {
        this.palo = palo;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public int compareTo(Carta otra) {

        String[] palos = {"Bastos", "Copas", "Espadas", "Oros"};
        String[] numeros = {"1", "2", "3", "4", "5",
                "6", "7", "Sota", "Caballo", "Rey"};

        int posPalo1 = 0;
        int posPalo2 = 0;
        int posNumero1 = 0;
        int posNumero2 = 0;

        for (int i = 0; i < palos.length; i++) {
            if (this.palo.equals(palos[i])) {
                posPalo1 = i;
            }
            if (otra.palo.equals(palos[i])) {
                posPalo2 = i;
            }
        }

        for (int i = 0; i < numeros.length; i++) {
            if (this.numero.equals(numeros[i])) {
                posNumero1 = i;
            }
            if (otra.numero.equals(numeros[i])) {
                posNumero2 = i;
            }
        }

        if (posPalo1 != posPalo2) {
            return posPalo1 - posPalo2;
        } else {
            return posNumero1 - posNumero2;
        }
    }

    @Override
    public String toString() {
        return "Carta{" +
                "palo='" + palo + '\'' +
                ", numero='" + numero + '\'' +
                '}';
    }
}
