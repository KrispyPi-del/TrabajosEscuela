package arboles;

public class ArbolBinarioImpl {

    public static void main(String[] args) {
        ArbolBinario arbol = new ArbolBinario();

        // Insertamos valores intercalados para formar un árbol equilibrado
        // Cambia el orden de inserción para forzar ramificaciones equilibradas
        arbol.raiz = arbol.insert(arbol.raiz, 40); // Raíz central
        arbol.raiz = arbol.insert(arbol.raiz, 20); // Subárbol izquierdo
        arbol.raiz = arbol.insert(arbol.raiz, 50);
        arbol.raiz = arbol.insert(arbol.raiz, 10);
        arbol.raiz = arbol.insert(arbol.raiz, 30);

        // Probamos los tres recorridos
        System.out.println("--- Recorridos del Árbol ---");

        System.out.print("Preorden:  ");
        arbol.preorden(arbol.raiz);
        System.out.println(); // Salto de línea

        System.out.print("Inorden:   ");
        arbol.inorden(arbol.raiz); // El inorden de un BST siempre sale ordenado de menor a mayor
        System.out.println();

        System.out.print("Postorden: ");
        arbol.postorden(arbol.raiz);
        System.out.println();

        System.out.println("Numero de nodos: " + arbol.contarNodos(arbol.raiz));
        System.out.println("Altura: " + arbol.altura(arbol.raiz));
        System.out.println("Contar hojas: " + arbol.contarHojas(arbol.raiz));
        System.out.println("Busqueda de 10: " + arbol.buscar(10));
        System.out.println("Busqueda de numero de menor valor: " + arbol.buscarMinimo(arbol.raiz));
        System.out.println("Buscar el elemento de mayo cantidad: " + arbol.buscarMayor(arbol.raiz));
    }
}
