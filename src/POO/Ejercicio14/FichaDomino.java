package POO.Ejercicio14;

public class FichaDomino {
    protected int lado1;
    protected int lado2;

    public FichaDomino(int lado1, int lado2) {
        this.lado1 = lado1;
        this.lado2 = lado2;
    }

    public void voltea(){
        int valor = this.lado1;
        this.lado1 = this.lado2;
        this.lado2 = valor;
    }

    public boolean encaja(FichaDomino otra) {
        return (this.lado1 == otra.lado1) || (this.lado1 == otra.lado2) ||
                (this.lado2 == otra.lado1) || (this.lado2 == otra.lado2);
    }

    public int getLado1() {
        return lado1;
    }

    public void setLado1(int lado1) {
        this.lado1 = lado1;
    }

    public int getLado2() {
        return lado2;
    }

    public void setLado2(int lado2) {
        this.lado2 = lado2;
    }
}
