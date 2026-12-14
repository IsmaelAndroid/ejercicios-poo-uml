# A2 · Empresa (código → UML)

**Nivel:** medio · **Conceptos:** clase abstracta, operación abstracta, herencia, `protected`, `open`/`override`, polimorfismo, dependencia.

## Enunciado

Abre el fichero [`src/main/kotlin/ejercicioA2/Empresa.kt`](../src/main/kotlin/ejercicioA2/Empresa.kt) y **dibuja el diagrama de clases UML** en [`respuestas/A2.md`](../respuestas/A2.md).

Tu diagrama debe incluir:

1. La clase abstracta marcada con `<<abstract>>` y su operación abstracta marcada con `*` (en Mermaid: `+metodo()* Tipo`).
2. Las subclases, con **solo** los atributos y operaciones que declaran ellas (no repitas lo heredado salvo que lo redefinan con `override`).
3. Las relaciones de **herencia** (generalización).
4. La relación entre `GestorNominas` y la jerarquía de empleados.

## Pistas

- `salarioBase` es `protected`: ¿qué símbolo de visibilidad le corresponde?
- `Becario` no tiene atributos propios. ¿Qué operaciones redefine?
- `precioHoraExtra` es una propiedad privada declarada en el cuerpo de la clase: también es un atributo.
- En Mermaid, `List<Empleado>` se escribe `List~Empleado~`.
- Cuando termines, responde en tu fichero: **¿dónde se ve el polimorfismo en este código?**
