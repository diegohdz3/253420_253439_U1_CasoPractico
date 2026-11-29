package laboratorio;

/**
 * Representa uno de los 10 equipos informáticos disponibles en el laboratorio de cómputo.
 */
public class Equipo {
    private int numeroEquipo;
    private String descripcion;
    private boolean disponible;

    public Equipo(int numeroEquipo, String descripcion) {
        this.numeroEquipo = numeroEquipo;
        this.descripcion = descripcion;
        this.disponible = true;
    }

    public int getNumeroEquipo() {
        return numeroEquipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        String estado = disponible ? "DISPONIBLE" : "OCUPADO";
        return String.format("Equipo #%02d (%s) - Estado: %s", numeroEquipo, descripcion, estado);
    }
}
