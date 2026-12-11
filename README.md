# Maquinas-de-Turing-Teoria-de-la-Computacion
Simulador de Máquinas de Turing deterministas en Java (consola). Captura la MT por teclado, muestra la ejecución paso a paso e indica si la palabra es ACEPTADA o RECHAZADA junto con la salida de la cinta. Proyecto Unidad 5 · Teoría de la Computación · UADY Tizimín.

Simulador de Máquinas de Turing

Proyecto de la Unidad 5 de Teoría de la Computación, Licenciatura en Ingeniería de Software, Universidad Autónoma de Yucatán (UADY), Unidad Multidisciplinaria Tizimín.

Integrantes: Blanca del Ángel Ceballos Medina y Eduardo Alejandro Huerta Gómez

Programa de consola en Java que simula una Máquina de Turing determinista de una cinta. La máquina se captura por teclado, se ejecuta sobre una palabra mostrando cada paso, y el programa indica si la palabra es ACEPTADA o RECHAZADA, junto con la salida que queda en la cinta.

Funcionalidades
Muestra instrucciones de uso antes de pedir datos.
Captura por teclado los elementos de la máquina M = (Q, Σ, Γ, δ, q0, B, F).
Valida cada dato y muestra mensajes que indican cómo corregir el error: estados o símbolos no declarados, movimientos inválidos, transiciones repetidas (no determinismo), símbolos fuera del alfabeto, etc.
Muestra la traza de la ejecución: transición aplicada, contenido de la cinta, posición del cabezal (entre corchetes) y estado actual.
Límite de 1000 pasos para detener posibles ciclos infinitos.
Menú para analizar otra palabra con la misma máquina, capturar una máquina nueva o salir, sin reiniciar el programa.
Requisitos

Java 11 o superior. Para comprobarlo: java -version. Si no está instalado, se puede descargar gratis desde adoptium.net.

Cómo ejecutarlo

Windows: doble clic en Ejecutable_o_enlace/ejecutar.bat.

Cualquier sistema:

cd Ejecutable_o_enlace
java -jar MaquinaTuring.jar

Desde el código fuente:

cd Codigo_fuente
javac Main.java MT.java
java Main
Formato de captura

El programa pide, en este orden (las listas van separadas por comas):

#	Dato	Ejemplo
1	Estados	q0,q1,q2,q3,q4
2	Alfabeto de entrada	a,b
3	Alfabeto de cinta (incluye el blanco)	a,b,X,Y,_
4	Símbolo blanco (Enter = _)	Enter
5	Estado inicial	q0
6	Estados de aceptación	q4
7	Transiciones, una por línea, terminando con fin	q0,a,q1,X,R

Cada transición es estado,lee,nuevoEstado,escribe,movimiento, donde el movimiento es R (derecha), L (izquierda) o S (sin moverse).

Máquinas de ejemplo

La carpeta Ejemplos tiene 5 máquinas con las líneas listas para copiar y pegar:

Archivo	Lenguaje o función	Aceptada	Rechazada
01_anbn.txt	{ aⁿbⁿ | n ≥ 0 }	aabb	aab
02_palindromos.txt	Palíndromos sobre {a, b}	abba	ab
03_suma_unaria.txt	Suma en unario	11+111 (salida 11111)	111
04_incremento_binario.txt	Suma 1 a un número binario	1011 (salida 1100)	—
05_ciclo_infinito.txt	Demostración del límite de pasos	ab	ba
Estructura del repositorio
Ejecutable_o_enlace/   MaquinaTuring.jar, ejecutar.bat e instrucciones
Codigo_fuente/         Main.java y MT.java
Ejemplos/              Máquinas de ejemplo en .txt
Documentacion/         Documento descriptivo del proyecto
Video/                 Video demostrativo o enlace al video
