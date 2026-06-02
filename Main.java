import java.io.*;
import java.util.*;

public class Main {

    // Mapa: clave = "CodigoCurso-Seccion", valor = lista por nombre
    static Map<String, ListaEnlazada> listasPorNombre = new LinkedHashMap<>();
    // Mapa: clave = "CodigoCurso-Seccion", valor = lista por carnet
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
            System.out.println("Opciones 5-7: (no implementadas en esta version)");
            System.out.println("8. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1: opcion1(); break;
                case 2: opcion2(); break;
                case 3: opcion3(); break;
                case 4: opcion4(); break;
                case 8: System.out.println("Hasta luego."); break;
                default: System.out.println("Opcion no valida.");
            }
        } while (opcion != 8);
    }

    // -------------------------------------------------------
    // OPCION 1: Crear archivo con datos de ejemplo y mostrarlo
    // -------------------------------------------------------
    static void opcion1() {
        // Crear el archivo con registros de ejemplo si no existe
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO))) {
                // Formato: carnet,nombre,codigoCurso,seccion,nota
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

        // Mostrar contenido del archivo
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

    // -------------------------------------------------------
    // OPCION 2: Leer archivo y cargar en listas (con simulación)
    // -------------------------------------------------------
    static void opcion2() {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            System.out.println("Primero ejecute la opcion 1 para crear el archivo.");
            return;
        }

        // Limpiar listas anteriores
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

                // Crear listas si no existen para esta clave
                listasPorNombre.putIfAbsent(clave, new ListaEnlazada("nombre"));
                listasPorCarnet.putIfAbsent(clave, new ListaEnlazada("carnet"));

                // Insertar ordenado en ambas listas
                listasPorNombre.get(clave).insertarOrdenado(e);
                listasPorCarnet.get(clave).insertarOrdenado(e);

                // Simulación: mostrar cada inserción
                System.out.println("  Insertado -> " + e);

                // Pausa de simulación
                try { Thread.sleep(300); } catch (InterruptedException ex) {}
            }
            System.out.println("\nCarga completada. Secciones encontradas: " + listasPorNombre.keySet());
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    // -------------------------------------------------------
    // OPCION 3: Mostrar ordenado por Nombre por sección
    // -------------------------------------------------------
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

    // -------------------------------------------------------
    // OPCION 4: Mostrar ordenado por Carnet por sección
    // -------------------------------------------------------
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
}
