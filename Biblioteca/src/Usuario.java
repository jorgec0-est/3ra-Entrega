    public class Usuario {
        private String nombreUser;
        private String password;
        private String comentarioUser;
        private int sancion;
        private String libroPrestado;

        public Usuario(String nombre, String password, String comentario, int sancion, String libroPrestado){
            this.nombreUser = nombre;
            this.password = password;
            this.comentarioUser = comentario;
            this.sancion = sancion;
            this.libroPrestado = libroPrestado;
        }
        public String getNombre(){
            return nombreUser;
        }
        public String getPassword(){
            return password;
        }
        public String getComentarioUser(){
            return comentarioUser;
        }
        public int getSancion(){
            return sancion;
        }

        public String getLibroPrestado(){
            return libroPrestado;
        }

        public void setNombre(String nombre){
            this.nombreUser = nombre;
        }

        public void setPassword(String password){
            this.password = password;
        }

        public void setComentarioUser(String comentarioUser){
            this.comentarioUser = comentarioUser;
        }

        public void setSancion( int sancion){
            this.sancion = sancion;
        }

        public void setLibroPrestado(String libroPrestado){
            this.libroPrestado = libroPrestado;
        }

    }
