# 253420_253439_U1_CasoPractico

## Ejercicio #7 — Control de Laboratorio de Cómputo

> En el laboratorio de cómputo de una escuela, que dispone de 10 equipos informáticos, se lleva a cabo el control del uso de los equipos para las sesiones prácticas.
>
> Al inicio de cada sesión, el encargado registra en una bitácora el número de equipo asignado, el nombre completo del usuario (estudiante o docente), así como la fecha y la hora exacta de inicio de la práctica.
>
> A partir de estos registros, el encargado del laboratorio puede consultar el historial detallado de uso por equipo.

---

## Estructura del proyecto

```text
253420_253439_U1_CasoPractico/
├── diagramas/
│   ├── diagrama_clases.drawio       # Diagrama de Clases editable en Draw.io (diagrams.net)
│   ├── diagrama_clases.puml         # Diagrama de Clases en PlantUML
│   ├── diagrama_casos_uso.drawio    # Diagrama de Casos de Uso editable en Draw.io (diagrams.net)
│   └── diagrama_casos_uso.puml      # Diagrama de Casos de Uso en PlantUML
├── src/
│   └── laboratorio/
│       ├── Usuario.java             # Modelo de usuario (Estudiante / Docente)
│       ├── Equipo.java              # Modelo de equipo informático (1 al 10)
│       ├── RegistroBitacora.java    # Registro individual de sesión práctica
│       ├── Laboratorio.java         # Gestión con arreglos de objetos (Equipo[] y RegistroBitacora[])
│       └── Main.java                # Menú interactivo de consola para el encargado
├── .gitignore
└── README.md
```

## Implementación de Arreglos de Objetos (Requisito Obligatorio)

En `src/laboratorio/Laboratorio.java` toda la gestión de datos se implementa **exclusivamente con arreglos de objetos** (sin `ArrayList` ni colecciones):

- `private Equipo[] equipos = new Equipo[10];` — almacena los 10 equipos informáticos del laboratorio.
- `private RegistroBitacora[] bitacora = new RegistroBitacora[100];` — almacena los registros históricos de sesiones prácticas.
- Los métodos `consultarHistorialPorEquipo(...)`, `consultarHistorialPorUsuario(...)` y `consultarBitacoraCompleta()` retornan arreglos `RegistroBitacora[]` con el tamaño exacto de los resultados encontrados.

---

## Diagrama de Clases

Archivo editable para herramienta especializada: `diagramas/diagrama_clases.drawio` (abrir en [app.diagrams.net](https://app.diagrams.net)) o `diagramas/diagrama_clases.puml`.

```mermaid
classDiagram
    class Usuario {
        -String nombreCompleto
        -String tipo
        +Usuario(nombreCompleto: String, tipo: String)
        +getNombreCompleto() String
        +setNombreCompleto(nombreCompleto: String) void
        +getTipo() String
        +setTipo(tipo: String) void
        +toString() String
    }

    class Equipo {
        -int numeroEquipo
        -String descripcion
        -boolean disponible
        +Equipo(numeroEquipo: int, descripcion: String)
        +getNumeroEquipo() int
        +getDescripcion() String
        +setDescripcion(descripcion: String) void
        +isDisponible() boolean
        +setDisponible(disponible: boolean) void
        +toString() String
    }

    class RegistroBitacora {
        -int idRegistro
        -Equipo equipo
        -Usuario usuario
        -String fecha
        -String horaInicio
        -String horaFin
        +RegistroBitacora(idRegistro: int, equipo: Equipo, usuario: Usuario, fecha: String, horaInicio: String)
        +getIdRegistro() int
        +getEquipo() Equipo
        +getUsuario() Usuario
        +getFecha() String
        +getHoraInicio() String
        +getHoraFin() String
        +setHoraFin(horaFin: String) void
        +estaActiva() boolean
        +toString() String
    }

    class Laboratorio {
        +int MAX_EQUIPOS$ = 10
        +int MAX_REGISTROS$ = 100
        -Equipo[] equipos
        -RegistroBitacora[] bitacora
        -int totalRegistros
        +Laboratorio()
        +registrarSesion(numeroEquipo: int, nombreUsuario: String, tipoUsuario: String, fecha: String, horaInicio: String) boolean
        +finalizarSesion(numeroEquipo: int, horaFin: String) boolean
        +consultarHistorialPorEquipo(numeroEquipo: int) RegistroBitacora[]
        +consultarHistorialPorUsuario(nombreParcial: String) RegistroBitacora[]
        +consultarBitacoraCompleta() RegistroBitacora[]
        +buscarEquipo(numeroEquipo: int) Equipo
        +getEquipos() Equipo[]
        +getTotalRegistros() int
        +contarUsosPorEquipo(numeroEquipo: int) int
    }

    class Main {
        -Scanner scanner$
        -Laboratorio laboratorio$
        +main(args: String[]) void$
    }

    Laboratorio "1" *-- "10" Equipo : administra
    Laboratorio "1" o-- "0..100" RegistroBitacora : registra
    RegistroBitacora "0..*" --> "1" Equipo : asigna
    RegistroBitacora "0..*" --> "1" Usuario : realiza
    Main ..> Laboratorio : usa
```

---

## Diagrama de Casos de Uso

Archivo editable para herramienta especializada: `diagramas/diagrama_casos_uso.drawio` (abrir en [app.diagrams.net](https://app.diagrams.net)) o `diagramas/diagrama_casos_uso.puml`.

```mermaid
flowchart LR
    Encargado(["👤 Encargado del Laboratorio"])

    subgraph Sistema["Sistema de Control de Laboratorio de Cómputo"]
        CU1(["CU1: Registrar inicio de sesión en bitácora"])
        CU1_1(["CU1.1: Asignar equipo disponible (1-10)"])
        CU1_2(["CU1.2: Capturar nombre y tipo de usuario"])
        CU1_3(["CU1.3: Registrar fecha y hora exacta de inicio"])
        CU2(["CU2: Finalizar sesión y liberar equipo"])
        CU3(["CU3: Consultar estado actual de los 10 equipos"])
        CU4(["CU4: Consultar historial detallado por equipo"])
        CU5(["CU5: Consultar historial por usuario"])
        CU6(["CU6: Consultar bitácora completa"])
    end

    Encargado --- CU1
    Encargado --- CU2
    Encargado --- CU3
    Encargado --- CU4
    Encargado --- CU5
    Encargado --- CU6

    CU1 -. "&lt;&lt;include&gt;&gt;" .-> CU1_1
    CU1 -. "&lt;&lt;include&gt;&gt;" .-> CU1_2
    CU1 -. "&lt;&lt;include&gt;&gt;" .-> CU1_3
```

---

## Cómo compilar y ejecutar

Requisitos: **JDK 11 o superior** instalado.

```bash
# 1. Compilar
mkdir -p out
javac -encoding UTF-8 -d out src/laboratorio/*.java

# 2. Ejecutar
java -cp out laboratorio.Main
```

En Windows PowerShell:

```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
javac -encoding UTF-8 -d out src\laboratorio\*.java
java -cp out laboratorio.Main
```
