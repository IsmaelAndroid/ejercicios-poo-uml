# Ejercicios POO y UML con Kotlin · EDES U3.1

Ejercicios de la unidad **3.1 Conceptos de POO y fundamentos de UML** (puntos 1 a 5 de la teoría).

Hay dos tipos de ejercicio:

| Tipo | Qué tienes | Qué entregas |
|------|-----------|--------------|
| **A · Código → UML** | Código Kotlin ya hecho en `src/main/kotlin/ejercicioAx/` | El diagrama de clases en `respuestas/Ax.md` (sintaxis Mermaid) |
| **B · UML → Código** | Un diagrama de clases en `enunciados/Bx-*.md` | Las clases Kotlin en `src/main/kotlin/ejercicioBx/` |

## Ejercicios

| Nº | Enunciado | Nivel | Conceptos principales |
|----|-----------|-------|----------------------|
| A1 | [Tienda](enunciados/A1-tienda.md) | Básico | Visibilidad, encapsulamiento, dependencia |
| A2 | [Empresa](enunciados/A2-empresa.md) | Medio | Clase abstracta, herencia, polimorfismo |
| A3 | [Sistema de seguridad](enunciados/A3-seguridad.md) | Avanzado | Interfaces, realización, composición, asociación |
| B1 | [Termostato](enunciados/B1-termostato.md) | Básico | Visibilidad, encapsulamiento, dependencia |
| B2 | [Vehículos](enunciados/B2-vehiculos.md) | Medio | Clase abstracta, herencia, polimorfismo |
| B3 | [Reproductor multimedia](enunciados/B3-multimedia.md) | Avanzado | Interfaces, clase abstracta, composición |

## Cómo trabajar

1. Haz un *fork* o acepta la tarea de GitHub Classroom y clona tu repositorio.
2. Ábrelo con **IntelliJ IDEA** (`File > Open` y elige la carpeta). Es un proyecto Gradle: espera a que termine de sincronizar.
3. Cada `main` se ejecuta con el triángulo verde que aparece a su izquierda.
4. Para los diagramas, escribe Mermaid en los ficheros de `respuestas/`. Puedes previsualizarlos en <https://mermaid.live> o en la propia vista de GitHub.
5. Haz *commit* y *push* cuando termines cada ejercicio.

## Chuleta Kotlin ↔ UML ↔ Mermaid

| Kotlin | UML | Mermaid |
|--------|-----|---------|
| `public` (por defecto) | `+` | `+String nombre` |
| `private` | `-` | `-Double saldo` |
| `protected` | `#` | `#Int edad` |
| `fun calcular(x: Int): Double` | `+calcular(x: Int) Double` | igual |
| `abstract class A` | clase con `<<abstract>>` | `class A { <<abstract>> }` |
| `abstract fun f(): Int` | operación abstracta (en cursiva) | `+f()* Int` |
| `interface I` | clase con `<<interface>>` | `class I { <<interface>> }` |
| `class B : A()` (hereda de clase) | **Generalización**: línea continua + triángulo vacío | `A <\|-- B` |
| `class C : I` (implementa interfaz) | **Realización**: línea discontinua + triángulo vacío | `I <\|.. C` |
| Atributo que se crea dentro (`val m = Motor()`) | **Composición**: rombo relleno en el "todo" | `Todo *-- Parte` |
| Atributo que llega de fuera y se guarda | **Asociación**: línea continua + flecha | `A --> B : utiliza` |
| Solo parámetro o variable local en un método | **Dependencia**: línea discontinua + flecha | `A ..> B : usa` |
| `List<Empleado>` | | `List~Empleado~` |

Regla práctica para elegir la relación: **"es un"** → herencia · **"puede hacer"** → interfaz · **"tiene un"** → composición/asociación · **"usa un"** → dependencia.
