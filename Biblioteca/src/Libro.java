public class Libro {
    private String nombre;
    private String autor;
    private String estado; // "Disponible" o "Prestado"
    private String comentario;
    private int cantidad;
    private double precio;
    private int vecesPrestado;

    public Libro(String nombre, String autor, String estado, int cantidad, double precio) {
        this.nombre = nombre;
        this.autor = autor;
        this.estado = estado;
        this.comentario = "";
        this.cantidad = cantidad;
        this.precio = precio;
        this.vecesPrestado = 0;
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

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getVecesPrestado() {
        return vecesPrestado;
    }

    public void incrementarVecesPrestado() {
        this.vecesPrestado++;
    }
}