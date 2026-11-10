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
        } 
        // Si el valor es mayor, va al subárbol derecho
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
}

