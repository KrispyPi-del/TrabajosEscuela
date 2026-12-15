package grafos;

public class GrafoMatriz2Impl {

    public static void main(String[] args) {
        Grafos grafo = new Grafos(5);
        grafo.agregarArista(0, 1);
        grafo.agregarArista(0, 2);
        grafo.agregarArista(1, 3);
        grafo.agregarArista(2, 3);
        grafo.agregarArista(3, 4);

        grafo.mostrarMatriz();
        int menosConectado = grafo.verticeMenosConectado();
        System.out.println("Ejercicio 2 Grafos: ");
        System.out.println("Vertice menos conectado: " + menosConectado + " (" + grafo.nombres[menosConectado] + ")");
        System.out.println("Numero de conexiones: " + grafo.regresarNumVecinos(menosConectado));
        System.out.println("Ejercicio 3: ");
        System.out.println("El grafo es completo: " + grafo.esCompleto());
    }
}