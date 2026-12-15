package arboles;

public class ArbolBinario {

    public Nodo raiz;

    public ArbolBinario() {
        this.raiz = null;
    }

    public Nodo insert(Nodo actual, int valor) {
        if (actual == null) {
            return new Nodo(valor);
        }

        if (valor < actual.valor) {
            actual.izq = insert(actual.izq, valor);
        }
        else if (valor > actual.valor) {
            actual.dere = insert(actual.dere, valor);
        }
        return actual;
    }

    public void preorden(Nodo nodo) {
        if (nodo != null) {
            System.out.print(nodo.valor + " ");
            preorden(nodo.izq);
            preorden(nodo.dere);
        }
    }

    public void inorden(Nodo nodo) {
        if (nodo != null) {
            inorden(nodo.izq);
            System.out.print(nodo.valor + " ");
            inorden(nodo.dere);
        }
    }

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
            throw new RuntimeException("Nodo vacio");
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
    public int sumaTotal() {
        return sumaTotal(this.raiz);
    }

    public int sumaTotal(Nodo raiz) {
        if (raiz == null) {
            return 0;
        }
        return raiz.valor + sumaTotal(raiz.izq) + sumaTotal(raiz.dere);
    }
    public boolean estaBalanceado() {
        return estaBalanceado(this.raiz);
    }

    public boolean estaBalanceado(Nodo raiz) {
        if (raiz == null) {
            return true;
        }

        int alturaIzq = altura(raiz.izq);
        int alturaDerecha = altura(raiz.dere);
        int diferencia = Math.abs(alturaIzq - alturaDerecha);

        if (diferencia > 1) {
            return false;
        }

        return estaBalanceado(raiz.izq) && estaBalanceado(raiz.dere);
    }
}
