package test;
public class AVJ {
    public Nodo raiz;

    public int altura(Nodo newNodo){
        if(newNodo == null){
            return -1;
        }else{
            return newNodo.getAltura();
        }
    }

    public Nodo rotarIzq(Nodo newNodo) {
        Nodo nRaiz = newNodo.getDer();
        newNodo.setDer(nRaiz.getIzq());
        nRaiz.setIzq(newNodo);
        newNodo.setAltura(Math.max(altura(newNodo.getIzq()), altura(newNodo.getDer())) + 1);
        nRaiz.setAltura(Math.max(altura(nRaiz.getIzq()), altura(nRaiz.getDer())) + 1);
        return nRaiz;
    }

    public Nodo rotarDer(Nodo newNodo) {
        Nodo nRaiz = newNodo.getIzq();
        newNodo.setIzq(nRaiz.getDer());
        nRaiz.setDer(newNodo);
        newNodo.setAltura(Math.max(altura(newNodo.getIzq()), altura(newNodo.getDer())) + 1);
        nRaiz.setAltura(Math.max(altura(nRaiz.getIzq()), altura(nRaiz.getDer())) + 1);
        return nRaiz;
    }

    public void insertarObj(Datos datos) {
        this.raiz = insertarNodo( datos,this.raiz);
    }
    public Nodo insertarNodo(Datos datos, Nodo newNodo) {
        if (newNodo == null) {
            return new Nodo(datos, null, null, 0);
        }
        if (datos.getClave() < newNodo.getDatos().getClave()) {
            if (newNodo.getIzq() == null) {
                newNodo.setIzq(new Nodo(datos, null, null, 0));
            } else {
                newNodo.setIzq(insertarNodo(datos, newNodo.getIzq()));
            }
        } else if (datos.getClave() > newNodo.getDatos().getClave()) {
            if (newNodo.getDer() == null) {
                newNodo.setDer(new Nodo(datos, null, null, 0));
            } else {
                newNodo.setDer(insertarNodo(datos, newNodo.getDer()));
            }
        } else {
            System.out.println("Clave duplicada: " + datos.getClave());
        }

        newNodo.setAltura(Math.max(altura(newNodo.getIzq()), altura(newNodo.getDer())) + 1);
        int factorEqui = altura(newNodo.getIzq()) - altura(newNodo.getDer());

        if (factorEqui > 1) {
            if (datos.getClave() < newNodo.getIzq().getDatos().getClave()) {
                return rotarDer(newNodo);
            } else {
                newNodo.setIzq(rotarDer(newNodo.getIzq()));
                return rotarDer(newNodo);
            }
        }
        if (factorEqui < -1) {
            if (datos.getClave() > newNodo.getDer().getDatos().getClave()) {
                return rotarIzq(newNodo);
            } else {
                newNodo.setDer(rotarIzq(newNodo.getDer()));
                return rotarIzq(newNodo);
            }
        }
        return newNodo;
    }

    public void mostrar(Nodo nodo) {
        if (nodo != null) {
            if (nodo == nodo.getIzq() || nodo == nodo.getDer()) {
                System.out.println("Error: Nodo apunta a sí mismo: " + nodo.getDatos());
                return;
            }
            mostrar(nodo.getIzq());
            if (nodo.getDatos() != null)
                System.out.println(nodo.getDatos().toString());
            mostrar(nodo.getDer());
        }
    }

    public void eliminar(int clave) {
        raiz = eliminarRecur(raiz, clave);
    }
    private Nodo eliminarRecur(Nodo actual, int clave) {
        if (actual == null) {
            return null;
        }
        if (clave < actual.getDatos().getClave()) {
            actual.izq = eliminarRecur(actual.izq, clave);
        } else if (clave > actual.getDatos().getClave()) {
            actual.der = eliminarRecur(actual.der, clave);
        } else {
            if (actual.izq == null && actual.der == null) {
                return null;
            } else if (actual.izq == null) {
                return actual.der;
            } else if (actual.der == null) {
                return actual.izq;
            } else {
                Nodo sucesor = encontrarMin(actual.der);
                actual.setDatos(sucesor.getDatos());
                actual.der = eliminarRecur(actual.der, sucesor.getDatos().getClave());
            }
        }
        actual.setAltura(Math.max(altura(actual.getIzq()), altura(actual.getDer())) + 1);
        int factorEqui = altura(actual.getIzq()) - altura(actual.getDer());

        if (factorEqui > 1) {
            if (altura(actual.getIzq().getIzq()) < actual.getIzq().getDatos().getClave()) {
                return rotarDer(actual);
            } else {
                actual.setIzq(rotarDer(actual.getIzq()));
                return rotarDer(actual);
            }
        }
        if (factorEqui < -1) {
            if (altura(actual.getDer().getDer()) >= altura(actual.getDer().getIzq())) {
                return rotarIzq(actual);
            } else {
                actual.setDer(rotarIzq(actual.getDer()));
                return rotarIzq(actual);
            }
        }
        return actual;
    }
    private Nodo encontrarMin(Nodo actual) {
        while (actual.izq != null) {
            actual = actual.izq;
        }
        return actual;
    }

    public Nodo buscar(int clave) {
        Nodo aux = raiz;

        while (aux != null) {
            System.out.println("Pasa por: "+aux.getDatos().getClave());
            if (clave == aux.getDatos().getClave()) {
                return aux;
            } else if (clave < aux.getDatos().getClave()) {
                aux = aux.getIzq();
            } else {
                aux = aux.getDer();
            }
        }
        System.out.println("No existe");
        return null;
    }
}
