package grafos;

public class GrafoMatrizDireccionado {

    public static void main(String[] args) {
        Grafos grafo = new Grafos(5);
        grafo.agregarAristaDireccion(0, 1,3);
        grafo.agregarAristaDireccion(0, 2,1);
        grafo.agregarAristaDireccion(2, 3,2);
        grafo.agregarAristaDireccion(1, 3, 2);
        grafo.mostrarMatriz();
        System.out.println("Valor Arista 0 - 1: " + grafo.medirPeso(0, 1));
        grafo.eliminarArista(1, 3);
        System.out.println("Despues de eliminar arista 1 - 3");
        grafo.mostrarMatriz();
    }
}
