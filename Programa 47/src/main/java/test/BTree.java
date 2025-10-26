package test;
public class BTree <M extends Comparable<M>> {
    public Nodo<M> raiz;
    public int gra;

    public BTree(int gra) {
        this.raiz = new Nodo<> (gra, true);
        this.gra = gra;
    }

    public void put(M clave){
        if (raiz.cla.size() == 2*gra-1){
            Nodo <M> nuev= new Nodo<>(gra, false);
            nuev.hij.add(raiz);
            dividir(nuev, 0, raiz);
            insertar(nuev, clave);
            raiz = nuev;
        }else{
            insertar(raiz, clave);
        }
    }

    public void dividir (Nodo <M> pai, int pos, Nodo <M> hijo){
        Nodo <M> nuev= new Nodo<>(gra, hijo.hoja);
        for (int i = 0; i < gra-1; i++){
            nuev.cla.add(hijo.cla.get(i+gra));
        }
        if (!hijo.hoja){
            for (int i = 0; i < gra; i++){
                nuev.hij.add(hijo.hij.get(i+gra));
            }
        }
        hijo.cla.subList(gra-1, hijo.cla.size()).clear();
        if (!hijo.hoja){
            hijo.hij.subList(gra, hijo.hij.size()).clear();
        }
        pai.hij.add(pos+1, nuev);
    }

    public void insertar (Nodo <M> nodo, M clave){
        int i = nodo.cla.size()-1;
        if (nodo.hoja){
            while (i >= 0 && clave.compareTo(nodo.cla.get(i)) < 0){
                i--;
            }
            nodo.cla.add(i+1, clave);
        }else{
            while (i >= 0 && clave.compareTo(nodo.cla.get(i)) < 0){
                i--;
            }
            i++;
            if (nodo.hij.get(i).cla.size() == 2*gra-1){
                dividir(nodo, i, nodo.hij.get(i));
                if (clave.compareTo(nodo.cla.get(i)) > 0){
                    i++;
                }
            }
            insertar(nodo.hij.get(i), clave);
        }
    }

    public void mostrar(Nodo <M> nodo){
        if (nodo != null){
            for (int i = 0; i < nodo.cla.size(); i++){
                if (!nodo.hoja){
                    mostrar(nodo.hij.get(i));
                }
                System.out.println(nodo.cla.get(i));
            }
            if (!nodo.hoja){
                mostrar(nodo.hij.get(nodo.cla.size()));
            }
        }
    }

    public void eliminar(M clave){
        if (raiz == null) {
            System.out.println("El arbol esta vacio");
        } else {
            eliminar(raiz, clave);
            if (raiz.cla.size() == 0) {
                if (!raiz.hoja) {
                    raiz = raiz.hij.get(0);
                } else {
                    raiz = null;
                }
            }
        }
    }
    public void eliminar(Nodo <M> nodo, M clave) {
        if (raiz == null) {
            System.out.println("El arbol esta vacio");
        } else {
            eliminar(raiz, clave);
            if (raiz.cla.size() == 0) {
                if (!raiz.hoja) {
                    raiz = raiz.hij.get(0);
                } else {
                    raiz = null;
                }
            }
        }
    }

    public M buscar(M clave) {
        return buscar(raiz, clave);
    }
    private M buscar(Nodo<M> nodo, M clave) {
        if (nodo == null) {
            return null; // Tree is empty or key not found
        }
        int i = 0;
        // Find the first key greater than or equal to the search key
        while (i < nodo.cla.size() && clave.compareTo(nodo.cla.get(i)) > 0) {
            i++;
        }
        // If the key is found, return it
        if (i < nodo.cla.size() && clave.compareTo(nodo.cla.get(i)) == 0) {
            return nodo.cla.get(i);
        }
        // If the node is a leaf, the key is not present
        if (nodo.hoja) {
            return null;
        }
        // Recur to the appropriate child
        return buscar(nodo.hij.get(i), clave);
    }
}
