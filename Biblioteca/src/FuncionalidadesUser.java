import java.util.ArrayList;
import java.util.Scanner;

public class FuncionalidadesUser {

    public static void iniciarSesionAlum(Scanner leer, ArrayList<Libro> libros, ArrayList<Usuario> user) {
        int eleccion = 0;
        System.out.println("¿que desea hacer?");
        System.out.println("1. iniciar sesion");
        System.out.println("2. Salir");
        if (leer.hasNextInt()) {
            eleccion = leer.nextInt();
            leer.nextLine();
        } else {
            System.out.println("Debe ingresar un número.");
            leer.nextLine();
            eleccion = 0;
        }

        if (eleccion == 1) {
            int intentos = 3;
            while (intentos > 0) {
                System.out.println("--Iniciar sesion--");
                System.out.println(" ");
                System.out.println("Ingrese su usuario");
                String username = leer.nextLine();
                System.out.println("Ingrese su contraseña");
                String passwordUser = leer.nextLine();
                boolean Found = false;
                Usuario usuarioActual = null;

                for (int i = 0; i < user.size(); i++) {
                    if (username.equals(user.get(i).getNombre()) &&
                            passwordUser.equals(user.get(i).getPassword())) {
                        usuarioActual = user.get(i);
                        Found = true;
                        break;
                    }
                }
                if (Found) {
                    System.out.println("Bienvenido a nuestra biblioteca");
                    menuUsuario(leer, libros, user, usuarioActual);
                    return;
                } else {
                    intentos--;
                    System.out.println("Usuario o contraseña incorrectos");
                    System.out.println("intentos restantes: " + intentos);
                }
            }
            System.out.println("Superaste el limite de intentos");
        } else if (eleccion == 2) {
            System.out.println("regresando al menu...");
        } else {
            System.out.println("Esta opcion no existe");
        }
    }

    // MENU DE USUARIO NORMAL
    public static void menuUsuario(Scanner leer, ArrayList<Libro> libros, ArrayList<Usuario> user, Usuario usuarioActual) {
        // se modifico completamente para que funcionen las opciones del menu
        do {

            System.out.println("\n= MENU USUARIO =");
            System.out.println("1. Ver libros disponibles");
            System.out.println("2. Buscar libro");
            System.out.println("3. Pedir libro");
            System.out.println("4. Devolver libro");
            System.out.println("5. Ver mis prestamos");
            System.out.println("6. Ver mi informacion");
            System.out.println("7. Cerrar sesion");
            System.out.print("> ");

            if (leer.hasNextInt()) {

                int opc = leer.nextInt();
                leer.nextLine();

                switch (opc) {

                    case 1 -> {

                        System.out.println("\nLIBROS DISPONIBLES");

                        if (libros.isEmpty()) {
                            System.out.println("No hay libros registrados.");
                        } else {
                            for (int i = 0; i < libros.size(); i++) {

                                Libro l = libros.get(i);

                                System.out.println((i + 1) + ". " + l.getNombre());

                                System.out.println("Autor: " + l.getAutor());

                                System.out.println("Estado: " + l.getEstado());

                                System.out.println("----------------------");
                            }
                        }
                    }
                    case 2 -> buscarLibro(leer, libros);
                    case 3 -> pedirLibro(leer, libros, usuarioActual);
                    case 4 -> devolverLibro(leer, libros, usuarioActual);
                    case 5 -> verMisPrestamos(usuarioActual);
                    case 6 -> verMiInformacion(usuarioActual);
                    case 7 -> {
                        System.out.println("Cerrando sesion...");
                        return;
                    }
                    default -> System.out.println("Opción invalida.");
                }
            } else {
                System.out.println("Debe ingresar un numero.");
                leer.nextLine();
            }
        } while (true);
    }

    public static void buscarLibro(Scanner leer, ArrayList<Libro> libros) {
        // nuevo metodo para buscar los libros cuando el usurario lo solicite
        // busca solo una parte del nombre y no distingue entre mayusculas y minusculas para que se le haga mas facil al usuriao encontrarlo
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }

        System.out.println("= BUSCAR LIBRO =");
        System.out.println("Ingrese el nombre del libro:");
        String buscar = leer.nextLine();

        boolean encontrado = false;

        for (int i = 0; i < libros.size(); i++) {

            Libro l = libros.get(i);

            if (l.getNombre().toLowerCase().contains(buscar.toLowerCase())) {

                System.out.println("-------------------------");
                System.out.println("Libro: " + l.getNombre());
                System.out.println("Autor: " + l.getAutor());
                System.out.println("Estado: " + l.getEstado());

                if (!l.getComentario().isEmpty()) {
                    System.out.println("Comentario: " + l.getComentario());
                }

                System.out.println("-------------------------");

                encontrado = true;
            }

        }

