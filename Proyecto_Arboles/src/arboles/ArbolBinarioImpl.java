package arboles;

public class ArbolBinarioImpl {

    public static void main(String[] args) throws Exception {
        ArbolBinario arbol = new ArbolBinario();

        arbol.raiz = arbol.insert(arbol.raiz, 50);
        arbol.raiz = arbol.insert(arbol.raiz, 30);
        arbol.raiz = arbol.insert(arbol.raiz, 70);
        arbol.raiz = arbol.insert(arbol.raiz, 20);
        arbol.raiz = arbol.insert(arbol.raiz, 40);
        arbol.raiz = arbol.insert(arbol.raiz, 60);
        arbol.raiz = arbol.insert(arbol.raiz, 80);
        arbol.raiz = arbol.insert(arbol.raiz, 35);
        System.out.println("Ejercicio 2: ");
        System.out.println("Suma total: " + arbol.sumaTotal());
        System.out.println("Ejercicio 3: ");
        System.out.println("Esta balanceado: " + arbol.estaBalanceado());
    }
}
