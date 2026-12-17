package grafos;

import java.util.LinkedList;
import java.util.Queue;

public class Grafos {
    int[][] matriz;
    int vertices;

    public Grafos(int vertices) {
        this.vertices = vertices;
        matriz = new int[vertices][vertices];
    }

    // --- AGREGAR Y QUITAR ARISTAS ---

    public void agregarAristaDirigida(int origen, int destino) {
        matriz[origen][destino] = 1;
    }

    public void agregarAristaConPeso(int origen, int destino, int peso) {
        matriz[origen][destino] = peso;
        matriz[destino][origen] = peso;

    }

    public void agregarAristaDirigidaConPeso(int origen, int destino, int peso) {
        matriz[origen][destino] = peso;
    }


    public void eliminarArista(int origen, int destino) {
        matriz[origen][destino] = 0;
        matriz[destino][origen] = 0;
    }

    // --- CONSULTAS ---

    public int obtenerPeso(int origen, int destino) {
        return matriz[origen][destino];
    }

    public void mostrarMatriz() {
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public void mostrarVecinos(int vertice) {
        for (int i = 0; i < matriz.length; i++) {
            if (matriz[vertice][i] > 0) {
                System.out.println("-Vecino con [ " + i + " ], con peso:  " + matriz[vertice][i] + ")");
            }
        }
    }

    public int contarVecinos(int vertice) {
        int contador = 0;
        for (int i = 0; i < vertices; i++) {
            if (matriz[vertice][i] > 0) {
                contador = contador + 1;
            }
        }
        return contador;
    }


    // --- RECORRIDOS ---

    public void bfs(int inicio) {
        boolean[] visitados = new boolean[vertices];
        Queue<Integer> cola = new LinkedList<>();
        visitados[inicio] = true;
        cola.add(inicio);
        System.out.println("Recorrido BFS desde: " + inicio);
        while (!cola.isEmpty()) {
            int actual = cola.poll();
            System.out.println("Actual: " + actual);

            imprimirVisitados(visitados);
            for (int i = 0; i < visitados.length; i++) {
                if (matriz[actual][i] == 1 && !visitados[i]) {
                    System.out.println("Visitado: " + i);
                    visitados[i] = true;
                    cola.add(i);
                }
            }
        }
    }

    public void dfs(int inicio) {
        boolean[] visitados = new boolean[vertices];
        System.out.println("Nodo inicio: " + inicio);
        dfs(inicio, visitados);

    }

    public void dfs(int actual, boolean[] visitados) {
        visitados[actual] = true;
        System.out.println("Actual: " + actual);
        for (int i = 0; i < visitados.length; i++) {
            if (matriz[actual][i] == 1 && !visitados[i]) {
                dfs(i, visitados);
            }
        }
    }
    public void imprimirVisitados(boolean[] visitados) {
        for (int i = 0; i < visitados.length; i++) {
            System.out.println(visitados[i] + " ");
        }
    }
}