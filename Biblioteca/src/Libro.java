public class Libro {
    private String nombre;
    private String autor;
    private String estado; // "Disponible" o "Prestado"

    public Libro(String nombre, String autor, String estado) {
        this.nombre = nombre;
        this.autor = autor;
        this.estado = estado;
    }
}
