package test;
import java.util.ArrayList;
public class Nodo {
    public ArrayList<Objeto> claves;
    public ArrayList<Nodo> hijos;
    public boolean leaf;

    public Nodo (boolean esHijo){
        this.leaf= esHijo;
        this.claves = new ArrayList<>();
        this.hijos = new ArrayList<>();
    }
}
