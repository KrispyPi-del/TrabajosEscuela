package grafos;

public class GrafoMatriz2Impl {
    public static void main(String[] args) {
        Grafos grafo = new Grafos(5);
        grafo.agregarArista(0, 1);
        grafo.agregarArista(0, 2);
        grafo.agregarArista(1, 3);
        grafo.mostrarMatriz();
    }
}
