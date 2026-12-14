# A3 · Sistema de seguridad (código → UML)

**Nivel:** avanzado · **Conceptos:** interfaces, realización, una clase que implementa una interfaz, composición, asociación.

## Enunciado

Abre el fichero [`src/main/kotlin/ejercicioA3/Seguridad.kt`](../src/main/kotlin/ejercicioA3/Seguridad.kt) y **dibuja el diagrama de clases UML** en [`respuestas/A3.md`](../respuestas/A3.md).

Tu diagrama debe incluir:

1. Las dos interfaces, marcadas con `<<interface>>`.
2. Todas las clases con sus atributos y operaciones.
3. Las relaciones de **realización** (clase que implementa interfaz).
4. La relación entre `Alarma` y `Sensor`.
5. La relación entre `Alarma` y `Notificable`.

## Pistas

- Implementar una interfaz **no** se dibuja igual que heredar de una clase: la línea es discontinua.
- El `Sensor` se crea **dentro** de `Alarma` (nadie se lo pasa desde fuera). Si la alarma desaparece, su sensor también. ¿Composición o agregación?
- El `Notificable` llega por el constructor y se guarda en un atributo: `Alarma` lo **utiliza** durante toda su vida, pero no lo crea.
- `Alarma` depende de la **interfaz** `Notificable`, no de `NotificadorEmail` ni de `NotificadorSms`. Dibuja la flecha hacia la interfaz.
