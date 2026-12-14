# A1 · Tienda (código → UML)

**Nivel:** básico · **Conceptos:** clase, atributos, operaciones, visibilidad, encapsulamiento, dependencia.

## Enunciado

Abre el fichero [`src/main/kotlin/ejercicioA1/Tienda.kt`](../src/main/kotlin/ejercicioA1/Tienda.kt) y **dibuja el diagrama de clases UML** que le corresponde en [`respuestas/A1.md`](../respuestas/A1.md).

Tu diagrama debe incluir:

1. Las dos clases (`Producto` y `Etiquetadora`).
2. Todos sus **atributos**, con su tipo y su **visibilidad** (`+`, `-`, `#`).
3. Todas sus **operaciones**, con sus parámetros, el tipo de retorno (si lo hay) y su visibilidad.
4. La **relación** entre las dos clases, con el tipo de flecha correcto y una etiqueta.

## Pistas

- Un parámetro del constructor con `val` o `var` es un atributo. Uno sin `val`/`var` **no** lo es.
- Fíjate en `stock`: se puede leer desde fuera pero tiene `private set`. Puedes indicarlo con una nota (`note for Producto "..."`).
- `Etiquetadora` no guarda ningún `Producto`: solo lo recibe como parámetro de un método. ¿Qué relación es esa?
