import java.io.*;
import java.util.*;

public class Main {

    // Listas separadas por seccion, una ordenada por nombre y otra por carnet
    static Map<String, ListaEnlazada> listasPorNombre = new LinkedHashMap<>();
    static Map<String, ListaEnlazada> listasPorCarnet = new LinkedHashMap<>();

    static final String ARCHIVO = "datos.txt";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Establecer y visualizar archivo de datos");
            System.out.println("2. Cargar datos a las listas (con simulacion)");
            System.out.println("3. Visualizar ordenado por Nombre (por seccion)");
            System.out.println("4. Visualizar ordenado por Carnet (por seccion)");
            System.out.println("5. Visualizar ordenado por Nota descendente");
            System.out.println("6. Visualizar Nota mas Alta y mas Baja (por seccion)");
            System.out.println("7. Visualizar Promedio (por seccion)");
            System.out.println("8. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1: opcion1(); break;
                case 2: opcion2(); break;
                case 3: opcion3(); break;
                case 4: opcion4(); break;
                case 5: opcion5(); break;
                case 6: opcion6(); break;
                case 7: opcion7(); break;
                case 8: System.out.println("Hasta luego."); break;
                default: System.out.println("Opcion no valida.");
            }
        } while (opcion != 8);
    }

    // Opcion 1: crea el archivo si no existe y muestra su contenido
    static void opcion1() {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO))) {
                pw.println("20230001,Ana Garcia,CC101,A,88.5");
                pw.println("20230002,Carlos Lopez,CC101,A,72.0");
                pw.println("20230003,Maria Perez,CC101,B,91.0");
                pw.println("20230004,Juan Ramirez,CC101,B,65.5");
                pw.println("20230005,Sofia Torres,CC102,A,78.0");
                pw.println("20230006,Luis Morales,CC102,A,95.5");
                pw.println("20230007,Valeria Rivas,CC102,B,55.0");
                pw.println("20230008,Diego Fuentes,CC102,B,83.0");
                System.out.println("Archivo '" + ARCHIVO + "' creado con datos de ejemplo.");
            } catch (IOException e) {
                System.out.println("Error al crear el archivo: " + e.getMessage());
                return;
            }
        } else {
            System.out.println("El archivo '" + ARCHIVO + "' ya existe.");
        }

        // Muestra el contenido del archivo tal como esta guardado
        System.out.println("\n--- Contenido del archivo (estado original) ---");
        System.out.printf("%-10s %-20s %-12s %-8s %s%n", "Carnet", "Nombre", "Curso", "Seccion", "Nota");
        System.out.println("-".repeat(60));
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] p = linea.split(",");
                System.out.printf("%-10s %-20s %-12s %-8s %s%n", p[0], p[1], p[2], p[3], p[4]);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    // Opcion 2: lee el archivo y va agregando cada estudiante a las listas con una pausa
    static void opcion2() {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            System.out.println("Primero ejecute la opcion 1 para crear el archivo.");
            return;
        }

        listasPorNombre.clear();
        listasPorCarnet.clear();

        System.out.println("\n--- Cargando datos (simulacion)... ---");

        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] p = linea.split(",");
                Estudiante e = new Estudiante(
                    Integer.parseInt(p[0].trim()),
                    p[1].trim(),
                    p[2].trim(),
                    p[3].trim(),
                    Double.parseDouble(p[4].trim())
                );

                String clave = e.codigoCurso + "-" + e.seccion;

                listasPorNombre.putIfAbsent(clave, new ListaEnlazada("nombre"));
                listasPorCarnet.putIfAbsent(clave, new ListaEnlazada("carnet"));

                listasPorNombre.get(clave).insertarOrdenado(e);
                listasPorCarnet.get(clave).insertarOrdenado(e);

                System.out.println("  Insertado -> " + e);
                try { Thread.sleep(300); } catch (InterruptedException ex) {}
            }
            System.out.println("\nCarga completada. Secciones: " + listasPorNombre.keySet());
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    // Opcion 3: muestra los estudiantes ordenados por nombre, separados por seccion
    static void opcion3() {
        if (listasPorNombre.isEmpty()) {
            System.out.println("No hay datos cargados. Ejecute la opcion 2 primero.");
            return;
        }
        System.out.println("\n--- Datos ordenados por NOMBRE (por seccion) ---");
        for (Map.Entry<String, ListaEnlazada> entry : listasPorNombre.entrySet()) {
            System.out.println("\nCurso-Seccion: " + entry.getKey());
            System.out.printf("  %-10s %-20s %-12s %-8s %s%n", "Carnet", "Nombre", "Curso", "Seccion", "Nota");
            System.out.println("  " + "-".repeat(55));
            entry.getValue().imprimir();
        }
    }

    // Opcion 4: muestra los estudiantes ordenados por carnet, separados por seccion
    static void opcion4() {
        if (listasPorCarnet.isEmpty()) {
            System.out.println("No hay datos cargados. Ejecute la opcion 2 primero.");
            return;
        }
        System.out.println("\n--- Datos ordenados por CARNET (por seccion) ---");
        for (Map.Entry<String, ListaEnlazada> entry : listasPorCarnet.entrySet()) {
            System.out.println("\nCurso-Seccion: " + entry.getKey());
            System.out.printf("  %-10s %-20s %-12s %-8s %s%n", "Carnet", "Nombre", "Curso", "Seccion", "Nota");
            System.out.println("  " + "-".repeat(55));
            entry.getValue().imprimir();
        }
    }

    // Opcion 5: junta todos los estudiantes de todas las secciones y los ordena de mayor a menor nota
    static void opcion5() {
        if (listasPorNombre.isEmpty()) {
            System.out.println("No hay datos cargados. Ejecute la opcion 2 primero.");
            return;
        }

        // Reune todos los estudiantes en una sola lista
        List<Estudiante> todos = new ArrayList<>();
        for (ListaEnlazada lista : listasPorNombre.values()) {
            for (Estudiante e : lista.toArray()) {
                todos.add(e);
            }
        }

        // Ordena de mayor nota a menor nota
        todos.sort((a, b) -> Double.compare(b.nota, a.nota));

        System.out.println("\n--- Datos ordenados por NOTA (descendente, todas las secciones) ---");
        System.out.printf("%-10s %-20s %-12s %-8s %s%n", "Carnet", "Nombre", "Curso", "Seccion", "Nota");
        System.out.println("-".repeat(60));
        for (Estudiante e : todos) {
            System.out.println(e);
        }
    }

    // Opcion 6: busca y muestra la nota mas alta y mas baja de cada seccion
    static void opcion6() {
        if (listasPorNombre.isEmpty()) {
            System.out.println("No hay datos cargados. Ejecute la opcion 2 primero.");
            return;
        }

        System.out.println("\n--- Nota mas Alta y mas Baja por seccion ---");
        for (Map.Entry<String, ListaEnlazada> entry : listasPorNombre.entrySet()) {
            ListaEnlazada lista = entry.getValue();
            System.out.println("\nCurso-Seccion: " + entry.getKey());
            System.out.println("  Nota mas alta : " + lista.getNotaAlta());
            System.out.println("  Nota mas baja : " + lista.getNotaBaja());
        }
    }

    // Opcion 7: calcula y muestra el promedio de notas de cada seccion
    static void opcion7() {
        if (listasPorNombre.isEmpty()) {
            System.out.println("No hay datos cargados. Ejecute la opcion 2 primero.");
            return;
        }

        System.out.println("\n--- Promedio de notas por seccion ---");
        for (Map.Entry<String, ListaEnlazada> entry : listasPorNombre.entrySet()) {
            double promedio = entry.getValue().getPromedio();
            System.out.printf("  %s  ->  Promedio: %.2f%n", entry.getKey(), promedio);
        }
    }
}
