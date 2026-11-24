package grafos;

public class GrafoMatrizMaterias {

    public static void main(String[] args) {
        Grafos grafo = new Grafos(5);

        // Asignar nombres en el orden solicitado (0 a 4)
        grafo.asignarNombre(0, "Calculo");
        grafo.asignarNombre(1, "Programacion");
        grafo.asignarNombre(2, "Redes");
        grafo.asignarNombre(3, "Base de Datos");
        grafo.asignarNombre(4, "Algebra");

        // Conexiones solicitadas
        grafo.agregarArista(0, 1); // Calculo - Programacion
        grafo.agregarArista(0, 3); // Calculo - Base de Datos
        grafo.agregarArista(3, 2); // Base de Datos - Redes
        grafo.agregarArista(3, 4); // Base de Datos - Algebra

        // Mostrar resultados
        grafo.mostrarMatriz();
        grafo.regresarVecinos(0);
        grafo.mostrarParadasPorVertice();
        grafo.recorridoProfundidad(0);
        grafo.recorridoPorPasos(0);
    }
}
