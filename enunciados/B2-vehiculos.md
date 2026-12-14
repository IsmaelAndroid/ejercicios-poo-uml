# B2 · Vehículos (UML → código)

**Nivel:** medio · **Conceptos:** clase abstracta, operación abstracta, herencia, `protected`, `override`, polimorfismo, dependencia.

## Diagrama

```mermaid
classDiagram
    class Vehiculo {
        <<abstract>>
        #String matricula
        +Int velocidadMaxima
        +descripcion()* String
        +arrancar() String
    }
    class Moto {
        +Boolean tieneSidecar
        +descripcion() String
    }
    class Camion {
        -Double cargaMaxima
        -Double cargaActual
        +cargar(kg: Double) Boolean
        +descripcion() String
    }
    class Taller {
        +String nombre
        +revisar(vehiculo: Vehiculo) String
        +revisarTodos(vehiculos: List~Vehiculo~)
    }
    Vehiculo <|-- Moto
    Vehiculo <|-- Camion
    Taller ..> Vehiculo : revisa
```

> Recuerda: el `*` detrás de una operación indica que es **abstracta**.

## Enunciado

Crea en el paquete `ejercicioB2` las clases del diagrama. Además:

- Constructores: `Moto(matricula, velocidadMaxima, tieneSidecar)`, `Camion(matricula, velocidadMaxima, cargaMaxima)` y `Taller(nombre)`. La carga actual de un camión empieza en `0.0`.
- `arrancar()` devuelve `El vehículo <matrícula> arranca`.
- `descripcion()` de la moto devuelve `Moto <matrícula> con sidecar (máx. <vel> km/h)` o `... sin sidecar ...`.
- `descripcion()` del camión devuelve `Camión <matrícula> con <cargaActual>/<cargaMaxima> kg (máx. <vel> km/h)`.
- `cargar(kg)` suma la carga solo si `kg > 0` y no se supera la carga máxima. Devuelve si lo ha conseguido.
- `revisar(vehiculo)` devuelve `[<nombre del taller>] Revisando: <descripción del vehículo>`.
- `revisarTodos` imprime por pantalla la revisión de cada vehículo de la lista.

**Pregunta:** ¿puede `Taller` leer directamente la matrícula de un vehículo? ¿Por qué?

## Comprobación

Descomenta el `main` de `Main.kt`. La salida debe ser exactamente:

```
El vehículo 1234ABC arranca
true
false
[Taller Paco] Revisando: Moto 1234ABC con sidecar (máx. 180 km/h)
[Taller Paco] Revisando: Camión 9876XYZ con 3000.0/5000.0 kg (máx. 120 km/h)
```
