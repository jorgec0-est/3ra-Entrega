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
    public String getNombre(){
        return nombre;
    }
    public String getPassword(){
        return password;
    }
    public String getComentario(){
        return comentario;
    }
    public int getSancion(){
        return sancion;
    }

    public String getLibroPrestado(){
        return libroPrestado;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public void setComentario(String comentario){
        this.comentario = comentario;
    }

    public void setSancion( int sancion){
        this.sancion = sancion;
    }

    public void setLibroPrestado(String libroPrestado){
        this.libroPrestado = libroPrestado;
    }

}
