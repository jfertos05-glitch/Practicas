package POO;

public class ExamenMatrices {

    public static boolean hayAgua(int[][] matriz, int x, int y) {
        for (int fila = x - 1; fila <= x + 1; fila++) {
            for (int columna = y - 1; columna <= y + 1; columna++) {
                if (fila >= 0 && fila < matriz.length && columna >= 0 && columna < matriz[fila].length && !(fila == x && columna == y)) {
                    if (matriz[fila][columna] == 2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean hayAbeja(int[][] matriz, int x, int y){

        for (int fila = x-3; fila <= x+3; fila++) {
            for (int columna = y-3; columna <= y+3; columna++) {
                if (fila >= 0 && fila < matriz.length && columna >= 0 && columna < matriz[fila].length && !(fila == x && columna == y)) {
                    if (matriz[fila][columna] == 5) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean hayMalaHierba(int[][] matriz, int x, int y){

        for (int fila = x-1; fila <= x+1; fila++) {
            for (int columna = y-1; columna <= y+1; columna++) {
                if (fila >= 0 && fila < matriz.length && columna >= 0 && columna < matriz[fila].length && !(fila == x && columna == y)) {
                    if (matriz[fila][columna] == 3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean hayGusano(int[][] matriz, int x, int y){

        for (int fila = x-1; fila <= x+1; fila++) {
            for (int columna = y-1; columna <= y+1; columna++) {
                if (fila >= 0 && fila < matriz.length && columna >= 0 && columna < matriz[fila].length && !(fila == x && columna == y)) {
                    if (matriz[fila][columna] == 4) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean florecera(int[][] matriz, int x, int y){

        if (hayAgua(matriz, x, y) && hayAbeja(matriz, x, y) && !hayMalaHierba(matriz, x, y) || hayMalaHierba(matriz, x, y) && hayGusano(matriz, x, y) && hayAgua(matriz, x, y) && hayAbeja(matriz, x, y)){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] jardin =  {
                {1, 0, 0, 0, 1, 0, 0, 0, 2, 1, 1, 0, 0, 5, 0},
                {0, 2, 0, 5, 0, 0, 3, 0, 1, 0, 0, 0, 1, 0, 0},
                {3, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 2, 4},
                {0, 0, 2, 0, 0, 0, 0, 0, 2, 1, 3, 0, 0, 0, 1},
                {0, 0, 1, 0, 0, 0, 3, 0, 1, 0, 0, 0, 0, 0, 3},
                {4, 3, 0, 0, 0, 2, 1, 0, 0, 0, 0, 5, 0, 0, 0},
                {1, 2, 0, 5, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 2},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1},
                {3, 0, 0, 0, 0, 0, 2, 1, 4, 0, 0, 0, 1, 0, 0},
                {2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 3, 0},
                {0, 0, 5, 1, 0, 0, 0, 5, 0, 3, 0, 0, 1, 0, 0},
                {1, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 5, 2, 4, 0},
                {0, 0, 1, 3, 0, 0, 1, 0, 0, 1, 0, 0, 1, 3, 0},
                {0, 1, 2, 1, 0, 0, 0, 0, 0, 2, 3, 1, 0, 0, 1},
                {1, 3, 4, 0, 0, 5, 0, 0, 1, 0, 0, 0, 0, 4, 2}
        };

        for (int fila = 0; fila < jardin.length; fila++) {
            for (int columna = 0; columna < jardin[fila].length; columna++) {
                if (jardin[fila][columna] == 1) {
                    if (florecera(jardin, fila, columna)) {
                        System.out.print("La flor de la posición " + fila + ":" + columna + " florecerá\n");
                    }
                }
            }
        }

    }
}