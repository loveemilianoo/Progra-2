package test;
public class ABB {
    public Producto raiz;

    public ABB() {
        this.raiz = null;
    }
    ///
    public Producto obtenRaiz(){
        return this.raiz;
    }

    public void insertar(Producto nuevo) {
        if (raiz == null) {
            raiz = nuevo;
        } else {
            insertarRecur(raiz, nuevo);
        }
    }
    private void insertarRecur(Producto actual, Producto nuevo) {
        if (nuevo.clave < actual.clave) {
            if (actual.izq == null) {
                actual.izq = nuevo;
            } else {
                insertarRecur(actual.izq, nuevo);
            }
        } else if (nuevo.clave > actual.clave) {
            if (actual.der == null) {
                actual.der = nuevo;
            } else {
                insertarRecur(actual.der, nuevo);
            }
        } else {
            actual.cant = nuevo.cant;
            System.out.println("Producto actualizado (clave existente)");
        }
    }
    ///
    public Producto buscar(int clave) {
        return buscarRecur(raiz, clave);
    }
    private Producto buscarRecur(Producto actual, int clave) {
        if (actual == null) {
            return null;
        }
        if (clave == actual.clave) {
            return actual;
        }
        if (clave < actual.clave) {
            return buscarRecur(actual.izq, clave);
        } else {
            return buscarRecur(actual.der, clave);
        }
    }
    ///
    public void eliminar(int clave) {
        raiz = eliminarRecur(raiz, clave);
    }
    private Producto eliminarRecur(Producto actual, int clave) {
        if (actual == null) {
            return null;
        }
        if (clave < actual.clave) {
            actual.izq = eliminarRecur(actual.izq, clave);
        } else if (clave > actual.clave) {
            actual.der = eliminarRecur(actual.der, clave);
        } else {
            if (actual.izq == null && actual.der == null) {
                return null;
            } else if (actual.izq == null) {
                return actual.der;
            } else if (actual.der == null) {
                return actual.izq;
            } else {
                Producto sucesor = encontrarMin(actual.der);
                actual.clave = sucesor.clave;
                actual.nomb = sucesor.nomb;
                actual.cant = sucesor.cant;
                actual.der = eliminarRecur(actual.der, sucesor.clave);
            }
        }
        return actual;
    }
    private Producto encontrarMin(Producto actual) {
        while (actual.izq != null) {
            actual = actual.izq;
        }
        return actual;
    }
    ///
    public void mostrarOrden() {
        mostrarOrdenRecur(raiz);
    }
    private void mostrarOrdenRecur(Producto actual) {
        if (actual != null) {
            mostrarOrdenRecur(actual.izq);
            System.out.println(actual);
            mostrarOrdenRecur(actual.der);
        }
    }
}
