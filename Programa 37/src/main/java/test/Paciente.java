package test;
public class Paciente {
    private String nomb;
    private String enfe;
    private Integer clave;

    public Paciente(String nomb, String enfe, Integer clave) {
        this.nomb = nomb;
        this.enfe = enfe;
        this.clave = clave;
    }

    public String getNomb() {
        return nomb;
    }
    public void setNomb(String nomb) {
        this.nomb = nomb;
    }
    public String getEnfe() {
        return enfe;
    }
    public void setEnfe(String enfe) {
        this.enfe = enfe;
    }
    public Integer getClave() {
        return clave;
    }
    public void setClave(Integer clave) {
        this.clave = clave;
    }
}