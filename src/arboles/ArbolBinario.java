package arboles;

public class ArbolBinario {
    Nodo raiz;
    public Nodo insert(Nodo nodo, int valor){
        if (raiz == null) {
            return new Nodo(valor);
        }
        if (valor<raiz.valor) {
            raiz.izq = insert(raiz.izq, valor);
        }else if(valor > raiz.valor){
            raiz.dere = insert(raiz.dere, valor);
        }
        return nodo;
    }
    public void preorden(Nodo nodo){
        if (nodo != null) {
            System.out.println(nodo.valor);
            preorden(raiz.izq);
            preorden(raiz.dere);
        }
    }
}
