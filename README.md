# Simulador de Máquinas de Turing

[![Ver video en YouTube](https://img.shields.io/badge/Ver_video-YouTube-red?style=for-the-badge&logo=youtube)](https://youtu.be/hwbZ3_vXq3k)
[![Link del video PDF](https://img.shields.io/badge/Link_del_video-PDF-red?style=for-the-badge&logo=adobeacrobatreader)](https://github.com/lucasobelia655-cloud/Maquinas-de-Turing-Teoria-de-la-Computacion/raw/main/Video/Link%20del%20video_Ceballos_Huerta.pdf)
[![Documentación](https://img.shields.io/badge/Documentación-Carpeta-blue?style=for-the-badge&logo=readthedocs)](https://github.com/lucasobelia655-cloud/Maquinas-de-Turing-Teoria-de-la-Computacion/tree/main/Documentacion)

[![Descargar ejecutable](https://img.shields.io/badge/Descargar-MaquinaTuring.jar-orange?style=for-the-badge&logo=openjdk)](https://github.com/lucasobelia655-cloud/Maquinas-de-Turing-Teoria-de-la-Computacion/raw/main/Ejecutable_o_enlace/MaquinaTuring.jar)
[![Código fuente](https://img.shields.io/badge/Código-Fuente-green?style=for-the-badge&logo=github)](https://github.com/lucasobelia655-cloud/Maquinas-de-Turing-Teoria-de-la-Computacion/tree/main/Codigo_fuente)
[![Ejemplos](https://img.shields.io/badge/Máquinas-Ejemplos-green?style=for-the-badge&logo=github)](https://github.com/lucasobelia655-cloud/Maquinas-de-Turing-Teoria-de-la-Computacion/tree/main/Ejemplos)
[![Descargar todo](https://img.shields.io/badge/Descargar_todo-ZIP-lightgrey?style=for-the-badge&logo=github)](https://github.com/lucasobelia655-cloud/Maquinas-de-Turing-Teoria-de-la-Computacion/archive/refs/heads/main.zip)

Al presionar sobre el botón del documento donde se encuentra el link de nuestro vídeo en automático se descargará el archivo entre sus "Descargas" para que usted pueda presionar el vínculo del link a nuestro vídeo y esperamos que tenga la mejor experiencia con nuestro trabajo.

Simulador de **Máquinas de Turing deterministas de una cinta**, desarrollado en Java para la Unidad 5 de la asignatura **Teoría de la Computación** de la Licenciatura en Ingeniería de Software, UADY Tizimín.

El programa permite capturar una máquina por consola, ejecutar una palabra paso a paso y mostrar si fue **ACEPTADA** o **RECHAZADA**, junto con el contenido final de la cinta.

## Integrantes

- Blanca del Ángel Ceballos Medina
- Eduardo Alejandro Huerta Gómez

## Funcionalidades

- Captura por teclado de los elementos de la máquina `M = (Q, Σ, Γ, δ, q0, B, F)`.
- Validación de estados, alfabetos, símbolos, movimientos y transiciones.
- Detección de transiciones repetidas para evitar máquinas no deterministas.
- Ejecución paso a paso con el estado actual, el contenido de la cinta y la posición del cabezal.
- Movimientos del cabezal: izquierda (`L`), derecha (`R`) o sin movimiento (`S`).
- Límite de 1,000 pasos para detener posibles ciclos infinitos.
- Menú para analizar otra palabra, capturar otra máquina o salir.

## Estado actual del repositorio

Actualmente, el repositorio contiene únicamente este archivo `README.md`. Para que las instrucciones de ejecución funcionen, todavía es necesario agregar el código fuente, el archivo `.jar`, los ejemplos y la documentación complementaria.

## Requisitos

- Java 11 o superior.

Comprueba la instalación desde una terminal:

```bash
java -version
```

Java puede instalarse desde [Eclipse Adoptium](https://adoptium.net/).

## Cómo ejecutar

### Desde el archivo JAR

```bash
cd Ejecutable_o_enlace
java -jar MaquinaTuring.jar
```

En Windows también se podrá iniciar con doble clic en `Ejecutable_o_enlace/ejecutar.bat`.

### Desde el código fuente

```bash
cd Codigo_fuente
javac Main.java MT.java
java Main
```

> Estas instrucciones requieren que los archivos y carpetas indicados estén incluidos en el repositorio.

## Formato de captura

Los datos se introducen en el siguiente orden. Las listas se separan por comas.

| # | Dato | Ejemplo |
|---:|---|---|
| 1 | Estados | `q0,q1,q2,q3,q4` |
| 2 | Alfabeto de entrada | `a,b` |
| 3 | Alfabeto de cinta, incluyendo el blanco | `a,b,X,Y,_` |
| 4 | Símbolo blanco | `_` o presionar **Enter** |
| 5 | Estado inicial | `q0` |
| 6 | Estados de aceptación | `q4` |
| 7 | Transiciones, una por línea | `q0,a,q1,X,R` |

Para terminar de introducir las transiciones, escribe `fin`.

Cada transición sigue este formato:

```text
estadoActual,simboloLeido,nuevoEstado,simboloEscrito,movimiento
```

Movimientos permitidos: `R` (derecha), `L` (izquierda) y `S` (sin movimiento).

## Máquinas de ejemplo propuestas

| Archivo | Lenguaje o función | Caso aceptado | Caso rechazado |
|---|---|---|---|
| `01_anbn.txt` | `{ aⁿbⁿ \| n ≥ 0 }` | `aabb` | `aab` |
| `02_palindromos.txt` | Palíndromos sobre `{a, b}` | `abba` | `ab` |
| `03_suma_unaria.txt` | Suma en unario | `11+111` → `11111` | `111` |
| `04_incremento_binario.txt` | Incremento de un número binario | `1011` → `1100` | — |
| `05_ciclo_infinito.txt` | Demostración del límite de pasos | `ab` | `ba` |

> Los archivos de ejemplo deben agregarse al repositorio antes de poder descargarlos o ejecutarlos.

## Estructura prevista

```text
├── README.md
├── Codigo_fuente/
│   ├── Main.java
│   └── MT.java
├── Ejecutable_o_enlace/
│   ├── MaquinaTuring.jar
│   ├── ejecutar.bat
│   └── instrucciones.txt
├── Ejemplos/
│   └── archivos de máquinas de ejemplo (.txt)
├── Documentacion/
│   └── documento descriptivo del proyecto
└── Video/
    └── video demostrativo o enlace
```

## Video demostrativo

[Ver el video en YouTube](https://youtu.be/hwbZ3_vXq3k)

## Pendientes

1. Agregar el código fuente y comprobar que compile con Java 11 o superior.
2. Incorporar el archivo `.jar`, el script de Windows y las máquinas de ejemplo.
3. Añadir capturas de pantalla o un enlace al video demostrativo.
4. Agregar un archivo `LICENSE` si se desea permitir que otras personas reutilicen el proyecto.
5. Probar los ejemplos y documentar sus resultados.




