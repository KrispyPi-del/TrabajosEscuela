package arboles;

public class ArbolBinario {
    public Nodo raiz; // La dejamos pública para que tu main acceda a ella sin problemas

    public Nodo insert(Nodo nodo, int valor){
        // 1. Si el nodo actual es nulo, creamos el nuevo nodo aquí
        if (nodo == null) {
            return new Nodo(valor);
        }
        
        // 2. Usamos "nodo" (el parámetro), NO "raiz"
        if (valor < nodo.valor) {
            nodo.izq = insert(nodo.izq, valor);
        } else if (valor > nodo.valor) {
            nodo.dere = insert(nodo.dere, valor);
        }
        
        // 3. Retornamos el nodo actual modificado
        return nodo;
    }

    public void preorden(Nodo nodo){
        if (nodo != null) {
            System.out.print(nodo.valor + " "); // Imprime en la misma línea para que sea legible
            preorden(nodo.izq);  // Usar nodo, NO raiz
            preorden(nodo.dere); // Usar nodo, NO raiz
        }
    }

    public void inorden(Nodo nodo){
        if (nodo != null) {
            inorden(nodo.izq);   // Usar nodo, NO raiz
            System.out.print(nodo.valor + " ");
            inorden(nodo.dere);  // Usar nodo, NO raiz
        }
    }

    public void postorden(Nodo nodo){
        if (nodo != null) {
            postorden(nodo.izq);  // Usar nodo, NO raiz
            postorden(nodo.dere); // Usar nodo, NO raiz
            System.out.print(nodo.valor + " ");
        }
    }
}
