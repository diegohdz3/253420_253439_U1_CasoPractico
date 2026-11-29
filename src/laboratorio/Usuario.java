package laboratorio;

public class Usuario {
    private String nombreCompleto;
    private String tipo;

    public Usuario(String nombreCompleto, String tipo) {
        this.nombreCompleto = nombreCompleto;
        this.tipo = tipo;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return nombreCompleto + " (" + tipo + ")";
    }
}
