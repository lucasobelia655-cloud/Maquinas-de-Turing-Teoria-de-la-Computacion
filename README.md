#Simulador de Máquinas de Turing
Simulador de Máquinas de Turing deterministas de una cinta, desarrollado en Java para la Unidad 5 de la asignatura Teoría de la Computación de la Licenciatura en Ingeniería de Software, UADY Tizimín.

El programa permite capturar una máquina por consola, ejecutar una palabra paso a paso y mostrar si fue ACEPTADA o RECHAZADA, junto con el contenido final de la cinta.

Integrantes
Blanca del Ángel Ceballos Medina
Eduardo Alejandro Huerta Gómez

Funcionalidades previstas
Captura por teclado de los elementos de la máquina M = (Q, Σ, Γ, δ, q0, B, F).
Validación de estados, alfabetos, símbolos, movimientos y transiciones.
Detección de transiciones repetidas para evitar máquinas no deterministas.
Ejecución paso a paso con estado actual, cinta y posición del cabezal.
Movimientos del cabezal a la izquierda (L), derecha (R) o sin movimiento (S).
Límite de 1,000 pasos para detener posibles ciclos infinitos.
Menú para analizar otra palabra, capturar otra máquina o salir.

Estado actual del repositorio
La documentación describe la estructura prevista del proyecto, pero actualmente el repositorio contiene únicamente el archivo README.md. Para que las instrucciones de ejecución sean funcionales todavía es necesario agregar el código fuente, el archivo .jar, los ejemplos y la documentación complementaria.

Requisitos
Java 11 o superior.
Comprobar la instalación con: java -version

Java puede instalarse desde Eclipse Adoptium.

Ejecución
Cuando se agreguen los archivos del proyecto, se podrá ejecutar de alguna de estas formas:
cd Ejecutable_o_enlace
java -jar MaquinaTuring.jar

cd Ejecutable_o_enlace
java -jar MaquinaTuring.jar

Código fuente
bash
cd Codigo_fuente
javac Main.java MT.java
java Main

Formato de captura
Los datos se introducen en el siguiente orden. Las listas se separan por comas.

#	Dato	Ejemplo
1	Estados	q0,q1,q2,q3,q4
2	Alfabeto de entrada	a,b
3	Alfabeto de cinta, incluyendo el blanco	a,b,X,Y,_
4	Símbolo blanco	_ o presionar Enter
5	Estado inicial	q0
6	Estados de aceptación	q4
7	Transiciones, una por línea	q0,a,q1,X,R
La captura de transiciones termina escribiendo fin.

Cada transición sigue este formato:

estadoActual,simboloLeido,nuevoEstado,simboloEscrito,movimiento
Los movimientos válidos son:

R: derecha
L: izquierda
S: sin movimiento
Máquinas de ejemplo previstas

Máquinas de ejemplo previstas
Archivo	Lenguaje o función	Caso aceptado	Caso rechazado
01_anbn.txt	{ aⁿbⁿ | n ≥ 0 }	aabb	aab
02_palindromos.txt	Palíndromos sobre {a, b}	abba	ab
03_suma_unaria.txt	Suma en unario	11+111 → 11111	111
04_incremento_binario.txt	Incremento de un número binario	1011 → 1100	—
05_ciclo_infinito.txt	Demostración del límite de pasos	ab	ba
Estos archivos todavía deben incorporarse a la carpeta Ejemplos.

Estructura esperada
├── README.md
├── Codigo_fuente/
│   ├── Main.java
│   └── MT.java
├── Ejecutable_o_enlace/
│   ├── MaquinaTuring.jar
│   ├── ejecutar.bat
│   └── instrucciones.txt
├── Ejemplos/
│   └── *.txt
├── Documentacion/
│   └── documento-descriptivo.pdf
└── Video/
    └── enlace-o-video

    Pendientes recomendados
Agregar el código fuente y comprobar que compile con Java 11 o superior.
Incorporar el archivo .jar, el script de Windows y las máquinas de ejemplo.
Añadir capturas de pantalla o un enlace al video demostrativo.
Incluir una licencia si el proyecto se publicará para reutilización.
Revisar los ejemplos ejecutándolos realmente y documentar su salida.




