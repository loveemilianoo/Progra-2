package test;
import java.util.ArrayList;
import java.util.List;
public class Nodo <M extends Comparable<M>> {
    int gra;
    List<M> cla;
    List<Nodo<M>> hij;
    boolean hoja;

    public Nodo(int gra, boolean hoja) {
        this.gra = gra;
        this.cla = new ArrayList<>();
        this.hij = new ArrayList<>();
        this.hoja = hoja;
    }
}
