package laboratorio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 * Aplicación principal de consola para el control del uso de equipos
 * en el laboratorio de cómputo (Ejercicio #7).
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Laboratorio laboratorio = new Laboratorio();
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm:ss");

    public static void main(String[] args) {
        int opcion = 0;

        System.out.println("===============================================================");
        System.out.println("   SISTEMA DE CONTROL DE LABORATORIO DE CÓMPUTO (10 EQUIPOS)   ");
        System.out.println("===============================================================");

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    mostrarEstadoEquipos();
                    break;
                case 2:
                    registrarInicioSesion();
                    break;
                case 3:
                    finalizarSesionEquipo();
                    break;
                case 4:
                    consultarHistorialEquipo();
                    break;
                case 5:
                    consultarHistorialUsuario();
                    break;
                case 6:
                    mostrarBitacoraCompleta();
                    break;
                case 7:
                    System.out.println("\nSaliendo del sistema. ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("\n[!] Opción no válida. Intente nuevamente.");
            }
        } while (opcion != 7);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n------------------------- MENÚ PRINCIPAL -------------------------");
        System.out.println("1. Ver estado actual de los 10 equipos");
        System.out.println("2. Registrar inicio de sesión en bitácora");
        System.out.println("3. Finalizar sesión y liberar equipo");
        System.out.println("4. Consultar historial detallado de uso por equipo");
        System.out.println("5. Consultar historial de uso por usuario");
        System.out.println("6. Ver bitácora completa y resumen de usos");
        System.out.println("7. Salir");
        System.out.println("------------------------------------------------------------------");
    }

    private static void mostrarEstadoEquipos() {
        System.out.println("\n--- ESTADO DE LOS EQUIPOS DEL LABORATORIO ---");
        Equipo[] equipos = laboratorio.getEquipos();
        for (int i = 0; i < equipos.length; i++) {
            int usos = laboratorio.contarUsosPorEquipo(equipos[i].getNumeroEquipo());
            System.out.printf("%s | Total de usos: %d%n", equipos[i].toString(), usos);
        }
    }

    private static void registrarInicioSesion() {
        System.out.println("\n--- REGISTRAR INICIO DE SESIÓN ---");
        if (laboratorio.getTotalRegistros() >= Laboratorio.MAX_REGISTROS) {
            System.out.println("[!] La bitácora ha alcanzado su capacidad máxima (" + Laboratorio.MAX_REGISTROS + " registros).");
            return;
        }

        int numeroEquipo = leerEntero("Número de equipo asignado (1 - " + Laboratorio.MAX_EQUIPOS + "): ");
        Equipo equipo = laboratorio.buscarEquipo(numeroEquipo);

        if (equipo == null) {
            System.out.println("[!] Número de equipo inválido. Debe estar entre 1 y " + Laboratorio.MAX_EQUIPOS + ".");
            return;
        }

        if (!equipo.isDisponible()) {
            System.out.println("[!] El Equipo #" + numeroEquipo + " se encuentra OCUPADO actualmente. Finalice su sesión antes de reasignarlo.");
            return;
        }

        String nombreUsuario = leerTextoNoVacio("Nombre completo del usuario: ");

        String tipoUsuario = "";
        while (tipoUsuario.isEmpty()) {
            System.out.println("Tipo de usuario:");
            System.out.println("  1. Estudiante");
            System.out.println("  2. Docente");
            int tipoOp = leerEntero("Seleccione tipo (1 o 2): ");
            if (tipoOp == 1) {
                tipoUsuario = "Estudiante";
            } else if (tipoOp == 2) {
                tipoUsuario = "Docente";
            } else {
                System.out.println("[!] Seleccione 1 para Estudiante o 2 para Docente.");
            }
        }

        System.out.print("¿Usar fecha y hora actual del sistema? (S/N): ");
        String usarActual = scanner.nextLine().trim().toUpperCase();

        String fecha;
        String horaInicio;
        if (usarActual.equals("S") || usarActual.equals("SI") || usarActual.isEmpty()) {
            fecha = LocalDate.now().format(FORMATO_FECHA);
            horaInicio = LocalTime.now().format(FORMATO_HORA);
        } else {
            fecha = leerTextoNoVacio("Fecha de inicio (dd/MM/yyyy): ");
            horaInicio = leerTextoNoVacio("Hora exacta de inicio (HH:mm:ss): ");
        }

        boolean registrado = laboratorio.registrarSesion(numeroEquipo, nombreUsuario, tipoUsuario, fecha, horaInicio);
        if (registrado) {
            System.out.println("\n[OK] Sesión registrada exitosamente en la bitácora.");
            System.out.printf("     Equipo #%02d asignado a %s (%s) el %s a las %s.%n",
                    numeroEquipo, nombreUsuario, tipoUsuario, fecha, horaInicio);
        } else {
            System.out.println("\n[!] No se pudo registrar la sesión.");
        }
    }

    private static void finalizarSesionEquipo() {
        System.out.println("\n--- FINALIZAR SESIÓN Y LIBERAR EQUIPO ---");
        int numeroEquipo = leerEntero("Número de equipo a liberar (1 - " + Laboratorio.MAX_EQUIPOS + "): ");
        Equipo equipo = laboratorio.buscarEquipo(numeroEquipo);

        if (equipo == null) {
            System.out.println("[!] Número de equipo inválido.");
            return;
        }

        if (equipo.isDisponible()) {
            System.out.println("[!] El Equipo #" + numeroEquipo + " ya se encuentra disponible (sin sesión activa).");
            return;
        }

        String horaFin = LocalTime.now().format(FORMATO_HORA);
        if (laboratorio.finalizarSesion(numeroEquipo, horaFin)) {
            System.out.printf("[OK] Sesión del Equipo #%02d finalizada a las %s. Equipo liberado.%n", numeroEquipo, horaFin);
        } else {
            System.out.println("[!] No se pudo finalizar la sesión.");
        }
    }

    private static void consultarHistorialEquipo() {
        System.out.println("\n--- HISTORIAL DETALLADO DE USO POR EQUIPO ---");
        int numeroEquipo = leerEntero("Ingrese el número de equipo a consultar (1 - " + Laboratorio.MAX_EQUIPOS + "): ");
        Equipo equipo = laboratorio.buscarEquipo(numeroEquipo);

        if (equipo == null) {
            System.out.println("[!] Número de equipo inválido. Debe estar entre 1 y " + Laboratorio.MAX_EQUIPOS + ".");
            return;
        }

        RegistroBitacora[] historial = laboratorio.consultarHistorialPorEquipo(numeroEquipo);
        System.out.println("\n" + equipo.toString());
        System.out.println("Total de sesiones registradas: " + historial.length);
        System.out.println("--------------------------------------------------------------------------------------------------");

        if (historial.length == 0) {
            System.out.println("No hay registros de uso para este equipo.");
        } else {
            for (int i = 0; i < historial.length; i++) {
                System.out.println(historial[i].toString());
            }
        }
    }

    private static void consultarHistorialUsuario() {
        System.out.println("\n--- HISTORIAL DE USO POR USUARIO ---");
        String nombre = leerTextoNoVacio("Ingrese el nombre (o parte del nombre) del usuario: ");
        RegistroBitacora[] historial = laboratorio.consultarHistorialPorUsuario(nombre);

        System.out.println("Coincidencias encontradas: " + historial.length);
        System.out.println("--------------------------------------------------------------------------------------------------");

        if (historial.length == 0) {
            System.out.println("No se encontraron registros para \"" + nombre + "\".");
        } else {
            for (int i = 0; i < historial.length; i++) {
                System.out.println(historial[i].toString());
            }
        }
    }

    private static void mostrarBitacoraCompleta() {
        System.out.println("\n--- BITÁCORA COMPLETA DEL LABORATORIO ---");
        RegistroBitacora[] registros = laboratorio.consultarBitacoraCompleta();

        if (registros.length == 0) {
            System.out.println("La bitácora se encuentra vacía.");
            return;
        }

        System.out.println("Total de registros almacenados: " + registros.length + " / " + Laboratorio.MAX_REGISTROS);
        System.out.println("--------------------------------------------------------------------------------------------------");
        for (int i = 0; i < registros.length; i++) {
            System.out.println(registros[i].toString());
        }
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("[!] Ingrese un número entero válido.");
            }
        }
    }

    private static String leerTextoNoVacio(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("[!] Este campo no puede estar vacío.");
        }
    }
}