        if (!encontrado) {
            System.out.println("No se encontro ningún libro con ese nombre.");
        }

    }

    public static void pedirLibro(Scanner leer, ArrayList<Libro> libros, Usuario usuarioActual) {

        // Verifica si existen libros registrados
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }

        // Verifica si el usuario ya tiene un libro prestado
        if (!usuarioActual.getLibroPrestado().equals("Ninguno")) {
            System.out.println("Ya tienes un libro prestado.");
            System.out.println("Debes devolverlo antes de pedir otro.");
            return;
        }

        System.out.println("== LIBROS DISPONIBLES ==");

        boolean disponible = false;

        // Muestra solamente los libros disponibles
        for (int i = 0; i < libros.size(); i++) {

            Libro l = libros.get(i);

            if (l.getEstado().equalsIgnoreCase("Disponible")) {

                System.out.println(i + ". " + l.getNombre()
                        + " | Autor: " + l.getAutor());

                disponible = true;
            }

        }

        // Si no hay libros disponibles termina el metodo
        if (!disponible) {
            System.out.println("No hay libros disponibles.");
            return;
        }

        System.out.print("Seleccione el número del libro: ");

        if (leer.hasNextInt()) {

            int opc = leer.nextInt();
            leer.nextLine();

            // Verifica que el numero exista
            if (opc >= 0 && opc < libros.size()) {

                Libro l = libros.get(opc);

                // Comprueba nuevamente que el libro siga disponible
                if (l.getEstado().equalsIgnoreCase("Disponible")) {

                    // Cambia el estado del libro
                    l.setEstado("Prestado");
                    l.incrementarVecesPrestado();

                    // Guarda el nombre del libro en el usuario
                    usuarioActual.setLibroPrestado(l.getNombre());

                    System.out.println("--------------------------------");
                    System.out.println("Prestamo realizado correctamente");
                    System.out.println("Libro: " + l.getNombre());
                    System.out.println("--------------------------------");

                } else {

                    System.out.println("Ese libro ya fue prestado");

                }

            } else {

                System.out.println("Libro inexistente");

            }

        } else {

            System.out.println("Debe ingresar un numero");
            leer.nextLine();

        }

    }

    public static void devolverLibro(Scanner leer, ArrayList<Libro> libros, Usuario usuarioActual) {

        // verifica si el usuario tiene un libro prestado
        if (usuarioActual.getLibroPrestado().equals("Ninguno")) {
            System.out.println("No tienes ningún libro prestado");
            return;
        }

        System.out.println("= DEVOLVER LIBRO =");
        System.out.println("libro prestado: " + usuarioActual.getLibroPrestado());

        System.out.print("¿Desea devolver este libro? (s/n): ");
        String respuesta = leer.nextLine();

        if (respuesta.equalsIgnoreCase("s")) {

            // Busca el libro dentro de la lista
            for (int i = 0; i < libros.size(); i++) {

                Libro l = libros.get(i);

                if (l.getNombre().equals(usuarioActual.getLibroPrestado())) {

                    // Cambia el estado del libro a disponible
                    l.setEstado("Disponible");

                    break;
                }

            }

            // El usuario queda sin libros prestados
            usuarioActual.setLibroPrestado("Ninguno");

            System.out.println("---------------------------");
            System.out.println("Libro devuelto correctamente");
            System.out.println("---------------------------");

        } else {

            System.out.println("Operacion cancelada");

        }

    }

    public static void verMiInformacion(Usuario usuarioActual) {

        System.out.println("-- MI INFORMACION --");
        System.out.println("Nombre: " + usuarioActual.getNombre());
        System.out.println("Libro prestado: " + usuarioActual.getLibroPrestado());
        System.out.println("Sancion: " + usuarioActual.getSancion());

        if (usuarioActual.getComentarioUser().equals(" ") || usuarioActual.getComentarioUser().isEmpty()) {
            System.out.println("Comentario: Sin comentario");
        } else {
            System.out.println("Comentario: " + usuarioActual.getComentarioUser());
        }
    }

    public static void verMisPrestamos(Usuario usuarioActual){
        if (usuarioActual.getLibroPrestado().equals(" ")) {

            System.out.println("no tienes libros prestados");

        } else {
            System.out.println("Libro prestado: "+usuarioActual.getLibroPrestado());
        }
    }
}