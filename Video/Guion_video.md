# Guion del video demostrativo (3 a 5 minutos)

Reparto entre Blanca y Eduardo. Ambos deben hablar y aparecer.

| Tiempo | Quién | Qué se muestra | Qué se dice |
|---|---|---|---|
| 0:00 – 0:30 | Blanca | Portada del documento y la carpeta del proyecto | Nombres, asignatura, unidad. "Hicimos en Java un simulador de Máquinas de Turing deterministas de una cinta que se usa desde la consola." |
| 0:30 – 1:00 | Blanca | Se ejecuta `ejecutar.bat` y se leen las instrucciones | Explicar M = (Q, Σ, Γ, δ, q0, B, F), el formato `estado,lee,nuevoEstado,escribe,movimiento`, el blanco `_` y R/L/S. |
| 1:00 – 2:00 | Blanca | Captura de la máquina a^n b^n (archivo `Ejemplos/01_anbn.txt`); probar una transición repetida y un movimiento inválido para mostrar los mensajes | Explicar la idea: marca la a con X, la b con Y, regresa y repite. Mostrar el resumen "Máquina capturada". |
| 2:00 – 3:00 | Eduardo | Palabra `aabb` | Leer 3 pasos de la traza: estado, símbolo entre corchetes (posición del cabezal), lo que escribe y hacia dónde se mueve. Resultado ACEPTADA, salida XXYY. |
| 3:00 – 3:40 | Eduardo | Opción 1: `aab`, luego `abc` | Por qué se rechaza: no existe d(q1, _). Mensaje de símbolo no permitido con `abc`. |
| 3:40 – 4:30 | Eduardo | Opción 2: captura de la suma unaria (`Ejemplos/03_suma_unaria.txt`) y palabra `11+111` | Mostrar la salida 11111. Mencionar el límite de 1000 pasos para ciclos infinitos (opcional: ejemplo 05 con `ba`). |
| 4:30 – 4:50 | Ambos | Opción 3: Salir | Cierre: se pueden hacer varias pruebas y cambiar de máquina sin reiniciar. |

Consejos: graben con OBS Studio o con la grabadora de Windows (Win + Alt + R), aumenten el tamaño de letra de la consola (clic derecho en la barra de título > Propiedades > Fuente) y tengan abierto el archivo del ejemplo para copiar y pegar las líneas.
