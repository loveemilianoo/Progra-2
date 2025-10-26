package test;
public class Celular {
    private String marc;
    private String mod;
    private int cam;

    public Celular(String mod, String marc, int cam) {
        this.mod = mod;
        this.marc = marc;
        this.cam = cam;
    }

    public int getCam() {
        return cam;
    }
    public void setCam(int cam) {
        this.cam = cam;
    }
    public String getMarc() {
        return marc;
    }
    public void setMarc(String marc) {
        this.marc = marc;
    }
    public String getMod() {
        return mod;
    }
    public void setMod(String mod) {
        this.mod = mod;
    }

    @Override
    public String toString() {
        return "Celular" +
                "Modelo: " + mod + '\'' +
                ", Marca: '" + marc + '\'' +
                ", Cámara de " + cam + " px";
    }
}

