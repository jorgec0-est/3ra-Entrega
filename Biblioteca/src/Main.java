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
                    case 1 -> FuncionalidadesUser.iniciarSesionAlum(leer, libros, user);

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

    //FUNCIONALIDADES
    // INICIAR SESION CON ADMIN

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
        return;
    }

    // MENU DEL ADMIN

    public static void menuAdmin(){
        while (true){
            System.out.println("seleccione lo que desee realizar");
            System.out.println("1. Gestionar libro");
            System.out.println("2. Gestionar usuario");
            System.out.println("3. Gestionar préstamos y devoluciones");
            System.out.println("4. Salir");
            System.out.print("> ");


            int opc = leerEntero(leer);
            leer.nextLine();

            switch (opc){
                case 1 -> FuncionalidadesAdmin.gestionLibro(leer, libros);
                case 2 -> FuncionalidadesAdmin.gestionUsuario(leer, user);
                case 3 -> FuncionalidadesAdmin.gestionarPrestYDev(leer,libros,user);
                case 4 -> {
                    System.out.println("Cerrando sesion");
                    return;
                }

                default -> System.out.println("Opción inválida");
            }
        }
    }
    // Agregar metodo de editar libro? GESTION DE LIBRO
    public static int leerEntero(Scanner leer) {
        while (!leer.hasNextInt()) {
            System.out.println("Debe ingresar un número.");
            leer.nextLine();
            System.out.print("> ");
        }
        int numero = leer.nextInt();
        leer.nextLine();
        return numero;
    }
}