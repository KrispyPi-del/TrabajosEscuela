package grafos;

public class Grafos {
    int[][] matriz;
    int vertice;
    String[] nombres;

    public Grafos(int vertice) {
        this.vertice = vertice;
        matriz = new int[vertice][vertice];
        nombres = new String[vertice];

        // Evita que salga "null" si olvidas ponerle nombre a un nodo
        for (int i = 0; i < vertice; i++) {
            nombres[i] = "Nodo " + i;
        }
    }

    public void asignarNombre(int indice, String nombre) {
        if (esValido(indice)) {
            nombres[indice] = nombre;
        }
    }

    private boolean esValido(int v) {
        return v >= 0 && v < vertice;
    }

    // --- MÉTODOS PARA AGREGAR Y QUITAR ARISTAS ---

    public void agregarArista(int origen, int destino) {
        agregarPeso(origen, destino, 1); // Reutilizamos código
    }

    public void agregarPeso(int origen, int destino, int peso) {
        if (esValido(origen) && esValido(destino) && peso > 0) {
            matriz[origen][destino] = peso;
            matriz[destino][origen] = peso;
        }
    }

    public void agregarAristaDireccion(int origen, int destino) {
        agregarAristaDireccion(origen, destino, 1);
    }

    public void agregarAristaDireccion(int origen, int destino, int peso) {
        if (esValido(origen) && esValido(destino) && peso > 0) {
            matriz[origen][destino] = peso;
        }
    }

    public void eliminarArista(int origen, int destino) {
        if (esValido(origen) && esValido(destino)) {
            matriz[origen][destino] = 0;
            matriz[destino][origen] = 0;
        }
    }

    // --- CONSULTAS ---

    public boolean verificarArista(int origen, int destino) {
        if (!esValido(origen) || !esValido(destino)) return false;
        return matriz[origen][destino] > 0;
    }

    public int medirPeso(int origen, int destino) {
        if (!esValido(origen) || !esValido(destino)) return 0;
        return matriz[origen][destino];
    }

    public void mostrarMatriz() {
        for (int i = 0; i < vertice; i++) {
            for (int j = 0; j < vertice; j++) {
                System.out.print(matriz[i][j] + "\t"); // \t alinea mejor los números
            }
            System.out.println();
        }
    }

    public void regresarVecinos(int v) {
        if (esValido(v)) {
            for (int i = 0; i < vertice; i++) {
                if (matriz[v][i] > 0) {
                    System.out.println("- " + nombres[i] + " (peso: " + matriz[v][i] + ")");
                }
            }
        }
    }

    public int regresarNumVecinos(int v) {
        if (!esValido(v)) return 0;

        int contador = 0;
        for (int i = 0; i < vertice; i++) {
            if (matriz[v][i] > 0) {
                contador++;
            }
        }
        return contador;
    }

    public void mostrarParadasPorVertice() {
        for (int i = 0; i < vertice; i++) {
            System.out.println("Vecinos de " + nombres[i] + " (" + i + "):");
            regresarVecinos(i);
        }
    }

    // --- RECORRIDOS ---

    // 1. Recorrido en Profundidad normal (DFS)
    public void recorridoProfundidad(int inicio) {
        if (!esValido(inicio)) return;
        boolean[] visitado = new boolean[vertice];

        System.out.println("\n--- Recorrido en Profundidad (DFS) desde " + nombres[inicio] + " ---");
        dfsRecursivo(inicio, visitado);
        System.out.println();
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

    // 2. Recorrido en Profundidad eligiendo siempre el camino más barato
    public void recorridoProfundidadBarato(int inicio) {
        if (!esValido(inicio)) return;
        boolean[] visitado = new boolean[vertice];

        System.out.println("\n--- Recorrido Más Barato desde " + nombres[inicio] + " ---");
        dfsBaratoRecursivo(inicio, visitado);
        System.out.println();
    }

    private void dfsBaratoRecursivo(int actual, boolean[] visitado) {
        visitado[actual] = true;
        System.out.print("[" + actual + ": " + nombres[actual] + "] ");

        // Repetimos hasta que ya no queden vecinos sin visitar desde este nodo
        while (true) {
            int mejorVecino = -1;
            int menorPeso = Integer.MAX_VALUE; // Un número muy grande para comparar

            // Buscamos al vecino disponible con el menor peso
            for (int i = 0; i < vertice; i++) {
                if (matriz[actual][i] > 0 && !visitado[i]) {
                    if (matriz[actual][i] < menorPeso) {
                        menorPeso = matriz[actual][i];
                        mejorVecino = i;
                    }
                }
            }

            // Si no encontramos ningún vecino libre, terminamos con este nodo
            if (mejorVecino == -1) {
                break;
            }

            dfsBaratoRecursivo(mejorVecino, visitado);
        }
    }

    // 3. Recorrido por Niveles (BFS) usando SOLO arreglos básicos (sin Queue ni LinkedList)
    public void recorridoPorPasos(int inicio) {
        if (!esValido(inicio)) return;

        boolean[] visitado = new boolean[vertice];
        int[] cola = new int[vertice]; // Arreglo normal simulando una fila
        int frente = 0; // Índice del siguiente nodo por atender
        int fin = 0;    // Índice donde se guardan los nuevos nodos

        visitado[inicio] = true;
        cola[fin] = inicio;
        fin++;

        System.out.println("\n--- Recorrido por Pasos/Niveles (BFS) desde " + nombres[inicio] + " ---");
        int nivel = 0;

        while (frente < fin) {
            int tamanoNivel = fin - frente; // Cuántos nodos hay en el nivel actual
            System.out.print("Paso " + nivel + ": ");

            for (int i = 0; i < tamanoNivel; i++) {
                int actual = cola[frente];
                frente++; // Avanzamos al siguiente de la fila

                System.out.print("[" + actual + ": " + nombres[actual] + "] ");

                for (int vecino = 0; vecino < vertice; vecino++) {
                    if (matriz[actual][vecino] > 0 && !visitado[vecino]) {
                        visitado[vecino] = true;
                        cola[fin] = vecino;
                        fin++;
                    }
                }
            }
            System.out.println();
            nivel++;
        }
    }
    public int verticeMenosConectado() {
        if (vertice == 0) {
            return -1;
        }

        int minVertice = 0;
        int minConexiones = regresarNumVecinos(0);

        for (int i = 1; i < vertice; i++) {
            int conexiones = regresarNumVecinos(i);
            if (conexiones < minConexiones) {
                minConexiones = conexiones;
                minVertice = i;
            }
        }

        return minVertice;
    }
    public boolean esCompleto() {
        int aristas = 0;

        for (int i = 0; i < vertice; i++) {
            for (int j = i + 1; j < vertice; j++) {
                if (matriz[i][j] > 0) {
                    aristas++;
                }
            }
        }

        int aristasEsperadas = vertice * (vertice - 1) / 2;
        return aristas == aristasEsperadas;
    }
}