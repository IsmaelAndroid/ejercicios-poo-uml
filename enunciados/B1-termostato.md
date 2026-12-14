# B1 · Termostato (UML → código)

**Nivel:** básico · **Conceptos:** clase, visibilidad, encapsulamiento, validación de reglas, dependencia.

## Diagrama

```mermaid
classDiagram
    class Termostato {
        +String ubicacion
        -Double temperatura
        +subir(grados: Double)
        +bajar(grados: Double)
        +leerTemperatura() Double
        -ajustarAlRango(valor: Double) Double
    }
    class Pantalla {
        +mostrar(termostato: Termostato) String
    }
    Pantalla ..> Termostato : usa
```

## Enunciado

Crea en el paquete `ejercicioB1` (carpeta `src/main/kotlin/ejercicioB1/`) las clases del diagrama respetando **nombres, tipos y visibilidades**. Además:

- El constructor de `Termostato` recibe la `ubicacion` y, de forma opcional, la temperatura inicial (por defecto `20.0`).
- La temperatura **siempre** debe estar entre `10.0` y `30.0`. Si al crear el termostato, subir o bajar se sale del rango, se queda en el límite. Esa comprobación la hace la operación privada `ajustarAlRango`.
- `subir` y `bajar` solo aceptan grados positivos (usa `require`).
- `Pantalla.mostrar` devuelve un texto con el formato `Ubicación: temperatura ºC`.

## Comprobación

Descomenta el `main` de `Main.kt`. La salida debe ser exactamente:

```
Salón: 23.5 ºC
Salón: 30.0 ºC
Salón: 10.0 ºC
Cocina: 30.0 ºC
```
