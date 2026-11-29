package laboratorio;

public class Laboratorio {
    public static final int MAX_EQUIPOS = 10;
    public static final int MAX_REGISTROS = 100;

    private Equipo[] equipos;
    private RegistroBitacora[] bitacora;
    private int totalRegistros;

    public Laboratorio() {
        this.equipos = new Equipo[MAX_EQUIPOS];
        for (int i = 0; i < MAX_EQUIPOS; i++) {
            int numero = i + 1;
            this.equipos[i] = new Equipo(numero, String.format("PC-%02d", numero));
        }

        this.bitacora = new RegistroBitacora[MAX_REGISTROS];
        this.totalRegistros = 0;
    }

    public Equipo buscarEquipo(int numeroEquipo) {
        if (numeroEquipo < 1 || numeroEquipo > MAX_EQUIPOS) {
            return null;
        }
        return equipos[numeroEquipo - 1];
    }

    public boolean registrarSesion(int numeroEquipo, String nombreUsuario, String tipoUsuario,
                                   String fecha, String horaInicio) {
        if (totalRegistros >= MAX_REGISTROS) {
            return false;
        }

        Equipo equipo = buscarEquipo(numeroEquipo);
        if (equipo == null || !equipo.isDisponible()) {
            return false;
        }

        Usuario usuario = new Usuario(nombreUsuario, tipoUsuario);
        int nuevoId = totalRegistros + 1;
        RegistroBitacora registro = new RegistroBitacora(nuevoId, equipo, usuario, fecha, horaInicio);

        bitacora[totalRegistros] = registro;
        totalRegistros++;
        equipo.setDisponible(false);
        return true;
    }

    public boolean finalizarSesion(int numeroEquipo, String horaFin) {
        Equipo equipo = buscarEquipo(numeroEquipo);
        if (equipo == null || equipo.isDisponible()) {
            return false;
        }

        for (int i = totalRegistros - 1; i >= 0; i--) {
            if (bitacora[i].getEquipo().getNumeroEquipo() == numeroEquipo && bitacora[i].estaActiva()) {
                bitacora[i].setHoraFin(horaFin);
                equipo.setDisponible(true);
                return true;
            }
        }
        return false;
    }

    public RegistroBitacora[] consultarHistorialPorEquipo(int numeroEquipo) {
        int contador = contarUsosPorEquipo(numeroEquipo);
        RegistroBitacora[] historial = new RegistroBitacora[contador];
        int indice = 0;

        for (int i = 0; i < totalRegistros; i++) {
            if (bitacora[i].getEquipo().getNumeroEquipo() == numeroEquipo) {
                historial[indice] = bitacora[i];
                indice++;
            }
        }
        return historial;
    }

    public RegistroBitacora[] consultarHistorialPorUsuario(String nombreParcial) {
        String filtro = nombreParcial.trim().toLowerCase();
        int contador = 0;

        for (int i = 0; i < totalRegistros; i++) {
            if (bitacora[i].getUsuario().getNombreCompleto().toLowerCase().contains(filtro)) {
                contador++;
            }
        }

        RegistroBitacora[] historial = new RegistroBitacora[contador];
        int indice = 0;
        for (int i = 0; i < totalRegistros; i++) {
            if (bitacora[i].getUsuario().getNombreCompleto().toLowerCase().contains(filtro)) {
                historial[indice] = bitacora[i];
                indice++;
            }
        }
        return historial;
    }

    public RegistroBitacora[] consultarBitacoraCompleta() {
        RegistroBitacora[] resultado = new RegistroBitacora[totalRegistros];
        for (int i = 0; i < totalRegistros; i++) {
            resultado[i] = bitacora[i];
        }
        return resultado;
    }

    public int contarUsosPorEquipo(int numeroEquipo) {
        int contador = 0;
        for (int i = 0; i < totalRegistros; i++) {
            if (bitacora[i].getEquipo().getNumeroEquipo() == numeroEquipo) {
                contador++;
            }
        }
        return contador;
    }

    public Equipo[] getEquipos() {
        return equipos;
    }

    public int getTotalRegistros() {
        return totalRegistros;
    }
}
