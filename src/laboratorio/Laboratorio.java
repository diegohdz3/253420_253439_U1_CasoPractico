package laboratorio;

/**
 * Controla los 10 equipos informáticos del laboratorio y la bitácora de sesiones prácticas
 * utilizando arreglos de objetos (Equipo[] y RegistroBitacora[]).
 */
public class Laboratorio {
    public static final int MAX_EQUIPOS = 10;
    public static final int MAX_REGISTROS = 100;

    // Arreglos de objetos obligatorios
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

    /**
     * Busca un equipo por su número (1 a 10).
     */
    public Equipo buscarEquipo(int numeroEquipo) {
        if (numeroEquipo < 1 || numeroEquipo > MAX_EQUIPOS) {
            return null;
        }
        return equipos[numeroEquipo - 1];
    }

    /**
     * Registra el inicio de una sesión práctica en la bitácora y marca el equipo como ocupado.
     */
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

    /**
     * Finaliza la sesión activa de un equipo y lo marca nuevamente como disponible.
     */
    public boolean finalizarSesion(int numeroEquipo, String horaFin) {
        Equipo equipo = buscarEquipo(numeroEquipo);
        if (equipo == null || equipo.isDisponible()) {
            return false;
        }

        // Busca el registro activo más reciente para este equipo
        for (int i = totalRegistros - 1; i >= 0; i--) {
            if (bitacora[i].getEquipo().getNumeroEquipo() == numeroEquipo && bitacora[i].estaActiva()) {
                bitacora[i].setHoraFin(horaFin);
                equipo.setDisponible(true);
                return true;
            }
        }
        return false;
    }

    /**
     * Consulta el historial detallado de uso de un equipo específico.
     * Retorna un arreglo de objetos RegistroBitacora con el tamaño exacto de coincidencias.
     */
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

    /**
     * Consulta el historial de uso filtrando por coincidencia parcial del nombre del usuario.
     */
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

    /**
     * Retorna un arreglo con todos los registros almacenados actualmente en la bitácora.
     */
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
