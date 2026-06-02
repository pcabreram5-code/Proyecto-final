public class ListaEnlazada {

    // Nodo interno
    private class Nodo {
        Estudiante dato;
        Nodo siguiente;

        Nodo(Estudiante dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }

    private Nodo cabeza;
    private String criterio; // "nombre" o "carnet"

    public ListaEnlazada(String criterio) {
        this.cabeza = null;
        this.criterio = criterio;
    }

    // Insertar manteniendo orden ascendente según criterio
    public void insertarOrdenado(Estudiante e) {
        Nodo nuevo = new Nodo(e);

        // Lista vacía o va al inicio
        if (cabeza == null || comparar(e, cabeza.dato) < 0) {
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
            return;
        }

        // Buscar posición correcta
        Nodo actual = cabeza;
        while (actual.siguiente != null && comparar(e, actual.siguiente.dato) >= 0) {
            actual = actual.siguiente;
        }
        nuevo.siguiente = actual.siguiente;
        actual.siguiente = nuevo;
    }

    // Compara según criterio
    private int comparar(Estudiante a, Estudiante b) {
        if (criterio.equals("nombre")) {
            return a.nombre.compareToIgnoreCase(b.nombre);
        } else { // carnet
            return Integer.compare(a.carnet, b.carnet);
        }
    }

    // Imprimir todos los elementos
    public void imprimir() {
        if (cabeza == null) {
            System.out.println("  (lista vacía)");
            return;
        }
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.println("  " + actual.dato);
            actual = actual.siguiente;
        }
    }

    // Verificar si la lista está vacía
    public boolean estaVacia() {
        return cabeza == null;
    }
}
