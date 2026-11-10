package arboles;

public class ArbolBinario {

    // La raíz del árbol que utilizas en tu método main
    public Nodo raiz;

    public ArbolBinario() {
        this.raiz = null;
    }

    // Método recursivo para insertar un valor en un Árbol Binario de Búsqueda (BST)
    public Nodo insert(Nodo actual, int valor) {
        // Si llegamos a una posición vacía, creamos y retornamos el nuevo nodo
        if (actual == null) {
            return new Nodo(valor);
        }

        // Si el valor es menor, va al subárbol izquierdo
        if (valor < actual.valor) {
            actual.izq = insert(actual.izq, valor);
        } // Si el valor es mayor, va al subárbol derecho
        else if (valor > actual.valor) {
            actual.dere = insert(actual.dere, valor);
        }

        // Retornamos el nodo actual (sin cambios) para mantener la estructura unida
        return actual;
    }

    // Recorrido Preorden: Raíz -> Izquierda -> Derecha
    public void preorden(Nodo nodo) {
        if (nodo != null) {
            System.out.print(nodo.valor + " ");
            preorden(nodo.izq);
            preorden(nodo.dere);
        }
    }

    // Recorrido Inorden: Izquierda -> Raíz -> Derecha
    public void inorden(Nodo nodo) {
        if (nodo != null) {
            inorden(nodo.izq);
            System.out.print(nodo.valor + " ");
            inorden(nodo.dere);
        }
    }

    // Recorrido Postorden: Izquierda -> Derecha -> Raíz
    public void postorden(Nodo nodo) {
        if (nodo != null) {
            postorden(nodo.izq);
            postorden(nodo.dere);
            System.out.print(nodo.valor + " ");
        }
    }

    public int contarNodos(Nodo raiz) {
        if (raiz == null) {
            return 0;
        }
        return 1 + contarNodos(raiz.izq) + contarNodos(raiz.dere);
    }

    public int altura(Nodo raiz) {
        if (raiz == null) {
            return 0;
        }
        int alturaIzq = altura(raiz.izq);
        int alturaDerecha = altura(raiz.dere);
        return Math.max(alturaIzq, alturaDerecha) + 1;
    }

    public int contarHojas(Nodo raiz) {
        if (raiz.izq == null && raiz.dere == null) {
            return 1;
        }
        return contarHojas(raiz.izq) + contarHojas(raiz.dere);
    }

    public boolean buscar(int valor) {
        return buscarRecursivo(this.raiz, valor);
    }

    private boolean buscarRecursivo(Nodo actual, int valor) {
        if (actual == null) {
            return false;
        }

        if (valor == actual.valor) {
            return true;
        }

        if (valor < actual.valor) {
            return buscarRecursivo(actual.izq, valor);
        } else {
            return buscarRecursivo(actual.dere, valor);
        }
    }
    public int  buscarMinimo (Nodo raiz){
        int valor_min = raiz.valor;
        if (raiz.izq == null){
            return valor_min;
        }
        return buscarMinimo(raiz.izq);
    }
    public int buscarMayor(Nodo raiz){
        int valor_may = raiz.valor;
        if (raiz.dere == null){
            return valor_may;
        }
        return buscarMayor(raiz.dere);
    }
}
