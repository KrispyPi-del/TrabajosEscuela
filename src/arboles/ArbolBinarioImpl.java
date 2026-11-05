package arboles;

public class ArbolBinarioImpl {
    public static void main(String[] args) {
        ArbolBinario arbol = new ArbolBinario();
        
        // Insertamos valores intercalados para formar un árbol equilibrado
        arbol.raiz = arbol.insert(arbol.raiz, 30); // Esta será la raíz principal
        arbol.raiz = arbol.insert(arbol.raiz, 15);
        arbol.raiz = arbol.insert(arbol.raiz, 40);
        arbol.raiz = arbol.insert(arbol.raiz, 10);
        arbol.raiz = arbol.insert(arbol.raiz, 22);
        arbol.raiz = arbol.insert(arbol.raiz, 50);
        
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
    }
}
