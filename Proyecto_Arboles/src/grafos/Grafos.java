package grafos;

import java.util.LinkedList;
import java.util.Queue;

public class Grafos {
    int[][] matriz;
    int vertice;
    String[] nombres;

    public Grafos(int vertice) {
        this.vertice = vertice;
        matriz = new int[vertice][vertice];
        nombres = new String[vertice];
    }

    public void asignarNombre(int indice, String nombre) {
        if (esValido(indice)) {
            nombres[indice] = nombre;
        }
    }

    private boolean esValido(int v) {
        return v >= 0 && v < vertice;
    }

    public void agregarArista(int origen, int destino) {
        if (esValido(origen) && esValido(destino)) {
            matriz[origen][destino] = 1;
            matriz[destino][origen] = 1;
        }
    }

    public void agregarAristaDireccion(int origen, int destino) {
        if (esValido(origen) && esValido(destino)) {
            matriz[origen][destino] = 1;
        }
    }

    public void agregarAristaDireccion(int origen, int destino, int peso) {
        if (esValido(origen) && esValido(destino)) {
            matriz[origen][destino] = peso;
        }
    }

    public boolean verificarArista(int origen, int destino) {
        if (!esValido(origen) || !esValido(destino)) return false;
        return matriz[origen][destino] > 0;
    }

    public int medirPeso(int origen, int destino) {
        if (!esValido(origen) || !esValido(destino)) return 0;
        return matriz[origen][destino];
    }

    public void eliminarArista(int origen, int destino) {
        if (esValido(origen) && esValido(destino)) {
            matriz[origen][destino] = 0;
            matriz[destino][origen] = 0;
        }
    }

    public void agregarPeso(int origen, int destino, int peso) {
        if (esValido(origen) && esValido(destino)) {
            matriz[origen][destino] = peso;
            matriz[destino][origen] = peso;
        }
    }

    public void mostrarMatriz() {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
        }
    }

    public void regresarVecinos(int v) {
        if (esValido(v)) {
            for (int i = 0; i < matriz.length; i++) {
                if (matriz[v][i] > 0) {
                    System.out.println(nombres[i]);
                }
            }
        }
    }
    public int regresarNumVecinos(int v) {
        int n = 0;
        if (esValido(v)) {
            for (int i = 0; i < matriz.length; i++) {
                if (matriz[v][i] > 0) {
                    n++;
                }
            }
        }else{
            return 0;
        }
        return n;
    }

    public void mostrarParadasPorVertice() {
        System.out.println("\n--- Paradas (conexiones directas) por materia ---");
        for (int i = 0; i < vertice; i++) {
            System.out.print(i + " (" + nombres[i] + ") llega a: ");
            if (regresarNumVecinos(i) == 0) {
                System.out.println("Ninguna");
            } else {
                for (int k = 0; k < regresarNumVecinos(i); k++) {
                    int idx = regresarNumVecinos(i);
                    System.out.print(idx + " (" + nombres[idx] + ")");
                    if (k < nombres.length - 1) System.out.print(", ");
                }
                System.out.println();
            }
        }
    }

    public void recorridoProfundidad(int inicio) {
        int n = 0;
        if (!esValido(inicio)) return;
        boolean[] visitado = new boolean[vertice];
        System.out.println("\n--- Recorrido en Profundidad (DFS) desde " + nombres[inicio] + " ---");
        dfsRecursivo(inicio, visitado);
        System.out.println();
        n++;        
    }
    public void recorridoProfundidadBarato(int inicio){
        int n = 0;
        if (!esValido(inicio)) return;
        boolean[] visitado = new boolean[vertice];
        System.out.println("\n--- Recorrido en Profundidad (DFS) desde " + nombres[inicio] + " ---");
        dfsRecursivo(inicio, visitado);
        System.out.println();
        n++;     
    }

    private void dfsRecursivo(int actual, boolean[] visitado) {
        visitado[actual] = true;
        System.out.print("[" + actual + ": " + nombres[actual] + "] ");

        for (int i = 0; i < vertice; i++) {
            if (matriz[actual][i] > 0 && !visitado[i]) {
                dfsRecursivo(i, visitado);
            }
        }
    }
    public void recorridoPorPasos(int inicio) {
        if (!esValido(inicio)) return;
        boolean[] visitado = new boolean[vertice];
        Queue<Integer> cola = new LinkedList<>();

        visitado[inicio] = true;
        cola.add(inicio);

        System.out.println("\n--- Recorrido por Pasos/Niveles (BFS) desde " + nombres[inicio] + " ---");
        int nivel = 0;

        while (!cola.isEmpty()) {
            int tamanoNivel = cola.size(); // Nodos que están exactamente en el mismo nivel
            System.out.print("Paso " + nivel + ": ");

            for (int i = 0; i < tamanoNivel; i++) {
                int actual = cola.poll();
                System.out.print("[" + actual + ": " + nombres[actual] + "] ");

                for (int vecino = 0; vecino < vertice; vecino++) {
                    if (matriz[actual][vecino] > 0 && !visitado[vecino]) {
                        visitado[vecino] = true;
                        cola.add(vecino);
                    }
                }
            }
            System.out.println();
            nivel++;
        }
    }
}