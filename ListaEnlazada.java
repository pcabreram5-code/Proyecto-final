public class ListaEnlazada {

    // Cada nodo guarda un estudiante y apunta al siguiente
    private class Nodo {
        Estudiante dato;
        Nodo siguiente;

        Nodo(Estudiante dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }

    private Nodo cabeza;
    private String criterio; // puede ser "nombre" o "carnet"

    public ListaEnlazada(String criterio) {
        this.cabeza = null;
        this.criterio = criterio;
    }

    // Agrega un estudiante en el lugar correcto segun el criterio
    public void insertarOrdenado(Estudiante e) {
        Nodo nuevo = new Nodo(e);

        if (cabeza == null || comparar(e, cabeza.dato) < 0) {
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
            return;
        }

        Nodo actual = cabeza;
        while (actual.siguiente != null && comparar(e, actual.siguiente.dato) >= 0) {
            actual = actual.siguiente;
        }
        nuevo.siguiente = actual.siguiente;
        actual.siguiente = nuevo;
    }

    // Decide como comparar dos estudiantes segun el criterio elegido
    private int comparar(Estudiante a, Estudiante b) {
        if (criterio.equals("nombre")) {
            return a.nombre.compareToIgnoreCase(b.nombre);
        } else {
            return Integer.compare(a.carnet, b.carnet);
        }
    }

    // Muestra todos los estudiantes de la lista
    public void imprimir() {
        if (cabeza == null) {
            System.out.println("  (lista vacia)");
            return;
        }
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.println("  " + actual.dato);
            actual = actual.siguiente;
        }
    }

    // Recorre la lista y devuelve la nota mas alta
    public double getNotaAlta() {
        if (cabeza == null) return 0;
        double max = cabeza.dato.nota;
        Nodo actual = cabeza.siguiente;
        while (actual != null) {
            if (actual.dato.nota > max) max = actual.dato.nota;
            actual = actual.siguiente;
        }
        return max;
    }

    // Recorre la lista y devuelve la nota mas baja
    public double getNotaBaja() {
        if (cabeza == null) return 0;
        double min = cabeza.dato.nota;
        Nodo actual = cabeza.siguiente;
        while (actual != null) {
            if (actual.dato.nota < min) min = actual.dato.nota;
            actual = actual.siguiente;
        }
        return min;
    }

    // Suma todas las notas y divide entre la cantidad para sacar el promedio
    public double getPromedio() {
        if (cabeza == null) return 0;
        double suma = 0;
        int cantidad = 0;
        Nodo actual = cabeza;
        while (actual != null) {
            suma += actual.dato.nota;
            cantidad++;
            actual = actual.siguiente;
        }
        return suma / cantidad;
    }

    // Devuelve todos los estudiantes en un arreglo (usado para ordenar por nota)
    public Estudiante[] toArray() {
        int cantidad = 0;
        Nodo actual = cabeza;
        while (actual != null) { cantidad++; actual = actual.siguiente; }

        Estudiante[] arr = new Estudiante[cantidad];
        actual = cabeza;
        for (int i = 0; i < cantidad; i++) {
            arr[i] = actual.dato;
            actual = actual.siguiente;
        }
        return arr;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }
}
