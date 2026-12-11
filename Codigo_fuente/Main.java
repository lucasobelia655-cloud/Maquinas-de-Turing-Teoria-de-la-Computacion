import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner teclado = new Scanner(System.in);
    static final int LIMITE_PASOS = 1000;

    static String leerLinea() {
        if (!teclado.hasNextLine()) {
            System.out.println("\nNo hay más datos de entrada. Fin del programa.");
            System.exit(0);
        }
        return teclado.nextLine().trim();
    }

    // Lee una lista separada por comas, sin elementos vacíos ni repetidos
    static ArrayList<String> leerLista(String mensaje, boolean simbolos) {
        ArrayList<String> lista = new ArrayList<String>();
        while (lista.size() == 0) {
            System.out.print(mensaje);
            String[] partes = leerLinea().split(",");
            boolean valido = true;
            for (int i = 0; i < partes.length; i++) {
                String elemento = partes[i].trim();
                if (elemento.equals("")) {
                    continue;
                }
                if (simbolos && elemento.length() != 1) {
                    System.out.println("Cada símbolo debe ser un solo carácter: \"" + elemento + "\" no es válido.");
                    valido = false;
                } else if (!simbolos && elemento.contains(" ")) {
                    System.out.println("Los estados no pueden tener espacios: \"" + elemento + "\" no es válido.");
                    valido = false;
                } else if (!lista.contains(elemento)) {
                    lista.add(elemento);
                }
            }
            if (!valido) {
                lista.clear();
            } else if (lista.size() == 0) {
                System.out.println("Debes escribir al menos un elemento.");
            }
        }
        return lista;
    }

    static void mostrarInstrucciones() {
        System.out.println("=== Simulador de Máquinas de Turing ===");
        System.out.println("Este programa simula una Máquina de Turing determinista de una cinta.");
        System.out.println();
        System.out.println("Datos que se capturan (las listas se separan con comas):");
        System.out.println("  1. Estados                    ej. q0,q1,q2,q3,q4");
        System.out.println("  2. Alfabeto de entrada        ej. a,b");
        System.out.println("  3. Alfabeto de cinta          ej. a,b,X,Y,_   (debe incluir al de entrada y al blanco)");
        System.out.println("  4. Símbolo blanco             ej. _   (Enter para usar _)");
        System.out.println("  5. Estado inicial             ej. q0");
        System.out.println("  6. Estados de aceptación      ej. q4");
        System.out.println("  7. Transiciones, una por línea, con el formato:");
        System.out.println("         estado,lee,nuevoEstado,escribe,movimiento      ej. q0,a,q1,X,R");
        System.out.println("     Movimiento: R = derecha, L = izquierda, S = sin moverse.");
        System.out.println("     Al terminar escribe: fin");
        System.out.println();
        System.out.println("Reglas:");
        System.out.println("  - Cada símbolo es un solo carácter. Los estados no llevan espacios ni comas.");
        System.out.println("  - La palabra se escribe en la cinta desde la primera celda y el cabezal empieza ahí.");
        System.out.println("  - ACEPTADA: la máquina llega a un estado de aceptación.");
        System.out.println("  - RECHAZADA: no hay transición para el estado y símbolo actuales,");
        System.out.println("    o se pasa del límite de " + LIMITE_PASOS + " pasos (posible ciclo infinito).");
        System.out.println("  - La salida es el contenido final de la cinta sin los blancos de los extremos.");
        System.out.println();
    }

    static MT capturarMT() {
        System.out.println("--- Captura de la Máquina de Turing ---");
        ArrayList<String> estados = leerLista("Estados separados por coma (ej. q0,q1,q2): ", false);

        ArrayList<String> entrada = new ArrayList<String>();
        ArrayList<String> cinta = new ArrayList<String>();
        String blanco = "";
        boolean alfabetosValidos = false;
        while (!alfabetosValidos) {
            entrada = leerLista("Alfabeto de entrada separado por coma (ej. a,b): ", true);
            cinta = leerLista("Alfabeto de cinta separado por coma (ej. a,b,X,Y,_): ", true);
            blanco = "";
            while (blanco.equals("")) {
                System.out.print("Símbolo blanco (Enter para usar _): ");
                blanco = leerLinea();
                if (blanco.equals("")) {
                    blanco = "_";
                } else if (blanco.length() != 1) {
                    System.out.println("El blanco debe ser un solo carácter.");
                    blanco = "";
                }
            }
            alfabetosValidos = true;
            for (int i = 0; i < entrada.size(); i++) {
                if (!cinta.contains(entrada.get(i))) {
                    System.out.println("El símbolo " + entrada.get(i) + " del alfabeto de entrada no está en el alfabeto de cinta.");
                    alfabetosValidos = false;
                }
            }
            if (entrada.contains(blanco)) {
                System.out.println("El blanco " + blanco + " no puede estar en el alfabeto de entrada.");
                alfabetosValidos = false;
            }
            if (!alfabetosValidos) {
                System.out.println("Vuelve a capturar los alfabetos.");
            } else if (!cinta.contains(blanco)) {
                cinta.add(blanco);
                System.out.println("El blanco " + blanco + " se agregó al alfabeto de cinta.");
            }
        }

        String inicial = "";
        while (inicial.equals("")) {
            System.out.print("Estado inicial: ");
            inicial = leerLinea();
            if (!estados.contains(inicial)) {
                System.out.println("Ese estado no está en la lista de estados " + estados + ".");
                inicial = "";
            }
        }

        ArrayList<String> finales = new ArrayList<String>();
        while (finales.size() == 0) {
            finales = leerLista("Estados de aceptación separados por coma (ej. q4): ", false);
            for (int i = 0; i < finales.size(); i++) {
                if (!estados.contains(finales.get(i))) {
                    System.out.println("El estado " + finales.get(i) + " no está en la lista de estados " + estados + ".");
                    finales.clear();
                    break;
                }
            }
        }

        MT mt = new MT(estados, entrada, cinta, blanco, inicial, finales);

        System.out.println("Escribe las transiciones como estado,lee,nuevoEstado,escribe,movimiento");
        System.out.println("Cuando termines escribe: fin");
        int cantidad = 0;
        boolean terminado = false;
        while (!terminado) {
            System.out.print("Transición: ");
            String linea = leerLinea();
            if (linea.equalsIgnoreCase("fin")) {
                if (cantidad == 0) {
                    System.out.println("Captura al menos una transición.");
                } else {
                    terminado = true;
                }
                continue;
            }
            String[] partes = linea.split(",", -1);
            if (partes.length != 5) {
                System.out.println("Formato incorrecto. Usa: estado,lee,nuevoEstado,escribe,movimiento (ej. q0,a,q1,X,R)");
                continue;
            }
            String origen = partes[0].trim();
            String lee = partes[1].trim();
            String destino = partes[2].trim();
            String escribe = partes[3].trim();
            String mov = partes[4].trim().toUpperCase();

            if (origen.equals("") || lee.equals("") || destino.equals("") || escribe.equals("") || mov.equals("")) {
                System.out.println("Ninguna parte puede estar vacía.");
            } else if (!estados.contains(origen) || !estados.contains(destino)) {
                System.out.println("Los estados deben estar en la lista de estados " + estados + ".");
            } else if (!cinta.contains(lee) || !cinta.contains(escribe)) {
                System.out.println("Los símbolos leído y escrito deben estar en el alfabeto de cinta " + cinta + ".");
            } else if (!mov.equals("R") && !mov.equals("L") && !mov.equals("S")) {
                System.out.println("El movimiento debe ser R (derecha), L (izquierda) o S (sin moverse).");
            } else if (mt.agregarTransicion(origen, lee, destino, escribe, mov)) {
                cantidad++;
                System.out.println("Transición agregada.");
            } else {
                System.out.println("Ya existe una transición desde " + origen + " leyendo " + lee
                        + " (la máquina es determinista, solo se permite una).");
            }
        }
        mt.mostrar();
        return mt;
    }

    // Pide la palabra hasta que solo tenga símbolos del alfabeto de entrada
    static String leerPalabra(MT mt) {
        while (true) {
            System.out.println("\nSímbolos permitidos: " + mt.getAlfabetoEntrada()
                    + ". Escríbelos juntos, sin espacios. Enter = palabra vacía.");
            System.out.print("Palabra a analizar: ");
            String palabra = leerLinea();
            String error = "";
            for (int i = 0; i < palabra.length(); i++) {
                String simbolo = String.valueOf(palabra.charAt(i));
                if (!mt.getAlfabetoEntrada().contains(simbolo)) {
                    error = "El símbolo \"" + simbolo + "\" en la posición " + (i + 1)
                            + " no pertenece al alfabeto de entrada.";
                    break;
                }
            }
            if (error.equals("")) {
                return palabra;
            }
            System.out.println(error + " Intenta de nuevo.");
        }
    }

    public static void main(String[] args) {
        mostrarInstrucciones();
        MT mt = capturarMT();
        boolean salir = false;

        while (!salir) {
            String palabra = leerPalabra(mt);
            boolean aceptada = mt.ejecutar(palabra, LIMITE_PASOS);
            String salida = mt.salida();

            System.out.println("\nResultado: " + (aceptada ? "ACEPTADA" : "RECHAZADA"));
            System.out.println("Motivo: " + mt.getMotivo());
            System.out.println("Pasos: " + mt.getPasos() + "   Estado final: " + mt.getEstadoActual());
            System.out.println("Salida (contenido de la cinta): " + (salida.equals("") ? "(cinta vacía)" : salida));

            String opcion = "";
            while (!opcion.equals("1") && !opcion.equals("2") && !opcion.equals("3")) {
                System.out.println("\n1. Analizar otra palabra con la misma MT");
                System.out.println("2. Capturar una MT nueva");
                System.out.println("3. Salir");
                System.out.print("Opción: ");
                opcion = leerLinea();
                if (!opcion.equals("1") && !opcion.equals("2") && !opcion.equals("3")) {
                    System.out.println("Opción inválida.");
                }
            }
            if (opcion.equals("2")) {
                mt = capturarMT();
            } else if (opcion.equals("3")) {
                salir = true;
                System.out.println("Hasta luego.");
            }
        }
    }
}
