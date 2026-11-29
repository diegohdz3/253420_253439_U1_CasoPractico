package laboratorio;

/**
 * Representa un registro en la bitácora del laboratorio para una sesión práctica.
 */
public class RegistroBitacora {
    private int idRegistro;
    private Equipo equipo;
    private Usuario usuario;
    private String fecha;      // Formato dd/MM/yyyy
    private String horaInicio; // Formato HH:mm:ss
    private String horaFin;    // "En curso" mientras la sesión esté activa

    public RegistroBitacora(int idRegistro, Equipo equipo, Usuario usuario, String fecha, String horaInicio) {
        this.idRegistro = idRegistro;
        this.equipo = equipo;
        this.usuario = usuario;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = "En curso";
    }

    public int getIdRegistro() {
        return idRegistro;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public String getFecha() {
        return fecha;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
    }

    public boolean estaActiva() {
        return "En curso".equals(horaFin);
    }

    @Override
    public String toString() {
        return String.format(
            "Registro #%03d | Equipo #%02d | Usuario: %-28s | Fecha: %s | Inicio: %s | Fin: %s",
            idRegistro,
            equipo.getNumeroEquipo(),
            usuario.toString(),
            fecha,
            horaInicio,
            horaFin
        );
    }
}
