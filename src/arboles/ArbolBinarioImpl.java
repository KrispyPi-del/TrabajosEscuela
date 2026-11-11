package arboles;

public class ArbolBinarioImpl {

    public static void main(String[] args) throws Exception {
        ArbolBinario arbol = new ArbolBinario();

        arbol.raiz = arbol.insert(arbol.raiz, 40);
        arbol.raiz = arbol.insert(arbol.raiz, 20);
        arbol.raiz = arbol.insert(arbol.raiz, 50);
        arbol.raiz = arbol.insert(arbol.raiz, 10);
        arbol.raiz = arbol.insert(arbol.raiz, 30);

        System.out.println("--- Recorridos del Árbol ---");

        System.out.print("Preorden:  ");
        arbol.preorden(arbol.raiz);
        System.out.println(); // Salto de línea

        System.out.print("Inorden:   ");
        arbol.inorden(arbol.raiz);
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
