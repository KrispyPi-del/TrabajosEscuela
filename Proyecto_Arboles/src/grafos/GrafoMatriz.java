package grafos;

public class GrafoMatriz {

    public static void main(String[] args) {
        Grafos grafo = new Grafos(5);
        grafo.agregarAristaDirigida(0, 1);
        grafo.agregarAristaDirigida(0, 2);
        grafo.agregarAristaDirigida(1, 3);
        grafo.agregarAristaDirigida(2, 3);
        grafo.agregarAristaDirigida(3, 4);

        grafo.mostrarMatriz();
        grafo.mostrarVecinos(0);
        int nvecinos = 0;
        System.out.println("Vecinos de [ " + nvecinos + " ] : " + grafo.contarVecinos(nvecinos));

    }
}