# B3 · Reproductor multimedia (UML → código)

**Nivel:** avanzado · **Conceptos:** interfaces, realización, clase abstracta, herencia + varias interfaces, composición, dependencia.

## Diagrama

```mermaid
classDiagram
    class Reproducible {
        <<interface>>
        +reproducir() String
        +detener() String
    }
    class Descargable {
        <<interface>>
        +descargar() Boolean
    }
    class Contenido {
        <<abstract>>
        +String titulo
        #Int duracionSegundos
        +duracionFormateada() String
    }
    class Cancion {
        +String artista
        -Boolean descargada
        +reproducir() String
        +detener() String
        +descargar() Boolean
    }
    class Podcast {
        +Int episodio
        +reproducir() String
        +detener() String
    }
    class Altavoz {
        -Int volumen
        +subirVolumen()
        +bajarVolumen()
        +volumenActual() Int
    }
    class Reproductor {
        -Altavoz altavoz
        +play(contenido: Reproducible) String
        +stop(contenido: Reproducible) String
        +subirVolumen()
    }
    Contenido <|-- Cancion
    Contenido <|-- Podcast
    Reproducible <|.. Cancion
    Descargable <|.. Cancion
    Reproducible <|.. Podcast
    Reproductor *-- Altavoz : tiene
    Reproductor ..> Reproducible : usa
```

## Enunciado

Crea en el paquete `ejercicioB3` todas las interfaces y clases del diagrama. Además:

- Constructores: `Cancion(titulo, duracionSegundos, artista)` y `Podcast(titulo, duracionSegundos, episodio)`. Una canción empieza sin descargar.
- `duracionFormateada()` devuelve la duración como `minutos:segundos` con dos cifras en los segundos (214 s → `3:34`). Pista: `"%d:%02d".format(min, seg)`.
- `Cancion.reproducir()` → `Sonando: <título> - <artista>`; `Cancion.detener()` → `Canción detenida: <título>`.
- `Podcast.reproducir()` → `Sonando: <título>, episodio <n>`; `Podcast.detener()` → `Podcast detenido: <título>`.
- `descargar()` devuelve `true` la primera vez y `false` si ya estaba descargada.
- `Altavoz`: el volumen empieza en `5` y siempre está entre `0` y `10`.
- `Reproductor` **crea su propio altavoz** (fíjate en el rombo relleno). `play` devuelve lo que devuelve `reproducir()` seguido de ` (volumen <n>)`. `stop` devuelve lo que devuelve `detener()`.

**Pregunta:** ¿por qué `play` recibe un `Reproducible` y no una `Cancion`? ¿Qué ganamos?

## Comprobación

Descomenta el `main` de `Main.kt`. La salida debe ser exactamente:

```
Sonando: Mediterráneo - Serrat (volumen 5)
Sonando: Charlas de Kotlin, episodio 12 (volumen 6)
Podcast detenido: Charlas de Kotlin
true
false
3:34
60:05
```
