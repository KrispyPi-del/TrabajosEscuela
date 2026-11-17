package grafos;

import javax.xml.transform.Source;

public class Grafos {

    int[][] matriz;
    int vertice;

    public Grafos(int vertice) {
        this.vertice = vertice;
        matriz = new int[vertice][vertice];
    }

    public void agregarArista(int origen, int destino) {
        matriz[origen][destino] = 1;
        matriz[destino][origen] = 1;
    }

    public void mostrarMatriz() {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.print(matriz[i][j] + "   ");
            }
            System.out.println();
        }
    }

    public boolean verificarArista(int origen, int destino) {
        return matriz[origen][destino] == 1;
    }

    public int medirPeso(int origen, int destino) {
        return matriz[origen][destino];
    }

    public void agregarAristaDireccion(int origen, int destino) {
        matriz[origen][destino] = 1;
    }

    public void agregarAristaDireccion(int origen, int destino, int peso) {
        matriz[origen][destino] = peso;
    }

    public void eliminarArista(int origen, int destino) {
        matriz[origen][destino] = 0;
    }

    public void verificarGrafosVecinos(int vertice) {
        for (int i = 0; i < matriz.length; i++) {
            if (matriz[vertice][i] > 0) {
                System.out.println("Nodo " + vertice + " tiene vecino con el vertice " + i);
            }
            
        }
}
