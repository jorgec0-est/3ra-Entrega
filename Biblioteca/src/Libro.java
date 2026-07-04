public class Libro {
    private String nombre;
    private String autor;
    private String estado; // "disponible" o "prestado"
    private String comentario;

    public Libro(String nombre, String autor, String estado) {
        this.nombre = nombre;
        this.autor = autor;
        this.estado = estado;
        this.comentario = "";
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }
}