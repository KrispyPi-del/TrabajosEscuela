package arboles;

public class ArbolBinarioImpl {

    public static void main(String[] args) {
        ArbolBinario arbol = new ArbolBinario();

        arbol.raiz = arbol.insert(arbol.raiz, 50);
        arbol.raiz = arbol.insert(arbol.raiz, 30);
        arbol.raiz = arbol.insert(arbol.raiz, 70);
        arbol.raiz = arbol.insert(arbol.raiz, 20);
        arbol.raiz = arbol.insert(arbol.raiz, 40);
        arbol.raiz = arbol.insert(arbol.raiz, 60);
        arbol.raiz = arbol.insert(arbol.raiz, 80);
        arbol.raiz = arbol.insert(arbol.raiz, 35);

        System.out.println("Valor maximo en el arbol " + arbol.buscarMayor(arbol.raiz));
        System.out.println("Valor minimo en el arbol " + arbol.buscarMinimo(arbol.raiz));
    }
}
