package grafos;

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

    // 1. Recorrido en profundidad normal (DFS)
    public void recorridoProfundidad(int inicio) {
        if (inicio < 0 || inicio >= vertices) {
            return;
        }

        boolean[] visitado = new boolean[vertices];
        dfsRecursivo(inicio, visitado);
        System.out.println();
    }

    private void dfsRecursivo(int actual, boolean[] visitado) {
        visitado[actual] = true;

        for (int i = 0; i < vertices; i++) {
            if (matriz[actual][i] > 0 && !visitado[i]) {
                dfsRecursivo(i, visitado);
            }
        }
    }


    // Recorrido por niveles (BFS) usando solo arreglos
    public void recorridoPorPasos(int inicio) {
        if (inicio < 0 || inicio >= vertices) {
            return;
        }

        boolean[] visitado = new boolean[vertices];
        int[] cola = new int[vertices];
        int frente = 0;
        int fin = 0;

        visitado[inicio] = true;
        cola[fin] = inicio;
        fin = fin + 1;

        int nivel = 0;

        while (frente < fin) {
            int tamanoNivel = fin - frente;
            System.out.print("Paso " + nivel + ": ");

            for (int i = 0; i < tamanoNivel; i++) {
                int actual = cola[frente];
                frente = frente + 1;

                for (int vecino = 0; vecino < vertices; vecino++) {
                    if (matriz[actual][vecino] > 0 && !visitado[vecino]) {
                        visitado[vecino] = true;
                        cola[fin] = vecino;
                        fin = fin + 1;
                    }
                }
            }

            System.out.println();
            nivel = nivel + 1;
        }
    }

    public int verticeMenosConectado() {
        if (vertices == 0) {
            return -1;
        }

        int minVertice = 0;
        int minConexiones = contarVecinos(0);

        for (int i = 1; i < vertices; i++) {
            int conexiones = contarVecinos(i);
            if (conexiones < minConexiones) {
                minConexiones = conexiones;
                minVertice = i;
            }
        }

        return minVertice;
    }

}