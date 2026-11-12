package grafos;

public class GrafoMatrizImpl {

    public static void main(String[] args) {
        Grafos grafo = new Grafos(4);
        grafo.agregarArista(0, 1);
        grafo.agregarArista(0, 2);
        grafo.agregarArista(2, 3);
        grafo.mostrarMatriz();
    }
}
