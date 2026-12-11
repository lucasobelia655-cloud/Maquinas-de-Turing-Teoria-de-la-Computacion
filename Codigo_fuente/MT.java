import java.util.ArrayList;

public class MT {
    private ArrayList<String> estados;
    private ArrayList<String> alfabetoEntrada;
    private ArrayList<String> alfabetoCinta;
    private String blanco;
    private String estadoInicial;
    private ArrayList<String> estadosFinales;

    // Cada transición se guarda en la misma posición de estas listas:
    // d(origen, lee) = (destino, escribe, movimiento)
    private ArrayList<String> origenes;
    private ArrayList<String> lecturas;
    private ArrayList<String> destinos;
    private ArrayList<String> escrituras;
    private ArrayList<String> movimientos;

    // Datos de la última ejecución
    private ArrayList<String> cinta;
    private int cabezal;
    private String estadoActual;
    private int pasos;
    private String motivo;

    public MT(ArrayList<String> estados, ArrayList<String> alfabetoEntrada, ArrayList<String> alfabetoCinta,
              String blanco, String estadoInicial, ArrayList<String> estadosFinales) {
        this.estados = estados;
        this.alfabetoEntrada = alfabetoEntrada;
        this.alfabetoCinta = alfabetoCinta;
        this.blanco = blanco;
        this.estadoInicial = estadoInicial;
        this.estadosFinales = estadosFinales;
        this.origenes = new ArrayList<String>();
        this.lecturas = new ArrayList<String>();
        this.destinos = new ArrayList<String>();
        this.escrituras = new ArrayList<String>();
        this.movimientos = new ArrayList<String>();
    }

    // Regresa true si se agregó; false si ya existía una transición con el mismo estado y símbolo
    public boolean agregarTransicion(String origen, String lee, String destino, String escribe, String movimiento) {
        if (buscarTransicion(origen, lee) != -1) {
            return false;
        }
        origenes.add(origen);
        lecturas.add(lee);
        destinos.add(destino);
        escrituras.add(escribe);
        movimientos.add(movimiento);
        return true;
    }

    // Posición de la transición d(estado, simbolo) o -1 si no existe
    private int buscarTransicion(String estado, String simbolo) {
        for (int i = 0; i < origenes.size(); i++) {
            if (origenes.get(i).equals(estado) && lecturas.get(i).equals(simbolo)) {
                return i;
            }
        }
        return -1;
    }

    // Ejecuta la máquina sobre la palabra y muestra cada paso. Regresa true si la acepta.
    public boolean ejecutar(String palabra, int limitePasos) {
        cinta = new ArrayList<String>();
        for (int i = 0; i < palabra.length(); i++) {
            cinta.add(String.valueOf(palabra.charAt(i)));
        }
        if (cinta.size() == 0) {
            cinta.add(blanco);
        }
        cabezal = 0;
        estadoActual = estadoInicial;
        pasos = 0;

        System.out.println("\nPaso 0     " + configuracion());

        while (true) {
            if (estadosFinales.contains(estadoActual)) {
                motivo = "La máquina llegó al estado de aceptación " + estadoActual + ".";
                return true;
            }
            String leido = cinta.get(cabezal);
            int t = buscarTransicion(estadoActual, leido);
            if (t == -1) {
                motivo = "No existe transición para d(" + estadoActual + ", " + leido
                        + "); la máquina se detiene en " + estadoActual + ", que no es estado de aceptación.";
                return false;
            }
            if (pasos >= limitePasos) {
                motivo = "Se alcanzó el límite de " + limitePasos
                        + " pasos sin que la máquina se detuviera (posible ciclo infinito).";
                return false;
            }

            // Escribe, cambia de estado y mueve el cabezal
            cinta.set(cabezal, escrituras.get(t));
            estadoActual = destinos.get(t);
            String mov = movimientos.get(t);
            if (mov.equals("R")) {
                cabezal++;
                if (cabezal == cinta.size()) {
                    cinta.add(blanco);          // la cinta crece hacia la derecha
                }
            } else if (mov.equals("L")) {
                cabezal--;
                if (cabezal < 0) {
                    cinta.add(0, blanco);       // la cinta crece hacia la izquierda
                    cabezal = 0;
                }
            }
            pasos++;

            if (pasos <= 200) {
                System.out.println(String.format("Paso %-4d  ", pasos) + "d(" + origenes.get(t) + ", " + leido + ") = ("
                        + destinos.get(t) + ", " + escrituras.get(t) + ", " + mov + ")   ->   " + configuracion());
            } else if (pasos == 201) {
                System.out.println("... (se ocultan los siguientes pasos; la ejecución continúa)");
            }
        }
    }

    // Cinta con el cabezal marcado entre corchetes, por ejemplo: X X [a] Y _   estado: q1
    private String configuracion() {
        String texto = "";
        for (int i = 0; i < cinta.size(); i++) {
            if (i == cabezal) {
                texto += "[" + cinta.get(i) + "] ";
            } else {
                texto += cinta.get(i) + " ";
            }
        }
        return texto + "  estado: " + estadoActual;
    }

    // Contenido de la cinta sin los blancos de los extremos
    public String salida() {
        int inicio = 0;
        int fin = cinta.size() - 1;
        while (inicio <= fin && cinta.get(inicio).equals(blanco)) {
            inicio++;
        }
        while (fin >= inicio && cinta.get(fin).equals(blanco)) {
            fin--;
        }
        String texto = "";
        for (int i = inicio; i <= fin; i++) {
            texto += cinta.get(i);
        }
        return texto;
    }

    public void mostrar() {
        System.out.println("\nMáquina capturada:");
        System.out.println("  Q     = " + estados);
        System.out.println("  Sigma = " + alfabetoEntrada);
        System.out.println("  Gamma = " + alfabetoCinta);
        System.out.println("  B     = " + blanco);
        System.out.println("  q0    = " + estadoInicial);
        System.out.println("  F     = " + estadosFinales);
        System.out.println("  Transiciones:");
        for (int i = 0; i < origenes.size(); i++) {
            System.out.println("    d(" + origenes.get(i) + ", " + lecturas.get(i) + ") = ("
                    + destinos.get(i) + ", " + escrituras.get(i) + ", " + movimientos.get(i) + ")");
        }
    }

    public ArrayList<String> getAlfabetoEntrada() { return alfabetoEntrada; }
    public String getBlanco() { return blanco; }
    public int getPasos() { return pasos; }
    public String getMotivo() { return motivo; }
    public String getEstadoActual() { return estadoActual; }
}
