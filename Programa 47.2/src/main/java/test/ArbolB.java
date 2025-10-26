package test;
public class ArbolB {
    private Nodo raiz;
    private int grad;

    public ArbolB(int grado) {
        this.grad = grado;
        this.raiz = new Nodo(true);
    }
    /// ///
    public void insertar(Objeto mueble) {
        Nodo r = raiz;
        if (r.claves.size() == 2 * grad - 1) {
            Nodo nuevo = new Nodo(false);
            nuevo.hijos.add(r);
            dividirHijo(nuevo, 0);
            insertarNoLleno(nuevo, mueble);
            raiz = nuevo;
        } else {
            insertarNoLleno(r, mueble);
        }
    }
    private void dividirHijo(Nodo padre, int i) {
        Nodo y = padre.hijos.get(i);
        Nodo z = new Nodo(y.leaf);
        for (int j = 0; j < grad - 1; j++) {
            z.claves.add(y.claves.remove(grad));
        }
        if (!y.leaf) {
            for (int j = 0; j < grad; j++) {
                z.hijos.add(y.hijos.remove(grad));
            }
        }
        padre.hijos.add(i + 1, z);
        padre.claves.add(i, y.claves.remove(grad - 1));
    }
    private void insertarNoLleno(Nodo nodo, Objeto mueble) {
        int i = nodo.claves.size() - 1;

        if (nodo.leaf) {
            while (i >= 0 && mueble.clave < nodo.claves.get(i).clave) {
                i--;
            }
            nodo.claves.add(i + 1, mueble);
        } else {
            while (i >= 0 && mueble.clave < nodo.claves.get(i).clave) {
                i--;
            }
            i++;
            if (nodo.hijos.get(i).claves.size() == 2 * grad - 1) {
                dividirHijo(nodo, i);
                if (mueble.clave > nodo.claves.get(i).clave) {
                    i++;
                }
            }
            insertarNoLleno(nodo.hijos.get(i), mueble);
        }
    }

    /// ///
    public Objeto buscar(int clave) {
        return buscarRec(raiz, clave);
    }
    private Objeto buscarRec(Nodo nodo, int clave) {
        int i = 0;
        while (i < nodo.claves.size() && clave > nodo.claves.get(i).clave) {
            i++;
        }
        if (i < nodo.claves.size() && clave == nodo.claves.get(i).clave) {
            return nodo.claves.get(i);
        }
        if (nodo.leaf) {
            return null;
        }
        return buscarRec(nodo.hijos.get(i), clave);
    }

    /// ///
    public void imprimir() {
        imprimirRec(raiz, 0);
    }
    private void imprimirRec(Nodo nodo, int nivel) {
        System.out.println("Nivel " + nivel + ": " + nodo.claves);
        if (!nodo.leaf) {
            for (Nodo hijo : nodo.hijos) {
                imprimirRec(hijo, nivel + 1);
            }
        }
    }

    /// ///
    public void eliminar(int clave) {
        eliminarRec(raiz, clave);
        if (raiz.claves.size() == 0 && !raiz.leaf) {
            raiz = raiz.hijos.get(0);
        }
    }
    private void eliminarRec(Nodo nodo, int clave) {
        int idx = 0;
        while (idx < nodo.claves.size() && clave > nodo.claves.get(idx).clave) {
            idx++;
        }
        if (idx < nodo.claves.size() && nodo.claves.get(idx).clave == clave) {
            if (nodo.leaf) {
                nodo.claves.remove(idx);
            } else {
                eliminarEnInterno(nodo, idx);
            }
            return;
        }
        if (nodo.leaf) {
            return;
        }
        if (nodo.hijos.get(idx).claves.size() < grad) {
            llenar(nodo, idx);
        }
        if (idx >= nodo.claves.size()) {
            eliminarRec(nodo.hijos.get(idx - 1), clave);
        } else {
            eliminarRec(nodo.hijos.get(idx), clave);
        }
    }
    private void eliminarEnInterno(Nodo nodo, int idx) {
        Objeto m = nodo.claves.get(idx);
        Nodo hijoAnterior = nodo.hijos.get(idx);
        Nodo hijoSiguiente = nodo.hijos.get(idx + 1);
        if (hijoAnterior.claves.size() >= grad) {
            Objeto predecesor = obtenerMaximo(hijoAnterior);
            nodo.claves.set(idx, predecesor);
            eliminarRec(hijoAnterior, predecesor.clave);
        } else if (hijoSiguiente.claves.size() >= grad) {
            Objeto sucesor = obtenerMinimo(hijoSiguiente);
            nodo.claves.set(idx, sucesor);
            eliminarRec(hijoSiguiente, sucesor.clave);
        } else {
            fusionar(nodo, idx);
            eliminarRec(hijoAnterior, m.clave);
        }
    }
    private Objeto obtenerMaximo(Nodo nodo) {
        while (!nodo.leaf) {
            nodo = nodo.hijos.get(nodo.hijos.size() - 1);
        }
        return nodo.claves.get(nodo.claves.size() - 1);
    }
    private Objeto obtenerMinimo(Nodo nodo) {
        while (!nodo.leaf) {
            nodo = nodo.hijos.get(0);
        }
        return nodo.claves.get(0);
    }
    private void llenar(Nodo nodo, int idx) {
        if (idx > 0 && nodo.hijos.get(idx - 1).claves.size() >= grad) {
            tomarPrestadoIzq(nodo, idx);
        } else if (idx < nodo.hijos.size() - 1 && nodo.hijos.get(idx + 1).claves.size() >= grad) {
            tomarPrestadoDer(nodo, idx);
        } else {
            if (idx < nodo.hijos.size() - 1) {
                fusionar(nodo, idx);
            } else {
                fusionar(nodo, idx - 1);
            }
        }
    }
    private void tomarPrestadoIzq(Nodo nodo, int idx) {
        Nodo hijo = nodo.hijos.get(idx);
        Nodo hermano = nodo.hijos.get(idx - 1);
        hijo.claves.add(0, nodo.claves.get(idx - 1));
        if (!hermano.leaf) {
            hijo.hijos.add(0, hermano.hijos.remove(hermano.hijos.size() - 1));
        }
        nodo.claves.set(idx - 1, hermano.claves.remove(hermano.claves.size() - 1));
    }
    private void tomarPrestadoDer(Nodo nodo, int idx) {
        Nodo hijo = nodo.hijos.get(idx);
        Nodo hermano = nodo.hijos.get(idx + 1);
        hijo.claves.add(nodo.claves.get(idx));
        if (!hermano.leaf) {
            hijo.hijos.add(hermano.hijos.remove(0));
        }
        nodo.claves.set(idx, hermano.claves.remove(0));
    }
    private void fusionar(Nodo nodo, int idx) {
        Nodo hijo = nodo.hijos.get(idx);
        Nodo hermano = nodo.hijos.get(idx + 1);
        hijo.claves.add(nodo.claves.remove(idx));
        hijo.claves.addAll(hermano.claves);
        if (!hijo.leaf) {
            hijo.hijos.addAll(hermano.hijos);
        }
        nodo.hijos.remove(idx + 1);
    }
}
