import java.util.Locale;

public class TablaHashEncadenada {
    private NodoHash[] tabla;
    private int capacidad;
    private int cantidadElementos;

    public TablaHashEncadenada(int capacidad) {
        this.capacidad = capacidad;
        this.tabla = new NodoHash[capacidad];
        this.cantidadElementos = 0;
    }

    public int calcularIndice(String clave) {
        int suma = 0;
        for (int i = 0; i < clave.length(); i++) {
            suma += clave.charAt(i);
        }
        return Math.abs(suma) % capacidad;
    }

    public void insertar(String clave, String valor) {
        // TODO 1: Calcular indice = calcularIndice(clave).
        // Recorrer la lista en tabla[indice]: si clave ya existe, actualizar su valor y
        // retornar.
        // Si no existe, crear new NodoHash(clave, valor), enlazar nuevo.siguiente =
        // tabla[indice],
        // actualizar tabla[indice] = nuevo e incrementar cantidadElementos.
        // Referencia: Diapositiva 15 (Metodo insertar con Encadenamiento Separado).
        int indice = calcularIndice(clave);
        NodoHash actual = tabla[indice];
        while (actual != null) {
            if (actual.clave.equals(clave)) {
                actual.valor = valor;
                return;
            }
            actual = actual.siguiente;
        }
        NodoHash nuevo = new NodoHash(clave, valor);
        nuevo.siguiente = tabla[indice];
        tabla[indice] = nuevo;
        cantidadElementos++;
    }

    public String buscar(String clave) {
        // TODO 2: Calcular indice = calcularIndice(clave).
        // Recorrer NodoHash actual = tabla[indice] con while (actual != null).
        // Si actual.clave.equals(clave), retornar actual.valor. Si termina el ciclo,
        // retornar null.
        // Referencia: Diapositiva 16 (Metodo buscar en la cadena).
        int indice = calcularIndice(clave);
        NodoHash actual = tabla[indice];
        while (actual != null) {
            if (actual.clave.equals(clave)) {
                return actual.valor;
            }
            actual = actual.siguiente;
        }

        return null;
    }

    public boolean eliminar(String clave) {
        // TODO 3: Calcular indice = calcularIndice(clave).
        // Recorrer con actual = tabla[indice] y anterior = null.
        // Al hallar actual.clave.equals(clave): si anterior == null -> tabla[indice] =
        // actual.siguiente,
        // si no -> anterior.siguiente = actual.siguiente. Decrementar cantidadElementos
        // y retornar true.
        // Referencia: Diapositiva 17 (Metodo eliminar reconectando nodos).
        int indice = calcularIndice(clave);
        NodoHash actual = tabla[indice];
        NodoHash anterior = null;
        while (actual != null) {
            if (actual.clave.equals(clave)) {
                if (anterior == null) {
                    tabla[indice] = actual.siguiente;
                } else {
                    anterior.siguiente = actual.siguiente;
                }
                cantidadElementos--;
                return true;
            }
            anterior = actual;
            actual = actual.siguiente;
        }
        return false;
    }

    public double calcularFactorCarga() {
        // TODO 4: Retornar (double) cantidadElementos / capacidad.
        // Referencia: Diapositiva 18 (Factor de carga lambda).
        // return 0.0;
        return (double) cantidadElementos / capacidad;
    }

    public void mostrarTabla() {
        for (int i = 0; i < capacidad; i++) {
            StringBuilder sb = new StringBuilder("Cubeta [" + i + "] -> ");
            NodoHash actual = tabla[i];
            if (actual == null) {
                sb.append("vacia");
            } else {
                while (actual != null) {
                    sb.append("(").append(actual.clave).append(": ").append(actual.valor).append(")");
                    if (actual.siguiente != null) {
                        sb.append(" -> ");
                    }
                    actual = actual.siguiente;
                }
            }
            System.out.println(sb.toString());
        }
        System.out.println("Elementos: " + cantidadElementos + " | Factor de carga lambda: "
                + String.format(Locale.US, "%.2f", calcularFactorCarga()));
    }
}
