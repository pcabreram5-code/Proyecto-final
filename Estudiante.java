public class Estudiante {
    public int carnet;
    public String nombre;
    public String codigoCurso;
    public String seccion;
    public double nota;

    public Estudiante(int carnet, String nombre, String codigoCurso, String seccion, double nota) {
        this.carnet = carnet;
        this.nombre = nombre;
        this.codigoCurso = codigoCurso;
        this.seccion = seccion;
        this.nota = nota;
    }

    @Override
    public String toString() {
        return String.format("%-10d %-20s %-12s %-8s %.2f", carnet, nombre, codigoCurso, seccion, nota);
    }
}
