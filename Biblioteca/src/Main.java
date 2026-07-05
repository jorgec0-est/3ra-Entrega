import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner leer = new Scanner(System.in);
    
    static ArrayList<Usuario> user = new ArrayList<>();
    static ArrayList<Libro> libros = new ArrayList<>();
    public static void main(String[] args){
        System.out.println("Bienvenido!");
        menu();
    }

    //Iniciar menú
    public static void menu(){
        do {
            System.out.println("elija su opcion: ");
            System.out.println("1. Usuario normal");
            System.out.println("2. Usuario admin");
            System.out.println("3. Salir");
            System.out.print("> ");
            if (leer.hasNextInt()) {
                int opc = leer.nextInt();
                leer.nextLine();
                switch (opc) {
                    case 1 -> System.out.println("Opción usuario normal");

                    case 2 -> {
                        System.out.println("Opción usuario admin");
                        inicioSesionAdmin();
                    }

                    case 3 -> {
                        System.out.println("Saliendo . . .");
                        return;
                    }

                    default -> System.out.println("Ingrese una opción válida");
                }
            } else {
                System.out.println("Ingrese una opción válida");
                leer.nextLine();
            }
        }while (true);
    }

    public static void inicioSesionAdmin() {
        int intentos = 3;
        while (intentos > 0) {
            System.out.println("Ingrese nombre del usuario");
            String userAdmin = leer.nextLine();
            System.out.println("Ingrese su contrasena");
            String passAdmin = leer.nextLine();

            if (userAdmin.equals("admin") && passAdmin.equals("1234")) {
                System.out.println("-- Bienvenido administrador --");
                menuAdmin();
                return;
            } else {
                intentos--;
                System.out.println("Contrasena incorrecta, intente de nuevo");
                System.out.println("Intentos restantes: " + intentos);
            }
        }
        System.out.println("Supero el limite de intentos. Regresando al menu...");
        menu();
    }

    public static void menuAdmin(){
        System.out.println("seleccione lo que desee realizar");
        System.out.println("1. Gestionar libro");
        System.out.println("2. Gestionar usuario");
        System.out.println("3. Gestionar préstamos y devoluciones");
        System.out.println("4. Salir");
        System.out.print("> ");
        int opc = leer.nextInt();
        leer.nextLine();

        switch (opc){
            case 1 -> gestionLibro();

            case 2 -> gestionUsuario();


            case 3 -> System.out.println("-- Gestión de prestamo y devoluciones --");

            case 4 -> {
                System.out.println("Cerrando sesion");
                menu();
                return;
            }

            default -> System.out.println("Opción inválida");
        }
    }

    public static void gestionUsuario(){
        do {
            System.out.println("-- Gestión de usuarios --");
            System.out.println("1. Agregar usuario");
            System.out.println("2. Sancionar usuario y comentarios");
            System.out.println("3. Eliminar usuario");
            System.out.println("4. Ver usuario");
            System.out.println("5. Salir");
            System.out.print("> ");

            if (leer.hasNextInt()){
                int opc = leer.nextInt();
                leer.nextLine();
                switch (opc){
                    case 1 -> {
                        System.out.println("-- Agregando nuevo usuario --");
                        System.out.println("Ingrese nombre del alumno");
                        String name = leer.nextLine();

                        System.out.println("Ingrese su contraseña");
                        String pass = leer.nextLine();
                        
                        String cometario = " ";
                        int sancion = 0;
                        String libro = " ";
                        user.add(new Usuario(name, pass, cometario, sancion, libro));
                    }
                }

            }
        } while (true);
    }
    public static void gestionLibro(){
        do {
            System.out.println("Gestión de libros");
            System.out.println("1. Agregar libro");
            System.out.println("2. Salir");
            System.out.print("> ");

            if (leer.hasNextInt()){
                int opc = leer.nextInt();
                leer.nextLine();
                switch (opc){
                    case 1 -> {
                        System.out.println("Agregar libro");
                        System.out.print("Nombre del libro: ");
                        String nuevoNombre = leer.nextLine();
                        System.out.print("Autor del libro: ");
                        String nuevoAutor = leer.nextLine();
                        libros.add(new Libro(nuevoNombre, nuevoAutor, "Disponible"));
                        System.out.println("Libro agregado");
                    }
                    case 2 -> {
                        System.out.println("Salida de gestión de libros");
                        return;
                    }
                    default -> System.out.println("Opción inválida");
                }
            } else {
                System.out.println("Debe ingresar un número.");
                leer.nextLine();
            }
        } while (true);
    }
    public static void iniciarSesionAlum(){


    }
}