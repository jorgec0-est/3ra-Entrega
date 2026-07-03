public class Usuario {
    private String nombre;
    private String password;
    private String comentario;
    private int sancion;
    private String libroPrestado;

    public Usuario(String nombre, String password, String comentario, int sancion, String libroPrestado){
        this.nombre = nombre;
        this.password = password;
        this.comentario = comentario;
        this.sancion = sancion;
        this.libroPrestado = libroPrestado;
    }
}
