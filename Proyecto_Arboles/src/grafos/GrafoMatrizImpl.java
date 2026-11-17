package grafos;

public class GrafoMatrizImpl {

    public static void main(String[] args) {
        Grafos grafo = new Grafos(4);
        grafo.agregarArista(0, 1);
        grafo.agregarArista(0, 2);
        grafo.agregarArista(2, 3);
        grafo.mostrarMatriz();
        System.out.println("Arista entre 0 - 1: " + grafo.verificarArista(0, 1));
        System.out.println("Verificar arista entre 0 - 3 " + grafo.verificarArista(0, 3));
        System.out.println("Valor de la artista: " + grafo.medirPeso(0, 1));    
    }
}
